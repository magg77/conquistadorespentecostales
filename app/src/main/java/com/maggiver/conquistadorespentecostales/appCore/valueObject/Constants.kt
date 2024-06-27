package com.maggiver.conquistadorespentecostales.appCore.valueObject

import com.maggiver.conquistadorespentecostales.auth.domain.domainEntities.User

object Constants {

    //CONSTANTS*****************************************************

    //SCREEN REGISTER WITH EMAIL AND PASSWORD
    val EMAIL_REGISTER = "EMAIL_REGISTER"
    val PASSWORD_REGISTER = "PASSWORD_REGISTER"
    val PASSWORD_REGISTER_CONFIRM = "PASSWORD_REGISTER_CONFIRM"
    val NAME_REGISTER = "NAME_REGISTER"
    val LAST_NAME_REGISTER = "LAST_NAME_REGISTER"
    val EMAIL_LOGIN = "EMAIL_LOGIN"
    val PASSWORD_LOGIN = "PASSWORD_LOGIN"

    //SCREEN RECOVERY PASSWORD
    val EMAIL_RECOVERY_PASSWORD = "EMAIL_RECOVERY_PASSWORD"
    val GOOGLE_AUTH = "GOOGLE_AUTH"
    val EMAIL_AND_PASSWORD = "EMAIL_AND_PASSWORD"

    //COLLECTION
    val USER_COLLECTION = "User"
    val SEDE_COLLECTION = "Sede"
    val ATTENDANCE_COLLECTION = "Attendance"

    //DATA*****************************************************
    var USER_LOCAL : User = User()

}