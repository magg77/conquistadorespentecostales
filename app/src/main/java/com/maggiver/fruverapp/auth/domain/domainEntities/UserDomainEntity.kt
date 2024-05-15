package com.maggiver.fruverapp.auth.domain.domainEntities

data class UserDomainEntity(
    //@DocumentId val id: String = ""
    var uid: String = "",
    var emailUser: String = "",
    var passwordUser: String = "",
    var phoneUser: String = "",
    var nameUser: String = "",
    var lastNameUser: String = "",
    var registerSuccesfull: Boolean = false
)
