package com.example.gst.data.local.db.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gst.data.local.entity.DraftEntity
@Dao
interface DraftDao {
  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsert(d: DraftEntity)
  @Query("SELECT * FROM drafts WHERE id = :id") suspend fun get(id: String): DraftEntity?
}
