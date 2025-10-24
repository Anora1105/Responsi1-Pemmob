// INI FILE: model/Coach.kt

package com.unsoed.responsi1mobileh1d023005.model

// 1. TAMBAHKAN IMPORT INI
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// 2. TAMBAHKAN ANOTASI INI
@Parcelize
data class Coach(
    val id: Int?,
    val firstName: String?,
    val lastName: String?,
    val name: String?,
    val dateOfBirth: String?,
    val nationality: String?,
    val contract: Contract? // 'Contract' juga harus Parcelable
) : Parcelable // 3. TAMBAHKAN : Parcelable