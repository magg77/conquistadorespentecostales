package com.maggiver.conquistadorespentecostales.auth.presentation

import android.os.Parcelable
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import kotlinx.parcelize.Parcelize

data class AuthUiState(
    val isFetchingArticles: Boolean = false,
    val isSignedIn: Boolean = false,
    val isPremium: Boolean = false,
    val newsItems: List<RegisterItemUiState> = listOf(),
    val userMessages: List<Message> = listOf()
)

data class RegisterItemUiState(
    val title: String,
    val body: String,
    val bookmarked: Boolean = false
)

data class Message(
    val type: String
)



@Parcelize
data class RegisterErrorsUiState(
    var titleError: String = "",
    var messageError: String = "",
    var focusInput: Boolean = false,
    var showErrorFieldBorder: Boolean = false,
    var validationStatusField: Boolean = false,
    var listErrorsRegisterUiState: MutableList<String> = mutableListOf<String>()
) : Parcelable

@Parcelize
data class ListErrorRegisterEmailUiState(
    var RegisterUiState: MutableList<RegisterErrorsUiState> = mutableListOf(
        RegisterErrorsUiState(
            titleError = Constants.EMAIL_REGISTER,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        ),
        RegisterErrorsUiState(
            titleError = Constants.PASSWORD_REGISTER,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        ),
        RegisterErrorsUiState(
            titleError = Constants.PASSWORD_REGISTER_CONFIRM,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        )
    )
) : Parcelable

@Parcelize
data class ListErrorRegisterPersonalDataUiState(
    var PersonalDataUiState: MutableList<RegisterErrorsUiState> = mutableListOf(
        RegisterErrorsUiState(
            titleError = Constants.NAME_REGISTER,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        ),
        RegisterErrorsUiState(
            titleError = Constants.LAST_NAME_REGISTER,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        )
    )
) : Parcelable

@Parcelize
data class ListErrorLoginUiState(
    var LoginUiState: MutableList<RegisterErrorsUiState> = mutableListOf(
        RegisterErrorsUiState(
            titleError = Constants.EMAIL_LOGIN,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        ),
        RegisterErrorsUiState(
            titleError = Constants.PASSWORD_LOGIN,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        )
    )
) : Parcelable

@Parcelize
data class ListErrorRecoveryPasswordUiState(
    var RecoveryPassword: MutableList<RegisterErrorsUiState> = mutableListOf(
        RegisterErrorsUiState(
            titleError = Constants.EMAIL_RECOVERY_PASSWORD,
            messageError = "",
            focusInput = false,
            showErrorFieldBorder = false,
            validationStatusField = false,
            listErrorsRegisterUiState = mutableListOf()
        )
    )
) : Parcelable


