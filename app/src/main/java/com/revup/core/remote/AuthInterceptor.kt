package com.revup.core.remote

import com.revup.features.auth.data.local.UserPreferencesDatasource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val preferences: UserPreferencesDatasource
) :  Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking { preferences.token.first() }

        val request = if (!token.isNullOrEmpty()){
            chain.request().newBuilder()
                .header("Authorization","Bearer $token")
                .build()
        }else{
            chain.request()
        }
        return chain.proceed(request)
        }
    }
