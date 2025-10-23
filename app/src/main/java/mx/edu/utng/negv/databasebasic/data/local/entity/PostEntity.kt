package mx.edu.utng.negv.databasebasic.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val content: String
)

