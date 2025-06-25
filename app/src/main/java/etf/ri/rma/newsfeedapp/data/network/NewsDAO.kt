package etf.ri.rma.newsfeedapp.data.network

<<<<<<< Updated upstream
=======
import android.os.Build
import androidx.annotation.RequiresApi
import etf.ri.rma.newsfeedapp.data.Constants
import etf.ri.rma.newsfeedapp.data.SavedNewsDAO
>>>>>>> Stashed changes
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.model.NewsItem
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
<<<<<<< Updated upstream
import java.util.concurrent.ConcurrentHashMap
import java.util.UUID
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
=======
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*
import java.util.concurrent.ConcurrentHashMap
>>>>>>> Stashed changes


class NewsDAO(private val savedNewsDAO: SavedNewsDAO) {
    companion object {
        private const val API_KEY = "QQCV1vMbIMsfGYWSUCXm7aWyZgbFfyylzFxZPLdk"
        private const val BASE_URL = "https://www.thenewsapi.com/"
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private var newsApiService: NewsApiService = retrofit.create(NewsApiService::class.java)

    private val topStoriesCache: ConcurrentHashMap<String, Pair<Long, List<NewsItem>>> = ConcurrentHashMap()
    private val CACHE_DURATION_MS = 30 * 1000L

    fun setApiService(apiService: NewsApiService) {
        this.newsApiService = apiService
    }

<<<<<<< Updated upstream
    init {
        NewsData.getAllNews().forEach {
            allFetchedNews[it.uuid] = it
        }
    }

=======
    @RequiresApi(Build.VERSION_CODES.O)
>>>>>>> Stashed changes
    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> {
        val normalizedCategory = when (category.lowercase()) {
            "general" -> "general"
            "science" -> "science"
            "sports" -> "sports"
            "business" -> "business"
            "health" -> "health"
            "entertainment" -> "entertainment"
            "tech", "nauka/tehnologija" -> "tech"
            "politics", "politika" -> "politics"
            "food" -> "food"
            "travel" -> "travel"
            else -> throw IllegalArgumentException("Invalid category: $category. Must be one of general | science | sports | business | health | entertainment | tech | politics | food | travel")
        }

        val currentTime = System.currentTimeMillis()
        val cachedData = topStoriesCache[normalizedCategory]

        if (cachedData != null && (currentTime - cachedData.first) < CACHE_DURATION_MS) {
            return cachedData.second
        }

        val response = newsApiService.getNews(
            apiKey = API_KEY,
            limit = 3,
            categories = normalizedCategory
        )

        if (response.isSuccessful) {
            val apiNewsItems = response.body()?.data ?: emptyList()
            val newsItems = apiNewsItems.map { apiNewsItem ->
<<<<<<< Updated upstream
=======
                val formattedDate = try {
                    apiNewsItem.publishedAt?.let {
                        val apiFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME
                        val localDate = LocalDate.parse(it, apiFormatter)
                        localDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                    } ?: ""
                } catch (e: Exception) { "" }

>>>>>>> Stashed changes
                NewsItem(
                    uuid = apiNewsItem.uuid,
                    title = apiNewsItem.title,
                    snippet = apiNewsItem.snippet,
                    imageUrl = apiNewsItem.imageUrl,
                    category = apiNewsItem.categories?.firstOrNull() ?: normalizedCategory,
<<<<<<< Updated upstream
                    isFeatured = true,
                    source = apiNewsItem.source.toString(),
                    publishedDate = apiNewsItem.publishedAt?.substringBefore(" ") ?: "",
                    imageTags = null
                ).also {
                    allFetchedNews[it.uuid] = it
                }
=======
                    publishedDate = formattedDate,
                    isFeatured = true, // Top priče su "featured"
                    source = apiNewsItem.source.toString()
                )
>>>>>>> Stashed changes
            }
            newsItems.forEach { savedNewsDAO.saveNews(it) }
            topStoriesCache[normalizedCategory] = Pair(currentTime, newsItems)
            return newsItems
        } else {
            throw Exception("Failed to fetch top stories for category $category: ${response.errorBody()?.string()}")
        }
    }

    suspend fun getSimilarStories(uuid: String): List<NewsItem> {
        if (!isValidUUID(uuid)) {
            throw InvalidUUIDException("Invalid UUID format: $uuid")
        }

        val response = newsApiService.getSimilarNews(
            uuid = uuid,
            apiKey = API_KEY
        )

        if (response.isSuccessful) {
            val apiNewsItems = response.body()?.data ?: emptyList()
            val newsItems = apiNewsItems.map { apiNewsItem ->
                NewsItem(
                    uuid = apiNewsItem.uuid,
                    title = apiNewsItem.title,
                    snippet = apiNewsItem.snippet,
                    imageUrl = apiNewsItem.imageUrl,
                    category = apiNewsItem.categories?.firstOrNull() ?: "general",
                    publishedDate = apiNewsItem.publishedAt?.substringBefore("T") ?: "",
                    isFeatured = false, // Slične vijesti nisu "featured"
                    source = apiNewsItem.source.toString()
                )
            }
            newsItems.forEach { savedNewsDAO.saveNews(it) }
            return newsItems
        } else {
            throw Exception("Failed to fetch similar stories for uuid $uuid: ${response.errorBody()?.string()}")
        }
    }
<<<<<<< Updated upstream
=======

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun searchNews(searchString: String): List<NewsItem> {
        val apiQuery = searchString
            .replace(" ILI ", " OR ", ignoreCase = true)
            .replace(" I ", " AND ", ignoreCase = true)
        val response = newsApiService.getNews(
            apiKey = API_KEY,
            limit = 10,
            search = apiQuery,
            categories = null
        )

        if (response.isSuccessful) {
            val apiNewsItems = response.body()?.data ?: emptyList()
            val newsItems = apiNewsItems.map { apiNewsItem ->
                val formattedDate = try {
                    apiNewsItem.publishedAt?.let {
                        val apiFormatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME
                        val localDate = LocalDate.parse(it, apiFormatter)
                        localDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                    } ?: ""
                } catch (e: Exception) { "" }

                NewsItem(
                    uuid = apiNewsItem.uuid,
                    title = apiNewsItem.title,
                    snippet = apiNewsItem.snippet,
                    imageUrl = apiNewsItem.imageUrl,
                    category = apiNewsItem.categories?.firstOrNull() ?: "general",
                    publishedDate = formattedDate,
                    isFeatured = false,
                    source = apiNewsItem.source.toString()
                )
            }
            newsItems.forEach { savedNewsDAO.saveNews(it) }
            return newsItems
        } else {
            throw Exception("Pretraga neuspješna: ${response.errorBody()?.string()}")
        }
    }
>>>>>>> Stashed changes

    private fun isValidUUID(uuidString: String): Boolean {
        return try {
            UUID.fromString(uuidString)
            true
        } catch (e: IllegalArgumentException) {
            false
        }
    }
}