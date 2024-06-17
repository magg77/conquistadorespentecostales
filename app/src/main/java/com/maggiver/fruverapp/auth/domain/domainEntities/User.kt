package com.maggiver.fruverapp.auth.domain.domainEntities

import com.google.firebase.encoders.annotations.Encodable.Field
import java.util.Date

data class User(
    //@DocumentId val id: String = ""
    var uid: String = "",
    var nameUser: String = "",
    var lastNameUser: String = "",
    var emailUser: String = "",
    var phoneNumber: String = "",
    var dateRegisterAt: Date = Date(),
    @field: JvmField
    var isRegisterSuccessfully: Boolean = false,
    var lastLoginDate: Date = Date(),
    @field: JvmField
    var isLoginSuccessfully: Boolean = false //al cerrar sesion cambiar valor a false
)
