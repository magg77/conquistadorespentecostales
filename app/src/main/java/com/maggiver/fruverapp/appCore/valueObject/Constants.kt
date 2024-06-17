package com.maggiver.fruverapp.appCore.valueObject

import com.maggiver.fruverapp.auth.domain.domainEntities.User

object Constants {

    val EMAIL_REGISTER = "EMAIL_REGISTER"
    val PASSWORD_REGISTER = "PASSWORD_REGISTER"
    val PASSWORD_REGISTER_CONFIRM = "PASSWORD_REGISTER_CONFIRM"

    val NAME_REGISTER = "NAME_REGISTER"
    val LAST_NAME_REGISTER = "LAST_NAME_REGISTER"

    val EMAIL_LOGIN = "EMAIL_LOGIN"
    val PASSWORD_LOGIN = "PASSWORD_LOGIN"

    var USER_LOCAL : User = User()

}