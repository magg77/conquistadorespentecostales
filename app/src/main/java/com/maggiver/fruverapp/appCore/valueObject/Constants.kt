package com.maggiver.fruverapp.appCore.valueObject

import com.maggiver.fruverapp.auth.domain.domainEntities.UserDomainEntity

object Constants {

    val EMAIL_REGISTER = "EMAIL_REGISTER"
    val PASSWORD_REGISTER = "PASSWORD_REGISTER"
    val PASSWORD_REGISTER_CONFIRM = "PASSWORD_REGISTER_CONFIRM"

    var userEntity : UserDomainEntity = UserDomainEntity()

}