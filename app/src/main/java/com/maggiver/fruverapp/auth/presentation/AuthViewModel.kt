package com.maggiver.fruverapp.auth.presentation

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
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


    //fields layout register*********************************************

    @Inject
    lateinit var visualTransformationNumber: NumberPhoneInputVisualTransformation

    //name register
    private var _nameRegister = MutableLiveData<String>("")
    val nameRegister: LiveData<String> = _nameRegister

    fun onTextFieldNameRegisterChange(name: String) {
        _nameRegister.value = name

        isNameRegisterValid(nameRegister.value.toString())
        onRegisterFieldsValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }

    private var _isErrorNameRegister = MutableLiveData<Boolean>(true)
    val isErrorNameRegister: LiveData<Boolean> = _isErrorNameRegister

    private fun isNameRegisterValid(nameRegister: String): Boolean {
        var nameLenght: Boolean = false
        if (nameRegister.length > 2) {
            _isErrorNameRegister.value = true
            nameLenght = true
        } else {
            _isErrorNameRegister.value = false
            nameLenght = false
        }

        var nameOnlyCharacters = false
        if (Pattern.compile("[a-zA-Z]*").matcher(nameRegister).matches()) {
            _isErrorNameRegister.value = true
            nameOnlyCharacters = true
        } else {
            _isErrorNameRegister.value = false
            nameOnlyCharacters = false
        }

        return nameLenght && nameOnlyCharacters
    }

    fun clearNameRegister() {
        _nameRegister.value = ""
        onRegisterFieldsValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }


    //lastname register -------------------------------------------------------
    private val _lastNameRegister = MutableLiveData<String>("")
    val lastNameRegister: LiveData<String>
        get() = _lastNameRegister

    fun onTextFieldLastNameRegisterChange(lastName: String) {
        _lastNameRegister.value = lastName

        isLastNameRegisterValid(lastNameRegister.value.toString())
        onRegisterFieldsValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }

    private var _isErrorLastNameRegister = MutableLiveData<Boolean>(true)
    val isErrorLastNameRegister: LiveData<Boolean> = _isErrorLastNameRegister

    private fun isLastNameRegisterValid(lastNameRegister: String): Boolean {
        var lastNameLenght: Boolean = false
        if (lastNameRegister.length > 2) {
            _isErrorLastNameRegister.value = true
            lastNameLenght = true
        } else {
            _isErrorLastNameRegister.value = false
            lastNameLenght = false
        }

        var lastNameLengthOnlyCharacters = false
        if (Pattern.compile("[a-zA-Z]*").matcher(lastNameRegister).matches()) {
            _isErrorLastNameRegister.value = true
            lastNameLengthOnlyCharacters = true
        } else {
            _isErrorLastNameRegister.value = false
            lastNameLengthOnlyCharacters = false
        }

        return lastNameLenght && lastNameLengthOnlyCharacters
    }

    fun clearLastNameRegister() {
        _lastNameRegister.value = ""
        onRegisterFieldsValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }


    //email register -------------------------------------------------------
    private val _emailRegister: MutableLiveData<String> = MutableLiveData("")
    val emailRegister: LiveData<String>
        get() = _emailRegister

    fun onTextFieldEmailRegisterChange(email: String) {
        _emailRegister.value = email

        isEmailRegisterValid(emailRegister.value.toString())
        onRegisterFieldsValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString(),
            emailRegister = emailRegister.value.toString()
        )
    }

    private val _isErrorEmailRegister = MutableLiveData<Boolean>(true)
    val isErrorEmailRegister: LiveData<Boolean> = _isErrorEmailRegister

    private fun isEmailRegisterValid(emailRegister: String): Boolean{
        if (emailRegister.isNotEmpty()) {
            var emailRegisterLength: Boolean = false
            if (Patterns.EMAIL_ADDRESS.matcher(emailRegister).matches()) {
                _isErrorEmailRegister.value = true
                emailRegisterLength = true
            } else {
                _isErrorEmailRegister.value = false
                emailRegisterLength = false
            }
            return emailRegisterLength
        } else {
            return true
        }

    }


    fun clearEmailRegister() {
        _emailRegister.value = ""
        onRegisterFieldsValid(
            nameRegister = nameRegister.value.toString(),
            lastNameRegister = lastNameRegister.value.toString(),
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
        nameRegister: String,
        lastNameRegister: String,
        emailRegister: String
    ) {
        _buttonRegisterEnable.value =
            isNameRegisterValid(nameRegister) &&
                    isLastNameRegisterValid(lastNameRegister) &&
                    isEmailRegisterValid(emailRegister)
    }

    suspend fun goToRegisterButtonNext() {
        _isProgressBar.value = true
        delay(3000)
        _isProgressBar.value = false
    }

    //fields layout register*********************************************


    fun getAuth() = liveData {
        emit(userCaseAuth.invoke())
    }


}