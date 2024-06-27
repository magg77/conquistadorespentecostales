package com.maggiver.conquistadorespentecostales.home.domain.entities

import androidx.annotation.Keep

@Keep
data class Attendance(
    val municipio: String = "",
    val ipucsede: String = "",
    val accommodationUser: Boolean = false
)
