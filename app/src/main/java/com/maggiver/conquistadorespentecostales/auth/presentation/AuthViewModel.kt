package com.maggiver.conquistadorespentecostales.auth.presentation

import android.app.Application
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.FirebaseAuthActionCodeException
import com.google.firebase.auth.FirebaseAuthEmailException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException
import com.google.firebase.auth.FirebaseAuthMultiFactorException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseAuthWebException
import com.maggiver.conquistadorespentecostales.appCore.utils.NumberPhoneInputVisualTransformation
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import com.maggiver.conquistadorespentecostales.appCore.valueObject.StateNetwork
import com.maggiver.conquistadorespentecostales.auth.domain.AuthenticationUseCaseContract
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.regex.Pattern
import javax.inject.Inject


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 06,abril,2024
 * @COMPAN: Juice
 * @EMAIL: dmacevedo00@misena.edu.co
 *
 * Todos los derechos de @AUTHOR y de Propiedad Intelectual, son reservados y protegidos por su creador y se phohibe su reprodución, edición, copias, conservación, divulgación y comercialización sin consentimiento escrito.
 * En caso que un tercero haga uso indebidode esta propiedad intelectual, su @AUTHOR, puede ejercer una acción legal indemnizatoria por el uso indebido de sus obras legitimas.
 * solicitando al juez civil que condene al infractor al pago de perjuicios o, de igual forma, interponga una denuncia por ser víctima del delito de violación a los derechos morales, patrimoniales de autor y demas derechos vulnerados
 *
 *
 * Su @AUTHOR GOZA DE LOS DERECHOS DE:
 * @Derechos_de_AUTHOR: El software por ser una obra literaria goza de protección legal desde el momento de su creación.
 * @Derechos_Morales: prerrogativas irrenunciables e inalienables de las que goza el autor legítimo del software que le permite conservar la obra de forma inédita, divulgarla, oponerse a las posibles modificaciones que tenga o retirarla del mercado cuando así lo considere.
 * @Derechos_Patrimoniales: Prerrogativas de carácter económico que le permiten al autor del software obtener provecho económico de todas las utilidades que genere la reproducción o distribución del software.
 *                         pueden ser transferibles a terceros con la autorización del titular del software en virtud de la autonomía de su voluntad, en cuyo caso, el autor o titular de la obra denominado cedente transmite total o parcialmente sus derechos a un tercero a través de un contrato de cesión de derechos.
 * @Derecho_de_transformacion_distribucion_y_reproduccion_de_la_obra: facultad que tiene el titular o autor de un software de realizar cambios totales o parciales al código de su obra; ponerla a disposición del público o autorizar su difusión.
 */

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authenticationUseCaseContract: AuthenticationUseCaseContract,
    private val application: Application
) : ViewModel() {

    //devuelve un cliente para el inicio se sesion con google -> obtiene un token de authenticacion y un correo del usuario
    @Inject
    lateinit var googleSignInClient: GoogleSignInClient


    //state response request network with credential google
    private var _uiStateResponseWithCredential: MutableStateFlow<StateNetwork<Boolean>> =
        MutableStateFlow(StateNetwork.Loading(false))
    val uiStateResponseWithCredential: StateFlow<StateNetwork<Boolean>> =
        _uiStateResponseWithCredential.asStateFlow().stateIn(
            initialValue = StateNetwork.Loading(false),
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    //obtener credencial: controla el resultado de la seleccion de un usuairo
    fun handleSignInResult(task: Task<GoogleSignInAccount>): GoogleSignInAccount? {
        return try {
            task.getResult(ApiException::class.java)
        } catch (e: Exception) {
            //e.message
            //e.printStackTrace()
            null
        }
    }


    //iniciar session con credencial
    suspend fun signInWithGoogleCredential(credential: AuthCredential) = viewModelScope.launch {
        /*return try {
            val firebaseUser = auth.signInWithCredential(credential).await()
            firebaseUser.user?.let {
                //_stateNetwork.value = StateNetwork.SUCCESS
            }?: throw Exception("Error al iniciar sesion con google")
        } catch (e: Exception) {
            //fallo inicio de session con google
        }*/

        authenticationUseCaseContract.signInWithCredentialUseCase(credential)
            .onStart { _uiStateResponseRegister.value = StateNetwork.Loading(false) }
            .catch { _uiStateResponseRegister.value = StateNetwork.Error(it, it.message) }
            .collect { _uiStateResponseRegister.value = it }

    }


    /* Register Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/

    //SavedStateHandle - derivedStateOf - parcelize - saver - mapSaver -

    @Inject
    lateinit var visualTransformationNumber: NumberPhoneInputVisualTransformation

    //email register
    private val _emailRegister: MutableLiveData<String> = MutableLiveData("")
    val emailRegister: LiveData<String> get() = _emailRegister

    //password register
    private var _passwordRegister = MutableLiveData<String>("")
    val passwordRegister: LiveData<String> = _passwordRegister

    //password register confirm
    private val _passwordRegisterConfirm = MutableLiveData<String>("")
    val passwordRegisterConfirm: LiveData<String> get() = _passwordRegisterConfirm

    //button next register email
    private var _buttonRegisterEmailNextEnable = MutableStateFlow<Boolean>(false)
    val buttonRegisterEmailNextEnable: StateFlow<Boolean> =
        _buttonRegisterEmailNextEnable.asStateFlow().stateIn(
            initialValue = false,
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )


    //handleStatusUI
    private var _registerEmailErrorsUiState =
        MutableLiveData<ListErrorRegisterEmailUiState>(ListErrorRegisterEmailUiState())
    val registerEmailErrorsUiState: LiveData<ListErrorRegisterEmailUiState> =
        _registerEmailErrorsUiState


    //state response request network
    private var _uiStateResponseRegister: MutableStateFlow<StateNetwork<Boolean>> =
        MutableStateFlow(StateNetwork.Loading(false))
    val uiStateResponseRegister: StateFlow<StateNetwork<Boolean>> =
        _uiStateResponseRegister.asStateFlow().stateIn(
            initialValue = StateNetwork.Loading(false),
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )


    /* Validate Email Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/


    //button next validate email
    private var _buttonValidateEmailNextEnable = MutableLiveData<Boolean>(false)
    val buttonValidateEmailNextEnable: LiveData<Boolean> = _buttonValidateEmailNextEnable


    /* Personal data screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/

    //name register
    private var _nameRegister: MutableLiveData<String> = MutableLiveData("")
    val nameRegister: LiveData<String> = _nameRegister

    //lasNameRegister
    private var _lastNameRegister: MutableLiveData<String> = MutableLiveData("")
    val lastNameRegister: LiveData<String> get() = _lastNameRegister

    //button next personal data
    private var _buttonRegisterPersonalDataNextEnable = MutableStateFlow<Boolean>(false)
    val buttonRegisterPersonalDataNextEnable: StateFlow<Boolean> =
        _buttonRegisterPersonalDataNextEnable.asStateFlow().stateIn(
            initialValue = false,
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    //handleStatusUI
    private var _registerPersonalDataErrorsUiState =
        MutableLiveData<ListErrorRegisterPersonalDataUiState>(ListErrorRegisterPersonalDataUiState())
    val registerPersonalDataErrorsUiState: LiveData<ListErrorRegisterPersonalDataUiState> =
        _registerPersonalDataErrorsUiState


    /* Login Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/
    private val _emailLogin: MutableLiveData<String> = MutableLiveData("")
    val emailLogin: LiveData<String> = _emailLogin

    private val _passwordLogin: MutableLiveData<String> = MutableLiveData("")
    val passwordLogin: LiveData<String> get() = _passwordLogin

    private val _buttonLoginNextEnable = MutableStateFlow<Boolean>(false)
    val buttonLoginNextEnable: StateFlow<Boolean> = _buttonLoginNextEnable.asStateFlow().stateIn(
        initialValue = false,
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000)
    )

    //handleStatusUI
    private var _loginErrorsUiState =
        MutableLiveData<ListErrorLoginUiState>(ListErrorLoginUiState())
    val loginErrorsUiState: LiveData<ListErrorLoginUiState> = _loginErrorsUiState


    /* Account Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/
    private val _buttonCloseSessionAccountEnable = MutableStateFlow<Boolean>(false)
    val buttonCloseSessionAccountEnable: StateFlow<Boolean> =
        _buttonCloseSessionAccountEnable.asStateFlow().stateIn(
            initialValue = false,
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    /* Recovery Password Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ************************************************************* ******************
    * ******************************************************************************/
    private var _emailRecoveryPassword: MutableLiveData<String> = MutableLiveData("")
    val emailRecoveryPassword: LiveData<String> get() = _emailRecoveryPassword

    private var _buttonRecoveryPasswordNextEnable = MutableStateFlow<Boolean>(false)
    val buttonRecoveryPasswordNextEnable: StateFlow<Boolean> =
        _buttonRecoveryPasswordNextEnable.asStateFlow().stateIn(
            initialValue = false,
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    //handleStatusUI
    private var _recoveryPasswordErrorsUiState =
        MutableLiveData<ListErrorRecoveryPasswordUiState>(ListErrorRecoveryPasswordUiState())
    val recoveryPasswordErrorsUiState: LiveData<ListErrorRecoveryPasswordUiState> =
        _recoveryPasswordErrorsUiState


    /* register email with password - init
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/


    //email register -------------------------------------------------------
    fun onTextFieldEmailRegisterChange(email: String) {
        _emailRegister.value = email

        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = passwordRegisterConfirm.value.toString()
        )
    }


    private fun isEmailRegisterValid(emailRegister: String): Boolean {

        var emailIsNotEmpty: Boolean = false
        var emailRegisterValid: Boolean = false

        var messageError: String = "Validación de Email"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _registerEmailErrorsUiState.value?.RegisterUiState

        emailIsNotEmpty = if (emailRegister.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Campo vacio.")
            false
        }

        emailRegisterValid = if (Patterns.EMAIL_ADDRESS.matcher(emailRegister).matches()) {
            true
        } else {
            listErrorsRegisterUiState.add("Ingresa un correo valido")
            false
        }


        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.EMAIL_REGISTER) {

                    validationStatusField =
                        if (emailIsNotEmpty && emailRegisterValid) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (emailIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearEmailRegister() {
        _emailRegister.value = ""
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = passwordRegisterConfirm.value.toString()
        )
    }


    //password register -------------------------------------------------------
    fun onTextFieldPasswordRegisterChange(name: String) {
        _passwordRegister.value = name

        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = passwordRegisterConfirm.value.toString()
        )
    }

    private fun isPasswordRegisterValid(passwordRegisterValidate: String): Boolean {

        var passwordIsNotEmpty: Boolean = false
        var passwordLength: Boolean = false
        var passwordOnlyCharacters = false
        var confirmPasswordEquals = false

        var messageError: String = "Validación de Password"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _registerEmailErrorsUiState.value?.RegisterUiState


        passwordIsNotEmpty = if (passwordRegisterValidate.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Ingresa una clave.")
            false
        }

        passwordLength = if (passwordRegisterValidate.length > 5) {
            true
        } else {
            listErrorsRegisterUiState.add("- La clave debe ser mayor a 5 caracteres.")
            false
        }

        passwordOnlyCharacters =
            if (Regex("(^[a-zA-Z0-9@#\$&\\-_+()/*\"':;¡!¿?.=%,\\[\\]{}<>~^\\\\]*$)").matches(
                    passwordRegisterValidate
                )
            ) {

                if (Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])([a-zA-Z0-9@#\$&\\-_+()/*\"':;¡!¿?.=%,\\[\\]{}<>~^\\\\])*\\S{6,16}\$")
                        .matcher(passwordRegisterValidate).matches()
                ) {
                    true
                } else {
                    listErrorsRegisterUiState.add("- Ingresa una clave mas fuerte. \n   Min 1 letra minuscula \n   Min 1 letra Mayuscula \n   Opcional 1 numero \n   Opcional 1 caracter especial")
                    false
                }

            } else {
                listErrorsRegisterUiState.add("- Ingresa caracteres validos.")
                false
            }

        confirmPasswordEquals =
            if (passwordRegisterConfirm.value!!.isNotEmpty() && passwordRegister.value!!.isNotEmpty()) {
                if (passwordRegisterConfirm.value.equals(passwordRegister.value)) {
                    true
                } else {
                    listErrorsRegisterUiState.add("- Claves no coinciden.")
                    false
                }
            } else {
                true
            }

        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.PASSWORD_REGISTER) {

                    validationStatusField =
                        if (passwordIsNotEmpty && passwordLength && passwordOnlyCharacters && confirmPasswordEquals) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (passwordIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearPasswordRegister() {
        _passwordRegister.value = ""
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = passwordRegisterConfirm.value.toString()
        )
    }


    //confirm password register -------------------------------------------------------
    fun onTextFieldconfirmPasswordRegisterChange(lastName: String) {
        _passwordRegisterConfirm.value = lastName

        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = passwordRegisterConfirm.value.toString()
        )
    }

    private fun isConfirmPasswordRegisterValid(confirmPasswordRegister: String): Boolean {

        var passwordIsNotEmpty: Boolean = false
        var passwordLength: Boolean = false
        var nameOnlyCharacters = false
        var confirmPassowrdEquals = false

        var messageError: String = "Validación de Password"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _registerEmailErrorsUiState.value?.RegisterUiState


        passwordIsNotEmpty = if (confirmPasswordRegister.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Ingresa una clave.")
            false
        }

        passwordLength = if (confirmPasswordRegister.length > 5) {
            true
        } else {
            listErrorsRegisterUiState.add("- La clave debe ser mayor a 5 caracteres.")
            false
        }

        nameOnlyCharacters =
            if (Regex("(^[a-zA-Z0-9@#\$&\\-_+()/*\"':;¡!¿?.=%,\\[\\]{}<>~^\\\\]*$)").matches(
                    confirmPasswordRegister
                )
            ) {

                if (Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])([a-zA-Z0-9@#\$&\\-_+()/*\"':;¡!¿?.=%,\\[\\]{}<>~^\\\\])*\\S{6,16}\$")
                        .matcher(confirmPasswordRegister).matches()
                ) {
                    true
                } else {
                    listErrorsRegisterUiState.add("- Ingresa una clave mas fuerte. \n   Min 1 letra minuscula \n   Min 1 letra Mayuscula \n   Opcional 1 numero \n   Opcional 1 caracter especial")
                    false
                }

            } else {
                listErrorsRegisterUiState.add("- Ingresa caracteres validos.")
                false
            }

        confirmPassowrdEquals =
            if (passwordRegisterConfirm.value!!.isNotEmpty() && passwordRegister.value!!.isNotEmpty()) {
                if (passwordRegisterConfirm.value.equals(passwordRegister.value)) {
                    true
                } else {
                    listErrorsRegisterUiState.add("- Claves no coinciden.")
                    false
                }
            } else {
                true
            }

        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.PASSWORD_REGISTER_CONFIRM) {

                    validationStatusField =
                        if (passwordIsNotEmpty && passwordLength && nameOnlyCharacters && confirmPassowrdEquals) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (passwordIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearConfirmPasswordRegister() {
        _passwordRegisterConfirm.value = ""
        onRegisterFieldsValid(
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = passwordRegisterConfirm.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }


    //status validation fields register -------------------------------------------------------
    private fun onRegisterFieldsValid(
        emailRegister: String, passwordRegister: String, confirmPasswordRegister: String
    ) {

        val isEmailRegisterValid = isEmailRegisterValid(emailRegister)
        val isPasswordRegisterValid = isPasswordRegisterValid(passwordRegister)
        val isConfirmPasswordRegisterValid = isConfirmPasswordRegisterValid(confirmPasswordRegister)

        _buttonRegisterEmailNextEnable.value =
            isEmailRegisterValid && isPasswordRegisterValid && isConfirmPasswordRegisterValid

    }


    suspend fun createAccountWithEmailAndPasswordFirebaseAuth(
        emailRegister: String, passwordRegister: String
    ) = viewModelScope.launch {

        authenticationUseCaseContract.createAccountWithEmailAndPasswordFirebaseAuthUseCase(
            emailRegister,
            passwordRegister
        ).onStart {
            _uiStateResponseRegister.value = StateNetwork.Loading(true)
        }.catch {
            when (it) {

                //all the exceptions firebase auth

                is FirebaseAuthActionCodeException -> {
                    //Representa la excepción que es el resultado de un código fuera de banda vencido o no válido.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthEmailException -> {
                    //Representa la excepción que es el resultado de un intento de enviar un correo electrónico a través de Firebase Auth (por ejemplo, un correo electrónico para restablecer la contraseña).
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthInvalidCredentialsException -> {
                    //Se lanza cuando una o más de las credenciales pasadas a un método no logran identificar y/o autenticar al usuario sujeto de esa operación. Inspeccione el código de error y el mensaje para descubrir la causa específica.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthInvalidUserException -> {
                    //Se lanza al realizar una operación en una FirebaseUserinstancia que ya no es válida.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthMissingActivityForRecaptchaException -> {
                    //Se produce cuando la solicitud de autenticación intentó recuperar un token reCAPTCHA, pero la actividad falta o es nula.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthMultiFactorException -> {
                    //Esta excepción se devuelve cuando un usuario que inscribió previamente un segundo factor intenta iniciar sesión y pasa el primer factor exitosamente. Esta excepción ayudará a resolver el inicio de sesión brindando información al usuario sobre el desafío del segundo factor requerido para completar la operación de inicio de sesión y brindando el método para finalizar el intento de inicio de sesión.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthUserCollisionException -> {/*FirebaseUserSe lanza cuando no se pudo completar una operación en una instancia debido a un conflicto con otro usuario existente.*/
                    //The email address is already in use by another account.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, "Email ya registrado")
                }

                is FirebaseAuthWeakPasswordException -> {/*Se produce cuando se utiliza una contraseña débil (menos de 6 caracteres) para crear una cuenta nueva o actualizar la contraseña de una cuenta existente. Úselo getReasonpara recibir un mensaje con el motivo por el cual falló la validación y que pueda mostrar a sus usuarios.*/
                    //The given password is invalid. [ Password should be at least 6 characters ]
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthInvalidCredentialsException -> {
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthWebException -> {
                    //Se lanza cuando no se puede completar una operación web.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }

                is FirebaseNetworkException -> {
                    //A network error (such as timeout, interrupted connection or unreachable host) has occurred.
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, "Se ha presentado un error de conexión")
                }

                else -> {
                    //custom error
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }
            }
        }.collect {
            _uiStateResponseRegister.value = it
        }

    }


    /* validate Email register
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/

    suspend fun validateEmailFirebaseAuth() = viewModelScope.launch {
        var sendValidationEmail: Boolean =
            authenticationUseCaseContract.sendEmailVerificationFirebaseAuthUseCase()

        if (sendValidationEmail) {
            authenticationUseCaseContract.verifyEmailFirebaseAuthUseCase()
                .onStart {
                    _uiStateResponseRegister.value = StateNetwork.Loading(true)
                }
                .catch {
                    _uiStateResponseRegister.value =
                        StateNetwork.Error(it, it.message)
                }
                .collect {
                    if (it.dataClass != null) {
                        _buttonValidateEmailNextEnable.value = it.dataClass
                    }
                    _uiStateResponseRegister.value = it
                }
        }
    }

    /* register name and last name
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/


    //name register
    fun onTextFieldNameRegisterChange(name: String) {
        _nameRegister.value = name

        onRegisterFieldPersonalDataValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString()
        )

    }

    private fun isNameRegisterValid(namex: String): Boolean {

        var nameIsNotEmpty: Boolean = false
        var nameLength: Boolean = false
        var nameOnlyCharacters = false

        var messageError: String = "Validación de Name"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _registerPersonalDataErrorsUiState.value?.PersonalDataUiState


        nameIsNotEmpty = if (namex.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Ingresa tu Nombre.")
            false
        }


        nameLength = if (namex.length > 2) {
            true
        } else {
            listErrorsRegisterUiState.add("- El nombre debe ser mayor a 2 caracteres.")
            false
        }


        nameOnlyCharacters =
            if (Regex("^[a-zA-Z]+(\\s[a-zA-Z]+)*$").matches(
                    namex
                )
            ) {
                true
            } else {
                listErrorsRegisterUiState.add("- Ingresa caracteres validos.")
                false
            }

        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.NAME_REGISTER) {
                    validationStatusField =
                        if (nameIsNotEmpty && nameLength && nameOnlyCharacters) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (nameIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearNameRegister() {
        _nameRegister.value = ""
        onRegisterFieldPersonalDataValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString()
        )
    }


    //last name register -------------------------------------------------------

    fun onTextFieldLastNameRegisterChange(lastName: String) {
        _lastNameRegister.value = lastName

        onRegisterFieldPersonalDataValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString()
        )
    }

    fun isLastNameRegisterValid(lastName: String): Boolean {

        var lastNameIsNotEmpty: Boolean = false
        var lastNameLength: Boolean = false
        var lastNameOnlyCharacters = false

        var messageError: String = "Validación de Last Name"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _registerPersonalDataErrorsUiState.value?.PersonalDataUiState


        lastNameIsNotEmpty = if (lastName.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Ingresa tu Apellido.")
            false
        }


        lastNameLength = if (lastName.length > 2) {
            true
        } else {
            listErrorsRegisterUiState.add("- El Apellido debe ser mayor a 2 caracteres.")
            false
        }


        lastNameOnlyCharacters =
            if (Regex("^[a-zA-Z]+(\\s[a-zA-Z]+)*$").matches(
                    lastName
                )
            ) {
                true
            } else {
                listErrorsRegisterUiState.add("- Ingresa caracteres validos.")
                false
            }

        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.LAST_NAME_REGISTER) {
                    validationStatusField =
                        if (lastNameIsNotEmpty && lastNameLength && lastNameOnlyCharacters) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (lastNameIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearLastNamedRegister() {
        _lastNameRegister.value = ""
        onRegisterFieldPersonalDataValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString()
        )
    }


    private fun onRegisterFieldPersonalDataValid(nameRegister: String, lastNameRegister: String) {

        val isNameRegisterValid = isNameRegisterValid(nameRegister)
        val isLastNameRegisterValid = isLastNameRegisterValid(lastNameRegister)

        _buttonRegisterPersonalDataNextEnable.value = isNameRegisterValid && isLastNameRegisterValid

    }

    suspend fun registerPersonalData(name: String, lastName: String) = viewModelScope.launch {
        authenticationUseCaseContract.createUserFirebaseRemoteBdUseCase(name, lastName)
            .onStart { _uiStateResponseRegister.value = StateNetwork.Loading(true) }
            .catch { _uiStateResponseRegister.value = StateNetwork.Error(it, it.message) }
            .collect { _uiStateResponseRegister.value = it }
    }


    /* Login Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/


    //email login -------------------------------------------------------
    fun onTextFieldEmailLoginChange(emailLoginX: String) {
        _emailLogin.value = emailLoginX

        onLoginFieldsValid(
            emailLogin = emailLogin.value.toString(),
            passwordLogin = passwordLogin.value.toString(),
        )
    }

    fun isEmailLoginValid(emailLoginX: String): Boolean {

        var emailIsNotEmpty: Boolean = false
        var emailLoginValid: Boolean = false

        var messageError: String = "Validación de Email"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _loginErrorsUiState.value?.LoginUiState

        emailIsNotEmpty = if (emailLoginX.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Campo vacio.")
            false
        }

        emailLoginValid = if (Patterns.EMAIL_ADDRESS.matcher(emailLoginX).matches()) {
            true
        } else {
            listErrorsRegisterUiState.add("Ingresa un correo valido")
            false
        }

        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.EMAIL_LOGIN) {

                    validationStatusField =
                        if (emailIsNotEmpty && emailLoginValid) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (emailIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearEmailLogin() {
        _emailLogin.value = ""

        onLoginFieldsValid(
            emailLogin = emailLogin.value.toString(),
            passwordLogin = passwordLogin.value.toString(),
        )
    }


    //password login -------------------------------------------------------
    fun onTextFieldPasswordLoginChange(passwordLoginX: String) {
        _passwordLogin.value = passwordLoginX

        onLoginFieldsValid(
            emailLogin = emailLogin.value.toString(),
            passwordLogin = passwordLogin.value.toString(),
        )
    }

    fun isPasswordLoginValid(passwordLoginX: String): Boolean {

        var passwordIsNotEmpty: Boolean = false
        var passwordLength: Boolean = false
        var passwordOnlyCharacters = false

        var messageError: String = "Validación de Password"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _loginErrorsUiState.value?.LoginUiState

        passwordIsNotEmpty = if (passwordLoginX.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Ingresa una clave.")
            false
        }

        passwordLength = if (passwordLoginX.length > 5) {
            true
        } else {
            listErrorsRegisterUiState.add("- La clave debe ser mayor a 5 caracteres.")
            false
        }

        passwordOnlyCharacters =
            if (Regex("(^[a-zA-Z0-9@#\$&\\-_+()/*\"':;¡!¿?.=%,\\[\\]{}<>~^\\\\]*$)").matches(
                    passwordLoginX
                )
            ) {
                true
            } else {
                listErrorsRegisterUiState.add("- Ingresa caracteres validos.")
                false
            }

        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.PASSWORD_LOGIN) {

                    validationStatusField =
                        if (passwordIsNotEmpty && passwordLength && passwordOnlyCharacters) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (passwordIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField
    }

    fun clearPasswordLogin() {
        _passwordLogin.value = ""

        onLoginFieldsValid(
            emailLogin = emailLogin.value.toString(),
            passwordLogin = passwordLogin.value.toString(),
        )
    }


    //status validation fields LOGIN SCREEN -------------------------------------------------------
    fun onLoginFieldsValid(emailLogin: String, passwordLogin: String) {

        val isEmailValidLogin = isEmailLoginValid(emailLogin)
        val isPasswordValidLogin = isPasswordLoginValid(passwordLogin)

        _buttonLoginNextEnable.value = isEmailValidLogin && isPasswordValidLogin
    }

    suspend fun loginWithEmailAndPassword(emailLogin: String, passwordLogin: String) =
        viewModelScope.launch {
            authenticationUseCaseContract.loginWithEmailAndPasswordAuthUseCase(
                emailLogin,
                passwordLogin
            )
                .onStart { _uiStateResponseRegister.value = StateNetwork.Loading(true) }
                .catch {
                    when (it) {
                        is FirebaseAuthInvalidCredentialsException -> {
                            _uiStateResponseRegister.value = StateNetwork.Error(
                                it,
                                "La credencial de autenticación proporcionada es incorrecta, tiene un formato incorrecto o ha caducado."
                            )
                        }

                        is com.google.firebase.FirebaseTooManyRequestsException -> {
                            _uiStateResponseRegister.value = StateNetwork.Error(
                                it,
                                "Acceso desabilitado temporalmente, demasiados intentos fallidos de inicio de sesión."
                            )
                        }

                        else -> {
                            _uiStateResponseRegister.value = StateNetwork.Error(it, it.message)
                        }
                    }

                }
                .collect { _uiStateResponseRegister.value = it }
        }


    /* Account Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/
    suspend fun logout() = viewModelScope.launch {
        authenticationUseCaseContract.logoutFirebaseAuthUseCase(application.applicationContext)
            .onStart {
                Log.i("dialog", "onStart VIEWMODEL response labmda...")
                _uiStateResponseRegister.value = StateNetwork.Loading(true)
            }
            .catch {
                _uiStateResponseRegister.value = StateNetwork.Error(it, it.message)
            }
            .collect {
                _uiStateResponseRegister.value = it
            }
    }

    /* Recovery Password Screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/

    //email recovery password -------------------------------------------------------
    fun onTextFieldEmailRecoveryChange(email: String) {
        _emailRecoveryPassword.value = email

        onRecoveryPasswordFieldsValid(
            emailRecoveryPassword = emailRecoveryPassword.value.toString(),
        )
    }

    private fun isEmailRecoveryPasswordValid(emailRecovery: String): Boolean {
        var emailIsNotEmpty: Boolean = false
        var emailRegisterValid: Boolean = false

        var messageError: String = "Validación de Email"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _recoveryPasswordErrorsUiState.value?.RecoveryPassword

        emailIsNotEmpty = if (emailRecovery.isNotEmpty()) {
            true
        } else {
            listErrorsRegisterUiState.add("- Campo vacio.")
            false
        }

        emailRegisterValid = if (Patterns.EMAIL_ADDRESS.matcher(emailRecovery).matches()) {
            true
        } else {
            listErrorsRegisterUiState.add("Ingresa un correo valido")
            false
        }


        dataState?.let {
            it.forEach { registerErrorsUiState ->
                if (registerErrorsUiState.titleError == Constants.EMAIL_RECOVERY_PASSWORD) {

                    validationStatusField =
                        if (emailIsNotEmpty && emailRegisterValid) {
                            showErrorFieldBorder = false
                            true
                        } else {

                            showErrorFieldBorder = if (emailIsNotEmpty) {
                                true //se muestra el error, porque alguna validacion no paso
                            } else {
                                false //esta vacio, no se muestra el error
                            }

                            false //se muestra el error
                        }

                    registerErrorsUiState.messageError = messageError
                    registerErrorsUiState.focusInput = focusInput
                    registerErrorsUiState.showErrorFieldBorder = showErrorFieldBorder
                    registerErrorsUiState.validationStatusField = validationStatusField
                    registerErrorsUiState.listErrorsRegisterUiState = listErrorsRegisterUiState
                }
            }
        }

        return validationStatusField


    }

    fun clearEmailRecovery() {
        _emailRecoveryPassword.value = ""
        onRecoveryPasswordFieldsValid(emailRecoveryPassword = emailRecoveryPassword.value.toString())
    }

    private fun onRecoveryPasswordFieldsValid(
        emailRecoveryPassword: String,
    ) {
        val isEmailRecoveryPasswordValid = isEmailRecoveryPasswordValid(emailRecoveryPassword)

        _buttonRecoveryPasswordNextEnable.value = isEmailRecoveryPasswordValid
    }

    suspend fun recoveryPassword(emailRecovery: String) = viewModelScope.launch {
        authenticationUseCaseContract.recoveryPasswordFirebaseAuthUseCase(emailRecovery)
            .onStart {
                _uiStateResponseRegister.value = StateNetwork.Loading(true)
            }
            .catch {
                _uiStateResponseRegister.value = StateNetwork.Error(it, it.message)
            }
            .collect {
                _uiStateResponseRegister.value = it
            }
    }
}


