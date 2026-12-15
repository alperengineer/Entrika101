package com.entrika101.data.local

import android.content.res.AssetManager

class AssetDataSource(private val assets: AssetManager) {
    fun read(file: String) = assets.open("data/$file.json").bufferedReader().use { it.readText() }
    fun exists(path: String): Boolean = try {
        assets.open(path).use { it.read() != -1 }
    } catch (_: java.io.IOException) {
        false
    }
}
