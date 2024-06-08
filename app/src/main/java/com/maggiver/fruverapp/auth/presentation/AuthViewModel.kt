package com.maggiver.fruverapp.auth.presentation

import android.app.Application
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthActionCodeException
import com.google.firebase.auth.FirebaseAuthEmailException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthMissingActivityForRecaptchaException
import com.google.firebase.auth.FirebaseAuthMultiFactorException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseAuthWebException
import com.maggiver.fruverapp.appCore.utils.NumberPhoneInputVisualTransformation
import com.maggiver.fruverapp.appCore.valueObject.Constants
import com.maggiver.fruverapp.appCore.valueObject.StateNetwork
import com.maggiver.fruverapp.auth.domain.RegisterAccountUseCase
import com.maggiver.fruverapp.auth.domain.domainEntities.UserDomainEntity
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
    private val registerAccountUseCase: RegisterAccountUseCase, private val application: Application
) : ViewModel() {

    /* fields layout register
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

    //button next
    private var _buttonRegisterEnable = MutableStateFlow<Boolean>(false)
    val buttonRegisterEnable: StateFlow<Boolean> = _buttonRegisterEnable.asStateFlow().stateIn(
        initialValue = false,
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000)
    )
    private var _isProgressBar = MutableLiveData<Boolean>(false)
    val isProgressBar: LiveData<Boolean> get() = _isProgressBar

    //state response request network
    private var _uiStateRegisterEmailAndPassword: MutableStateFlow<StateNetwork<Boolean>> =
        MutableStateFlow(StateNetwork.Loading(false))
    val uiStateRegisterEmailAndPassword: StateFlow<StateNetwork<Boolean>> =
        _uiStateRegisterEmailAndPassword.asStateFlow().stateIn(
            initialValue = StateNetwork.Loading(false),
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    //handleStatusUI
    private var _registerErrorsUiState =
        MutableLiveData<ListErrorRegisterUiState>(ListErrorRegisterUiState())
    val registerErrorsUiState: LiveData<ListErrorRegisterUiState> = _registerErrorsUiState
    private var _statusResponseRegister = MutableLiveData<Boolean>(false)
    val statusResponseRegister: LiveData<Boolean> = _statusResponseRegister


    /* fields layout validate Email register
    * *******************************************************************************
    * ******************************************************************************/
    private var _buttonValidateEmailRegister = MutableLiveData<Boolean>(false)
    val buttonValidateEmailRegister: LiveData<Boolean> = _buttonValidateEmailRegister

    //back : mostrar dialog para cancelar registro
    //onDestroy: cancelar registro fallido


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
            _registerErrorsUiState.value?.RegisterUiState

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
        var nameOnlyCharacters = false
        var confirmPassowrdEquals = false

        var messageError: String = "Validación de Password"
        var focusInput: Boolean = false
        var showErrorFieldBorder: Boolean = false
        var validationStatusField = false
        val listErrorsRegisterUiState = mutableListOf<String>()

        val dataState: MutableList<RegisterErrorsUiState>? =
            _registerErrorsUiState.value?.RegisterUiState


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

        nameOnlyCharacters =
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
                if (registerErrorsUiState.titleError == Constants.PASSWORD_REGISTER) {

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
            _registerErrorsUiState.value?.RegisterUiState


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

        _buttonRegisterEnable.value =
            isEmailRegisterValid && isPasswordRegisterValid && isConfirmPasswordRegisterValid

    }


    /* fields layout register
    * *******************************************************************************
    * ******************************************************************************
    * ******************************************************************************/


    suspend fun goToRegisterButtonNext(
        emailRegister: String, passwordRegister: String
    ) = viewModelScope.launch {

        registerAccountUseCase.createAccountWithEmailAndPasswordFirebaseUseCase(
            UserDomainEntity(
                emailUser = emailRegister,
                passwordUser = passwordRegister,
            )
        ).onStart {

            Log.i("register", "viewmodel Loading")
            //_isProgressBar.value = true
            _uiStateRegisterEmailAndPassword.value = StateNetwork.Loading(true)
        }.catch {
            Log.i("register", "viewmodel catch")
            //_isProgressBar.value = false
            when (it) {

                //all the exceptions firebase auth

                is FirebaseAuthActionCodeException -> {
                    //Representa la excepción que es el resultado de un código fuera de banda vencido o no válido.
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthEmailException -> {
                    //Representa la excepción que es el resultado de un intento de enviar un correo electrónico a través de Firebase Auth (por ejemplo, un correo electrónico para restablecer la contraseña).
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthInvalidCredentialsException -> {
                    //Se lanza cuando una o más de las credenciales pasadas a un método no logran identificar y/o autenticar al usuario sujeto de esa operación. Inspeccione el código de error y el mensaje para descubrir la causa específica.
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthInvalidUserException -> {
                    //Se lanza al realizar una operación en una FirebaseUserinstancia que ya no es válida.
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthMissingActivityForRecaptchaException -> {
                    //Se produce cuando la solicitud de autenticación intentó recuperar un token reCAPTCHA, pero la actividad falta o es nula.
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthMultiFactorException -> {
                    //Esta excepción se devuelve cuando un usuario que inscribió previamente un segundo factor intenta iniciar sesión y pasa el primer factor exitosamente. Esta excepción ayudará a resolver el inicio de sesión brindando información al usuario sobre el desafío del segundo factor requerido para completar la operación de inicio de sesión y brindando el método para finalizar el intento de inicio de sesión.
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthUserCollisionException -> {/*FirebaseUserSe lanza cuando no se pudo completar una operación en una instancia debido a un conflicto con otro usuario existente.*/
                    //The email address is already in use by another account.
                    _uiStateRegisterEmailAndPassword.value =
                        StateNetwork.Error(it, "Email ya registrado")
                }

                is FirebaseAuthWeakPasswordException -> {/*Se produce cuando se utiliza una contraseña débil (menos de 6 caracteres) para crear una cuenta nueva o actualizar la contraseña de una cuenta existente. Úselo getReasonpara recibir un mensaje con el motivo por el cual falló la validación y que pueda mostrar a sus usuarios.*/
                    //The given password is invalid. [ Password should be at least 6 characters ]
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthInvalidCredentialsException -> {
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseAuthWebException -> {
                    //Se lanza cuando no se puede completar una operación web.
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }

                is FirebaseNetworkException -> {
                    //A network error (such as timeout, interrupted connection or unreachable host) has occurred.
                    _uiStateRegisterEmailAndPassword.value =
                        StateNetwork.Error(it, "Se ha presentado un error de conexión")
                }

                else -> {
                    //custom error
                    _uiStateRegisterEmailAndPassword.value = StateNetwork.Error(it, it.message)
                }
            }
        }.collect {
            Log.i("register", "viewmodel collect")
            _uiStateRegisterEmailAndPassword.value = it
        }

    }


    /* fields layout validate Email register
    * *******************************************************************************
    * ******************************************************************************
    * ******************************************************************************/


    suspend fun goToRegisterValidateEmailButtonNext() {

    }


}