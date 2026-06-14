package ru.ut.testtask.core.network.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

interface NetworkMonitor {
    fun isInternetAvailable(): Boolean
}

class NetworkManager(
    private val context: Context,
) : NetworkMonitor {

    @Suppress("MissingPermission", "ReturnCount")
    override fun isInternetAvailable(): Boolean {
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
