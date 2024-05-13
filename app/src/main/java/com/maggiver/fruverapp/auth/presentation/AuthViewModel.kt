package com.maggiver.fruverapp.auth.presentation

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.State
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maggiver.fruverapp.appCore.utils.NumberPhoneInputVisualTransformation
import com.maggiver.fruverapp.auth.domain.UserCaseAuthContract
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import timber.log.Timber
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
class AuthViewModel @Inject constructor(private val userCaseAuth: UserCaseAuthContract) :
    ViewModel() {


    /* fields layout register
    * *******************************************************************************
    * ******************************************************************************
    * ******************************************************************************/

    @Inject
    lateinit var visualTransformationNumber: NumberPhoneInputVisualTransformation

    //email register -------------------------------------------------------
    private val _emailRegister: MutableLiveData<String> = MutableLiveData("")
    val emailRegister: LiveData<String>
        get() = _emailRegister

    fun onTextFieldEmailRegisterChange(email: String) {
        _emailRegister.value = email

        isEmailRegisterValid(emailRegister.value.toString())
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = confirmPasswordRegister.value.toString()
        )
    }

    private val _isErrorEmailRegister = MutableLiveData<Boolean>(true)
    val isErrorEmailRegister: LiveData<Boolean> = _isErrorEmailRegister

    private fun isEmailRegisterValid(emailRegister: String): Boolean {
        return if (emailRegister.isNotEmpty()) {
            var emailRegisterLength: Boolean = false
            if (Patterns.EMAIL_ADDRESS.matcher(emailRegister).matches()) {
                _isErrorEmailRegister.value = true
                emailRegisterLength = true
            } else {
                _isErrorEmailRegister.value = false
                emailRegisterLength = false
            }
            emailRegisterLength
        } else {
            true
        }
    }


    fun clearEmailRegister() {
        _emailRegister.value = ""
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = confirmPasswordRegister.value.toString()
        )
    }



    //password register -------------------------------------------------------
    private var _passwordRegister = MutableLiveData<String>("")
    val passwordRegister: LiveData<String> = _passwordRegister

    fun onTextFieldNameRegisterChange(name: String) {
        _passwordRegister.value = name

        isPasswordRegisterValid(passwordRegister.value.toString())
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = confirmPasswordRegister.value.toString()
        )
    }

    private var _isErrorPasswordRegister = MutableLiveData<Boolean>(true)
    val isErrorPasswordRegister: LiveData<Boolean> = _isErrorPasswordRegister

    private fun isPasswordRegisterValid(passwordRegister: String): Boolean {
        var passwordLength: Boolean = false
        if (passwordRegister.length > 2) {
            _isErrorPasswordRegister.value = true
            passwordLength = true
        } else {
            _isErrorPasswordRegister.value = false
            passwordLength = false
        }

        var nameOnlyCharacters = false
        if (Pattern.compile("[a-zA-Z]*").matcher(passwordRegister).matches()) {
            _isErrorPasswordRegister.value = true
            nameOnlyCharacters = true
        } else {
            _isErrorPasswordRegister.value = false
            nameOnlyCharacters = false
        }

        return passwordLength && nameOnlyCharacters
    }

    fun clearPasswordRegister() {
        _passwordRegister.value = ""
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = confirmPasswordRegister.value.toString()
        )
    }


    //confirm password register -------------------------------------------------------
    private val _confirmPasswordRegister = MutableLiveData<String>("")
    val confirmPasswordRegister: LiveData<String>
        get() = _confirmPasswordRegister

    fun onTextFieldLastNameRegisterChange(lastName: String) {
        _confirmPasswordRegister.value = lastName

        isConfirmPasswordRegisterValid(confirmPasswordRegister.value.toString())
        onRegisterFieldsValid(
            emailRegister = emailRegister.value.toString(),
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = confirmPasswordRegister.value.toString()
        )
    }

    private var _isErrorPasswordConfirmRegister = MutableLiveData<Boolean>(true)
    val isErrorPasswordConfirmRegister: LiveData<Boolean> = _isErrorPasswordConfirmRegister

    private fun isConfirmPasswordRegisterValid(confirPasswordRegister: String): Boolean {

        var confirmPasswordLenght: Boolean = false
        var confirmPasswordLengthOnlyCharacters = false
        var confirmPassowrdEquals = false

        if (confirPasswordRegister.length > 2) {
            _isErrorPasswordConfirmRegister.value = true
            confirmPasswordLenght = true
        } else {
            _isErrorPasswordConfirmRegister.value = false
            confirmPasswordLenght = false
        }

        if (Pattern.compile("[a-zA-Z]*").matcher(confirPasswordRegister).matches()) {
            _isErrorPasswordConfirmRegister.value = true
            confirmPasswordLengthOnlyCharacters = true
        } else {
            _isErrorPasswordConfirmRegister.value = false
            confirmPasswordLengthOnlyCharacters = false
        }

        if (confirmPasswordRegister.value.equals(passwordRegister.value)) {
            _isErrorPasswordConfirmRegister.value = true
            confirmPassowrdEquals = true
        } else {
            _isErrorPasswordConfirmRegister.value = false
            confirmPassowrdEquals = false
        }

        return confirmPasswordLenght && confirmPasswordLengthOnlyCharacters && confirmPassowrdEquals
    }

    fun clearConfirmPasswordRegister() {
        _confirmPasswordRegister.value = ""
        onRegisterFieldsValid(
            passwordRegister = passwordRegister.value.toString(),
            confirmPasswordRegister = confirmPasswordRegister.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }


    //status validation fields register -------------------------------------------------------
    private var _isProgressBar = MutableLiveData<Boolean>()
    val isProgressBar: LiveData<Boolean>
        get() = _isProgressBar

    private var _buttonRegisterEnable = MutableStateFlow<Boolean>(false)
    val buttonRegisterEnable: StateFlow<Boolean> = _buttonRegisterEnable.asStateFlow()
        .stateIn(
            initialValue = false,
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    private fun onRegisterFieldsValid(
        emailRegister: String,
        passwordRegister: String,
        confirmPasswordRegister: String
    ) {
        _buttonRegisterEnable.value =
            isPasswordRegisterValid(passwordRegister) &&
                    isConfirmPasswordRegisterValid(confirmPasswordRegister) &&
                    isEmailRegisterValid(emailRegister)
    }

    suspend fun goToRegisterButtonNext(
        emailRegister: State<String>,
        passwordRegister: String,
        confirmPasswordRegister: State<String>
    ) {
        Timber.tag("register")
            .i(emailRegister.value+"\n"
                    +passwordRegister+"\n"
                    +confirmPasswordRegister.value)
        _isProgressBar.value = true
        delay(3000)
        _isProgressBar.value = false
    }


    /* fields layout register
    * *******************************************************************************
    * ******************************************************************************
    * ******************************************************************************/




}