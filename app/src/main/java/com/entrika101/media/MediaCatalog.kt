package com.entrika101.media

import com.entrika101.data.model.MediaAsset
import com.entrika101.data.model.MediaType

class MediaCatalog(assets: List<MediaAsset>, exists: (String) -> Boolean) {
    private val local = assets.filter { asset ->
        val expected = when (asset.type) {
            MediaType.GIF -> "gifs/${asset.id}.gif"
            MediaType.AUDIO -> "audio/${asset.id}.mp3"
        }
        asset.id.matches(Regex("[a-z0-9_]+")) && asset.localPath == expected &&
            asset.id != "pembe_gorkem" && exists(expected)
    }.associateBy { it.id }

    fun audio(id: String?): MediaAsset? = local[id]?.takeIf { it.type == MediaType.AUDIO }

    fun path(id: String?, type: MediaType): String? =
        local[id]?.takeIf { it.type == type }?.localPath
}
