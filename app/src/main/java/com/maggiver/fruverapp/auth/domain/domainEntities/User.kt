package com.maggiver.fruverapp.auth.domain.domainEntities

import java.util.Date

data class User(
    //@DocumentId val id: String = ""
    var uid: String = "",
    var emailUser: String = "",
    var passwordUser: String = "",
    var nameUser: String = "",
    var lastNameUser: String = "",
    var dateCreateAt: Date = Date(),
    var registerSuccesfull: Boolean = false
)
