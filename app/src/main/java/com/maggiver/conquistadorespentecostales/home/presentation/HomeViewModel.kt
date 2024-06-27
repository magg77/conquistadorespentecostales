package com.maggiver.conquistadorespentecostales.home.presentation

import android.app.Application
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.maggiver.conquistadorespentecostales.appCore.valueObject.StateNetwork
import com.maggiver.conquistadorespentecostales.home.domain.HomeUseCaseContract
import com.maggiver.conquistadorespentecostales.home.domain.entities.Attendance
import com.maggiver.conquistadorespentecostales.home.domain.entities.CountAttendance
import com.maggiver.conquistadorespentecostales.home.domain.entities.Sede
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 25,junio,2024
 * @COMPAN: Juice
 * @EMAIL: escenariopaloma@gmail.co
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
class HomeViewModel @Inject constructor(
    private val homeUseCaseContract: HomeUseCaseContract,
    private val application: Application
) : ViewModel() {


    /* Personal data screen
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * *******************************************************************************
    * ******************************************************************************/

    //state response request network
    private var _uiStateResponseHome: MutableStateFlow<StateNetwork<List<Sede>>> =
        MutableStateFlow(StateNetwork.Loading(false))
    val uiStateResponseHome: StateFlow<StateNetwork<List<Sede>>> =
        _uiStateResponseHome.asStateFlow().stateIn(
            initialValue = StateNetwork.Loading(false),
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )

    //state response request network
    private var _uiStateResponseHomeStatus: MutableStateFlow<StateNetwork<Boolean>> =
        MutableStateFlow(StateNetwork.Loading(false))
    val uiStateResponseHomeStatus: StateFlow<StateNetwork<Boolean>> =
        _uiStateResponseHomeStatus.asStateFlow().stateIn(
            initialValue = StateNetwork.Loading(false),
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )


    //assistantName
    private val _buttonAttendanceNextEnable: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val buttonAttendanceNextEnable: StateFlow<Boolean> =
        _buttonAttendanceNextEnable.asStateFlow().stateIn(
            initialValue = false,
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000)
        )


    private val _listAttendance: MutableLiveData<List<Attendance>> = MutableLiveData(listOf())
    val listAttendance: LiveData<List<Attendance>> = _listAttendance

    private val _listMunicipios: MutableLiveData<List<Sede>> = MutableLiveData(listOf())
    val listMunicipios: LiveData<List<Sede>> = _listMunicipios

    private val _sedesIpuc: MutableLiveData<List<String>> = MutableLiveData(listOf())
    val sedesIpuc: LiveData<List<String>> = _sedesIpuc


    //save
    private val _selectedMunicipio: MutableLiveData<String> = MutableLiveData(null)
    val selectedMunicipio: LiveData<String> = _selectedMunicipio

    private val _selectedIpucSede: MutableLiveData<String> = MutableLiveData("")
    val selectedIpucSede: LiveData<String> = _selectedIpucSede

    private val _accommodationUser: MutableLiveData<String> = MutableLiveData("")
    val accommodationUser: LiveData<String> = _accommodationUser

    private val listMunicipiosAttendanceOperation: MutableList<CountAttendance> = mutableListOf()
    private val _listMunicipiosAttendance: MutableLiveData<List<CountAttendance>> = MutableLiveData(mutableListOf())
    val listMunicipiosAttendance: LiveData<List<CountAttendance>> = _listMunicipiosAttendance


    init {
        viewModelScope.launch {

            //get list attendance


            //get list municipios and sedes ipuc
            homeUseCaseContract.getMunicipiosAndSedesIpucUseCase()
                .onStart {
                    _uiStateResponseHome.value = StateNetwork.Loading(false)
                }
                .catch {
                    _uiStateResponseHome.value = StateNetwork.Error(it, it.message)
                }
                .collect {
                    _listMunicipios.value = it.dataClass!!
                    _uiStateResponseHome.value = it
                }

            homeUseCaseContract.getAttendanceUseCase()
                .onStart { }
                .catch { }
                .collect {
                    _listAttendance.value = it.dataClass!!

                    var listComparable: List<Attendance> = it.dataClass
                    var municipio: String = ""
                    var municipioRepeat: Int = 0

                    //Log.i("listAttendance", it.dataClass.toString())

                    it.dataClass.forEachIndexed { index, attendance ->
                        listComparable.forEachIndexed { index2, attendance2 ->

                            if (attendance.municipio == attendance2.municipio) {
                                municipio = attendance.municipio
                                municipioRepeat += 1
                            }

                            if (index2 == listComparable.size - 1) {

                                if (listMunicipiosAttendanceOperation.size == 0) {
                                    listMunicipiosAttendanceOperation.add(
                                        CountAttendance(
                                            municipio = municipio,
                                            asistenciaMunicipio = municipioRepeat,
                                            asistenciaTotal = it.dataClass.size
                                        )
                                    )
                                } else {
                                    if (validationListMunicipios(municipio)) {
                                        listMunicipiosAttendanceOperation.add(
                                            CountAttendance(
                                                municipio = municipio,
                                                asistenciaMunicipio = municipioRepeat,
                                                asistenciaTotal = it.dataClass.size
                                            )
                                        )
                                    }
                                }
                                municipioRepeat = 0
                            }
                        }
                    }
                    _listMunicipiosAttendance.value = listMunicipiosAttendanceOperation
                }//end collect

        }
    }

    fun validationListMunicipios(municipio: String): Boolean {
        var status: Boolean = false
        listMunicipiosAttendanceOperation.forEachIndexed { index3, countAttendance3 ->
            if (countAttendance3.municipio == municipio) {
                status = false
                return status
            } else {
                status = true
            }
        }
        return status
    }

    fun chargedSedesIpuc(value: List<String>) {
        _sedesIpuc.value = value
    }

    fun selectedMunicipio(municipio: String) {
        _selectedMunicipio.value = municipio
        validationFields()
    }

    fun selectedIpucSede(ipucSede: String) {
        _selectedIpucSede.value = ipucSede
        validationFields()
    }

    fun accommodationUser(accommodation: String) {
        _accommodationUser.value = accommodation
        validationFields()
    }

    fun validationFields() {
        if (selectedMunicipio.value != null && selectedIpucSede.value != "" && accommodationUser.value != "") {
            _buttonAttendanceNextEnable.value = true
        }
    }

    suspend fun registerAttendance() = viewModelScope.launch {

        homeUseCaseContract.registerAttendanceUseCase(
            Attendance(
                municipio = selectedMunicipio.value.toString(),
                ipucsede = selectedIpucSede.value.toString(),
                accommodationUser = if (accommodationUser.value.toString() == "Si") true else false
            )
        ).onStart {
            _uiStateResponseHomeStatus.value = StateNetwork.Loading(true)
        }.catch {
            _uiStateResponseHomeStatus.value = StateNetwork.Error(it, it.message)
        }.collect {
            _uiStateResponseHomeStatus.value = it
        }


    }


}