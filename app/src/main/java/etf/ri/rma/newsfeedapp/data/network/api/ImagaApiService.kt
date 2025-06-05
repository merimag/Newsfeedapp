package etf.ri.rma.newsfeedapp.data.network.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

data class ImaggaResponse(
    val result: ImaggaResult
)

data class ImaggaResult(
    val tags: List<ImaggaTag>
)

data class ImaggaTag(
    val tag: ImaggaTagName,
    val confidence: Double
)

data class ImaggaTagName(
    val en: String
)

interface ImagaApiService {
    @GET("v2/tags")
    suspend fun getTags(
        @Query("image_url") imageUrl: String
    ): Response<ImaggaResponse>
}


