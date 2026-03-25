package com.ucb.app.fakestore.data.datasource

import com.ucb.app.fakestore.data.dto.StoreDto

interface StoreRemoteDatasource {
    suspend fun getList(): List<StoreDto>
}
