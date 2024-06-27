package com.maggiver.conquistadorespentecostales.home.domain.entities

import androidx.annotation.Keep

@Keep
data class Sede(
    var municipio: String = "",
    val IPUC: List<String> = emptyList(),
)
