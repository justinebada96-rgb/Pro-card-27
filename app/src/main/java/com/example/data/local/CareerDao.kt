package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.CareerStateEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CareerDao {
    @Query("SELECT * FROM career_state WHERE id = 1 LIMIT 1")
    fun observeCareerState(): Flow<CareerStateEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCareerState(state: CareerStateEntity)
}
