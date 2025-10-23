package mx.edu.utng.negv.databasebasic.data.local.dao

import androidx.room.*
import mx.edu.utng.negv.databasebasic.data.local.entity.PostEntity

@Dao
interface PostDao {
    @Query("SELECT * FROM posts ORDER BY id DESC")
    suspend fun getAll(): List<PostEntity>
    @Insert
    suspend fun insert(post: PostEntity)
    @Delete
    suspend fun delete(post: PostEntity)
}
