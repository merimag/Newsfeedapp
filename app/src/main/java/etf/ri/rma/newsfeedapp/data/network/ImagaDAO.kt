
package etf.ri.rma.newsfeedapp.data.network
import android.util.Patterns
import etf.ri.rma.newsfeedapp.data.SavedNewsDAO
import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidImageURLException
import okhttp3.Credentials
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.ConcurrentHashMap

class ImagaDAO(private val savedNewsDAO: SavedNewsDAO) {
    companion object {
        private const val API_KEY = "acc_3e7a6f422003113"
        private const val API_SECRET = "c1f1a500be1d6030f240c22cb198aa00"
        private const val BASE_URL = "https://api.imagga.com/v2/"
    }

    private val imageTagsCache: ConcurrentHashMap<String, List<String>> = ConcurrentHashMap()

    private val httpClient = OkHttpClient.Builder().apply {
        addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        addInterceptor { chain ->
            val originalRequest = chain.request()
            val requestBuilder = originalRequest.newBuilder()
                .header("Authorization", Credentials.basic(API_KEY, API_SECRET))
            val request = requestBuilder.build()
            chain.proceed(request)
        }
    }.build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(httpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val imageApiService: ImagaApiService = retrofit.create(ImagaApiService::class.java)

    suspend fun getTags(imageUrl: String, newsId: Int): List<String> {
        if (!isValidImageUrl(imageUrl)) {
            throw InvalidImageURLException("Invalid image URL format: $imageUrl")
        }
        if (imageTagsCache.containsKey(imageUrl)) {
            return imageTagsCache[imageUrl]!!
        }
        val response = imageApiService.getTags(imageUrl = imageUrl)

        if (response.isSuccessful) {
            val tags = response.body()?.result?.tags?.map { it.tag.en } ?: emptyList()
            if (tags.isNotEmpty()) {
                savedNewsDAO.addTags(tags, newsId)
            }
            imageTagsCache[imageUrl] = tags
            return tags
        } else {
            throw Exception("Failed to fetch tags for image URL $imageUrl: ${response.errorBody()?.string()}")
        }
    }

    private fun isValidImageUrl(url: String?): Boolean {
        if (url.isNullOrBlank()) {
            return false
        }
        return Patterns.WEB_URL.matcher(url).matches()
    }
}