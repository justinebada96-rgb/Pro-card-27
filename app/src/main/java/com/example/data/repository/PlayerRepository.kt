package com.example.data.repository

import com.example.data.local.CareerDao
import com.example.data.local.PlayerDao
import com.example.data.model.CareerStateEntity
import com.example.data.model.PlayerEntity
import kotlinx.coroutines.flow.Flow

class PlayerRepository(
    private val playerDao: PlayerDao,
    private val careerDao: CareerDao
) {
    val players: Flow<List<PlayerEntity>> = playerDao.observeAllPlayers()
    val careerState: Flow<CareerStateEntity?> = careerDao.observeCareerState()

    suspend fun getById(id: Int): PlayerEntity? = playerDao.getPlayerById(id)

    suspend fun savePlayer(player: PlayerEntity): Long =
        playerDao.upsertPlayer(player.copy(updatedAt = System.currentTimeMillis()))

    suspend fun deletePlayer(id: Int) = playerDao.deletePlayerById(id)

    suspend fun saveCareerState(state: CareerStateEntity) =
        careerDao.saveCareerState(state.copy(updatedAt = System.currentTimeMillis()))
}
