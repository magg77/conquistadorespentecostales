package com.maggiver.conquistadorespentecostales.appCore.di

import com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server.NetworkHostFirebaseRemoteBd
import com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server.NetworkHostFirebaseRemoteBdContract
import com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server.NetworkServiceAuthenticator
import com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server.NetworkServiceAuthenticatorContract
import com.maggiver.conquistadorespentecostales.auth.data.repository.AuthenticationRepository
import com.maggiver.conquistadorespentecostales.auth.data.repository.AuthenticationRepositoryContract
import com.maggiver.conquistadorespentecostales.auth.domain.AuthenticationUseCase
import com.maggiver.conquistadorespentecostales.auth.domain.AuthenticationUseCaseContract
import com.maggiver.conquistadorespentecostales.home.data.provider.remote.HomeNetworkHostFirebaseRemoteBd
import com.maggiver.conquistadorespentecostales.home.data.provider.remote.HomeNetworkHostFirebaseRemoteBdContract
import com.maggiver.conquistadorespentecostales.home.data.repository.HomeRepository
import com.maggiver.conquistadorespentecostales.home.data.repository.HomeRepositoryContract
import com.maggiver.conquistadorespentecostales.home.domain.HomeUseCase
import com.maggiver.conquistadorespentecostales.home.domain.HomeUseCaseContract
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 07,mayo,2024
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
 
@Module
@InstallIn(ViewModelComponent::class)
abstract class ModuleBindsContracts {

    //Autenticacion
    @Binds
    abstract fun registerUseCase(registerUseCase: AuthenticationUseCase): AuthenticationUseCaseContract

    @Binds
    abstract fun registerRepository(registerRepository: AuthenticationRepository): AuthenticationRepositoryContract

    @Binds
    abstract fun networkServiceAuthenticator(networkServiceAuthenticator: NetworkServiceAuthenticator): NetworkServiceAuthenticatorContract

    @Binds
    abstract fun networkHostFirebaseRemoteBd(networkHostFirebaseRemoteBd: NetworkHostFirebaseRemoteBd): NetworkHostFirebaseRemoteBdContract


    //HOME MASTER APP
    @Binds
    abstract fun homeUseCase(homeUseCase: HomeUseCase): HomeUseCaseContract

    @Binds
    abstract fun homeRepository(homeRepository: HomeRepository): HomeRepositoryContract

    @Binds
    abstract fun networkHostHomeFirebaseRemoteBd(networkHostHomeFirebaseRemoteBd: HomeNetworkHostFirebaseRemoteBd): HomeNetworkHostFirebaseRemoteBdContract


}

