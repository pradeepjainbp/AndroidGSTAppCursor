package com.example.gst.data.local.db
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.gst.data.local.db.dao.DraftDao
import com.example.gst.data.local.entity.DraftEntity
@Database(entities = [DraftEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
  abstract fun draftDao(): DraftDao
}
