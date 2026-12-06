// NetEaseLyricsProvider.kt

package com.bujelqrt.music.lyrics

import android.content.Context
import com.music.directlyrics.NetEase
import com.bujelqrt.music.constants.EnableNetEaseKey
import com.bujelqrt.music.utils.dataStore
import com.bujelqrt.music.utils.get

object NetEaseLyricsProvider : LyricsProvider {
    override val name = "NetEase"
    override fun isEnabled(context: Context): Boolean = context.dataStore[EnableNetEaseKey] ?: true

    override suspend fun getLyrics(
        id: String,
        title: String,
        artist: String,
        duration: Int,
        album: String?,
    ): Result<String> = NetEase.getLyrics(title, artist, duration)
}
