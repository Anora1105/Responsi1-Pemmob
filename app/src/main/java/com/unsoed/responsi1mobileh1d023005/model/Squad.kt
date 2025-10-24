// Di file: model/Squad.kt
package com.unsoed.responsi1mobileh1d023005.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize // <--- Pastikan ada
data class Squad(
    val id: Int?,
    val name: String?,
    val position: String?,
    val dateOfBirth: String?,
    val nationality: String?,
    val contract: Contract?, // Pastikan 'Contract' juga Parcelable
    val number: Int?
) : Parcelable // <--- Pastikan ada