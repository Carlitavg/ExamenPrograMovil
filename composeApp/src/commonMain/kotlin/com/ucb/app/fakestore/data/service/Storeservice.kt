package com.ucb.app.fakestore.data.service

import com.ucb.app.fakestore.data.datasource.StoreRemoteDatasource
import com.ucb.app.fakestore.data.dto.StoreDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class StoreService: StoreRemoteDatasource {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    override suspend fun getList(): List<StoreDto> {
        val response = client.get("https://fakestoreapi.com/products")
        try {
            return response.body<List<StoreDto>>()
        } catch (e: Exception) {
            throw e
        }
    }
}
