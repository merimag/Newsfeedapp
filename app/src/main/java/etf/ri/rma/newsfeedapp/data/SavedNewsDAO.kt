package etf.ri.rma.newsfeedapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import etf.ri.rma.newsfeedapp.model.TagsEntity
import etf.ri.rma.newsfeedapp.model.*

@Dao
interface SavedNewsDAO {

    @Transaction
    @Query("SELECT * FROM News")
    fun getAllNewsWithTagsEntities(): List<NewsWithTags>

    fun allNews(): List<NewsItem> {
        return getAllNewsWithTagsEntities().map { mapToNewsItem(it) }
    }

    @Transaction
    @Query("SELECT * FROM News WHERE category = :category")
    fun getNewsWithTagsEntitiesByCategory(category: String): List<NewsWithTags>

    fun getNewsWithCategory(category: String): List<NewsItem> {
        val newsWithTags = if (category.equals("All", ignoreCase = true)) {
            getAllNewsWithTagsEntities()
        } else {
            getNewsWithTagsEntitiesByCategory(category)
        }
        return newsWithTags.map { mapToNewsItem(it) }
    }

    @Transaction
    @Query("SELECT * FROM News n JOIN NewsTags nt ON n.id = nt.newsId JOIN Tags t ON nt.tagsId = t.id WHERE t.value IN (:tags) ORDER BY n.publishedDate DESC")
    fun getSimilarNewsWithTagsEntities(tags: List<String>): List<NewsWithTags>

    fun getSimilarNews(tags: List<String>): List<NewsItem> {
        return getSimilarNewsWithTagsEntities(tags)
            .distinctBy { it.news.uuid }
            .map { newsWithTags ->
                val allTagsForNews = getTags(newsWithTags.news.id)
                mapToNewsItem(newsWithTags).apply {
                    imageTags = allTagsForNews.map { Tags(value = it, confidence = 0.0) }
                }
            }
    }

    @Query("SELECT value FROM Tags t JOIN NewsTags nt ON t.id = nt.tagsId WHERE nt.newsId = :newsId")
    fun getTags(newsId: Int): List<String>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertNews(news: News): Long

    @Query("SELECT id FROM News WHERE uuid = :uuid")
    fun getNewsIdByUuid(uuid: String): Int?

    @Transaction
    fun saveNews(news: NewsItem): Boolean {
        if (getNewsIdByUuid(news.uuid) != null) {
            return false
        }
        insertNews(
            News(
                uuid = news.uuid,
                title = news.title,
                snippet = news.snippet,
                imageUrl = news.imageUrl,
                isFeatured = news.isFeatured,
                source = news.source,
                category = news.category,
                publishedDate = news.publishedDate
            )
        )
        return true
    }

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertTag(tag: TagsEntity): Long

    @Query("SELECT id FROM Tags WHERE value = :tagValue")
    fun getTagId(tagValue: String): Int?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insertNewsTag(newsTag: NewsTags)

    @Transaction
    fun addTags(tags: List<String>, newsId: Int): Int {
        var newTagsCount = 0
        val existingTagsForNews = getTags(newsId)
        tags.forEach { tagValue ->
            if (!existingTagsForNews.contains(tagValue)) {
                var tagId = getTagId(tagValue)
                if (tagId == null) {
                    tagId = insertTag(TagsEntity(value = tagValue)).toInt()
                    newTagsCount++
                }
                insertNewsTag(NewsTags(newsId = newsId, tagsId = tagId))
            }
        }
        return newTagsCount
    }

    private fun mapToNewsItem(newsWithTags: NewsWithTags): NewsItem {
        return NewsItem(
            uuid = newsWithTags.news.uuid,
            title = newsWithTags.news.title,
            snippet = newsWithTags.news.snippet,
            imageUrl = newsWithTags.news.imageUrl,
            isFeatured = newsWithTags.news.isFeatured,
            source = newsWithTags.news.source,
            category = newsWithTags.news.category,
            publishedDate = newsWithTags.news.publishedDate,
            imageTags = newsWithTags.tags.map { Tags(value = it.value, confidence = 0.0) }
        )
    }
}