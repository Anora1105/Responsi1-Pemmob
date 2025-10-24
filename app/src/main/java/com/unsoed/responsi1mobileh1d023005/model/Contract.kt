// INI FILE: model/Contract.kt

package com.unsoed.responsi1mobileh1d023005.model

// 1. TAMBAHKAN IMPORT INI
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// 2. TAMBAHKAN ANOTASI INI
@Parcelize
data class Contract(
    val start: String?,
    val until: String?,
) : Parcelable // 3. TAMBAHKAN : Parcelable