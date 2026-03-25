package com.ucb.app.di

import com.ucb.app.github.data.datasource.GithubRemoteDataSource
import com.ucb.app.github.data.repository.GithubRepositoryImpl
import com.ucb.app.github.data.service.GitHubApiService
import com.ucb.app.github.domain.repository.GithubRepository
import com.ucb.app.movie.data.datasource.MovieRemoteDatasource
import com.ucb.app.movie.data.repository.MovieRepositoryImpl
import com.ucb.app.movie.data.service.MovieService
import com.ucb.app.movie.domain.repository.MovieRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import com.ucb.app.fakestore.data.datasource.StoreRemoteDatasource
import com.ucb.app.fakestore.data.service.StoreService
import com.ucb.app.fakestore.data.repository.StoreRepositoryImpl
import com.ucb.app.fakestore.domain.repository.StoreRepository


val dataModule = module {
    singleOf(::GitHubApiService).bind<GithubRemoteDataSource>()
    singleOf(::GithubRepositoryImpl).bind<GithubRepository>()
    singleOf(::MovieRepositoryImpl).bind<MovieRepository>()
    singleOf(::MovieService).bind<MovieRemoteDatasource>()
    singleOf(::StoreService).bind<StoreRemoteDatasource>()
    singleOf(::StoreRepositoryImpl).bind<StoreRepository>()
}
