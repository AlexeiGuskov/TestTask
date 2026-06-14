package ru.ut.testtask.core.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.ut.testtask.core.network.utils.NetworkManager
import ru.ut.testtask.core.network.utils.NetworkMonitor

@Suppress("MagicNumber")
val NetworkModule = module {
    single<HttpClient> {
        HttpClient(OkHttp) {
            install(Logging) {
                logger = Logger.SIMPLE
                level = LogLevel.ALL
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                    }
                )
            }

            install(HttpTimeout) {
                connectTimeoutMillis = 15000
                requestTimeoutMillis = 30000
            }

            defaultRequest {
                url("http://dev-dep.tools.urent.tech:8080/api/")
                header("Content-Type", "application/json; charset=UTF-8")
            }

            expectSuccess = true
        }
    }

    single {
        NetworkManager(
            context = androidContext(),
        )
    }

    single<NetworkMonitor> {
        get<NetworkManager>()
    }
}
