package ru.ut.testtask.core.network.utils

import kotlinx.io.IOException

suspend fun <T> handleNetworkException(block: suspend () -> T): T {
    return try {
        block()
    } catch (e: IOException) {
        throw NetworkException()
    } catch (e: Throwable) {
        throw e
    }
}

fun Throwable.isNetworkException() = this is NetworkException