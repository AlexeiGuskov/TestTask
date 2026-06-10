package ru.ut.testtask.core.network.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

class NetworkManager(
    private val context: Context,
) {

    @Suppress("MissingPermission", "ReturnCount")
    fun isInternetAvailable(): Boolean {
        // Получаем системный сервис ConnectivityManager
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return false

        // Получаем текущую активную сеть
        val activeNetwork = connectivityManager.activeNetwork ?: return false

        // Получаем возможности (capabilities) для этой сети
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return false

        // Проверяем наличие доступных типов подключения
        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN)
    }
}