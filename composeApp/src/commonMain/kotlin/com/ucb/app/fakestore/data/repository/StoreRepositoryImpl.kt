package com.ucb.app.fakestore.data.repository

import com.ucb.app.fakestore.data.datasource.StoreRemoteDatasource
import com.ucb.app.fakestore.data.mapper.toModel
import com.ucb.app.fakestore.domain.model.StoreModel
import com.ucb.app.fakestore.domain.repository.StoreRepository

class StoreRepositoryImpl(
    val remote: StoreRemoteDatasource
): StoreRepository {
    override suspend fun getStores(): List<StoreModel> {
        val response = remote.getList()
        return response.map { it.toModel() }
    }
}
