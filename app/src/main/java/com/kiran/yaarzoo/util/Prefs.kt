package com.kiran.yaarzoo.util

import android.content.Context

object Prefs {
    fun saveToken(ctx: Context, token: String) {
        ctx.getSharedPreferences(Constants.PREFS, Context.MODE_PRIVATE)
            .edit().putString(Constants.PREF_TOKEN, token).apply()
    }
    fun getToken(ctx: Context): String? =
        ctx.getSharedPreferences(Constants.PREFS, Context.MODE_PRIVATE)
            .getString(Constants.PREF_TOKEN, null)

    fun clear(ctx: Context) {
        ctx.getSharedPreferences(Constants.PREFS, Context.MODE_PRIVATE).edit().clear().apply()
    }
}