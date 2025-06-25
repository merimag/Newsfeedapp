package etf.ri.rma.newsfeedapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import etf.ri.rma.newsfeedapp.model.*

@Dao
interface SavedNewsDAO {

    @Transaction
    @Query("SELECT * FROM News")
    suspend fun getInternalAllNewsWithTags(): List<NewsWithTags>

    @Transaction
    @Query("SELECT * FROM News WHERE category = :category")
    suspend fun getInternalNewsWithCategoryWithTags(category: String): List<NewsWithTags>

    @Transaction
    @Query("SELECT * FROM News N INNER JOIN NewsTags NT ON N.id = NT.newsId INNER JOIN Tags T ON NT.tagsId = T.id WHERE T.value IN (:tags) ORDER BY N.publishedDate DESC")
    suspend fun getInternalSimilarNewsWithTags(tags: List<String>): List<NewsWithTags>

    @Query("SELECT * FROM News WHERE uuid = :uuid LIMIT 1")
    suspend fun getNewsByUuid(uuid: String): News?

    @Query("SELECT * FROM News WHERE id = :newsId LIMIT 1")
    suspend fun getNewsById(newsId: Int): News?

    @Query("SELECT * FROM News WHERE title = :title LIMIT 1")
    suspend fun getNewsByTitle(title: String): News?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNewsEntity(news: News): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTagEntity(tag: Tags): Long

    @Query("SELECT * FROM Tags WHERE value = :value LIMIT 1")
    suspend fun getTagByValue(value: String): Tags?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNewsTagCrossRef(crossRef: NewsTags)

    @Query("SELECT T.value FROM Tags T INNER JOIN NewsTags NT ON T.id = NT.tagsId WHERE NT.newsId = :newsId")
    suspend fun getTagsForNewsId(newsId: Int): List<String>



    private fun newsEntityToNewsItem(newsWithTags: NewsWithTags): NewsItem {
        return NewsItem(
            uuid = newsWithTags.news.uuid,
            title = newsWithTags.news.title,
            snippet = "",
            category = newsWithTags.news.category,
            imageUrl = "",
            isFeatured = false,
            publishedDate = newsWithTags.news.publishedDate,
            source = newsWithTags.news.source.toString(),
            imageTags = newsWithTags.tags
        )
    }

    private fun newsItemToNewsEntity(newsItem: NewsItem): News {
        return News(
            uuid = newsItem.uuid,
            title = newsItem.title,
            category = newsItem.category,
            source = newsItem.source,
            publishedDate = newsItem.publishedDate
        )
    }


    @Transaction
    suspend fun saveNews(newsItem: NewsItem): Boolean {
        val newsEntity = newsItemToNewsEntity(newsItem)
        if (getNewsByUuid(newsEntity.uuid) == null) {
            insertNewsEntity(newsEntity)
            return true
        }
        return false
    }

    suspend fun allNews(): List<NewsItem> {
        return getInternalAllNewsWithTags().map { newsWithTags ->
            newsEntityToNewsItem(newsWithTags)
        }
    }

    suspend fun getNewsWithCategory(category: String): List<NewsItem> {
        return getInternalNewsWithCategoryWithTags(category).map { newsWithTags ->
            newsEntityToNewsItem(newsWithTags)
        }
    }

    suspend fun getSimilarNews(tags: List<String>): List<NewsItem> {
        return getInternalSimilarNewsWithTags(tags).map { newsWithTags ->
            newsEntityToNewsItem(newsWithTags)
        }
    }

    @Transaction
    suspend fun addTags(tags: List<String>, newsId: Int): Int {
        var newTagsCount = 0
        val newsItem = getNewsById(newsId) ?: return 0

        tags.forEach { tagValue ->
            var tag = getTagByValue(tagValue)
            if (tag == null) {
                val newTagId = insertTagEntity(Tags(value = tagValue))
                tag = Tags(id = newTagId, value = tagValue)
                newTagsCount++
            }
            insertNewsTagCrossRef(NewsTags(newsId = newsItem.id, tagsId = tag.id))
        }
        return newTagsCount
    }

    suspend fun getTags(newsId: Int): List<String> {
        return getTagsForNewsId(newsId)
    }
}
