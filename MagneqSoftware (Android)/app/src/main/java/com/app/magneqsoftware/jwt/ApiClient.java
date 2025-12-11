package com.app.magneqsoftware.jwt;

import android.content.Context;

import okhttp3.OkHttpClient;

public class ApiClient {
    private static OkHttpClient client;

    public static OkHttpClient getClient(Context context) {
        if (client == null) {
            TokenManager tokenManager = new TokenManager(context);
            client = new OkHttpClient.Builder()
                    .addInterceptor(new AuthInterceptor(tokenManager))
                    .build();
        }
        return client;
    }
}