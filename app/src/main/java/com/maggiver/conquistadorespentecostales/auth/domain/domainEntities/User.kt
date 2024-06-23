package com.maggiver.conquistadorespentecostales.auth.domain.domainEntities

import java.util.Date

data class User(
    //@DocumentId val id: String = ""
    var uid: String = "",
    var nameUser: String = "",
    var lastNameUser: String = "",
    var emailUser: String = "",
    @field: JvmField
    var isEmailVerified: Boolean = false,
    var phoneNumber: String = "",
    var dateRegisterAt: Date = Date(),
    @field: JvmField
    var isRegisterSuccessfully: Boolean = false,
    var lastLoginDate: Date = Date(),
    @field: JvmField
    var isLoginSuccessfully: Boolean = false, //al cerrar sesion cambiar valor a false
    var providerTypeLogin: String = ""
){
    constructor(): this("", "", "", "", false, "", Date(), false, Date(), false, "")
}
