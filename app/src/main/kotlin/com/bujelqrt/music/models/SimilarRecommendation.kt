// SimilarRecommendation.kt

package com.bujelqrt.music.models

import com.music.innertube.models.YTItem
import com.bujelqrt.music.db.entities.LocalItem

data class SimilarRecommendation(
    val title: LocalItem,
    val items: List<YTItem>,
)
