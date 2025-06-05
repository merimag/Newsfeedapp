package etf.ri.rma.newsfeedapp.data.network.api
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Response
import com.google.gson.annotations.SerializedName
import retrofit2.http.Path

data class NewsApiResponse(
    val data: List<ApiNewsItem>
)

data class ApiNewsItem(
    val uuid: String,
    val title: String,
    val snippet: String,
    @SerializedName("image_url")
    val imageUrl: String?,
    val categories: List<String>,
    val source: String?,
    @SerializedName("published_at")
    val publishedAt: String?
)

interface NewsApiService {
    @GET("api/v1/news/all")
    suspend fun getNews(
        @Query("api_token") apiKey: String,
        @Query("limit") limit: Int,
        @Query("categories") categories: String? = null,
        @Query("search") search: String? = null
    ): Response<NewsApiResponse>

    @GET("api/v1/news/similar/{uuid}")
    suspend fun getSimilarNews(
        @Path("uuid") uuid: String,
        @Query("api_token") apiKey: String
    ): Response<NewsApiResponse>
}