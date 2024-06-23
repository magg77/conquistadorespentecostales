package com.maggiver.conquistadorespentecostales.auth.data.repository

import android.content.Context
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.AuthResult
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import com.maggiver.conquistadorespentecostales.appCore.valueObject.StateNetwork
import com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server.NetworkHostFirebaseRemoteBdContract
import com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server.NetworkServiceAuthenticatorContract
import com.maggiver.conquistadorespentecostales.auth.domain.domainEntities.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject


/**
 * Created by
 * @AUTHOR: Daniel Maggiver Acevedo
 * @NICK_NAME: mackgaru
 * @DATE: 13,mayo,2024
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

class AuthenticationRepository @Inject constructor(
    private val networkServiceAuthenticator: NetworkServiceAuthenticatorContract,
    private val networkHostFirebaseRemoteBd: NetworkHostFirebaseRemoteBdContract
) :
    AuthenticationRepositoryContract {


    override suspend fun createAccountWithEmailAndPasswordFirebaseAuthRepository(
        emailRegister: String, passwordRegister: String
    ): Flow<StateNetwork<Boolean>> = flow {

        val responseAuthResult: AuthResult? =
            networkServiceAuthenticator.createAccountWithEmailAndPasswordFirebaseAuthService(
                emailRegister, passwordRegister
            )

        if (responseAuthResult != null) {

            /*var uid1 = UUID.randomUUID().mostSignificantBits
            var uid2 = UUID.randomUUID()
            var uid3 = responseAuthResult.user!!.uid*/

            Constants.USER_LOCAL =
                User(uid = responseAuthResult.user!!.uid, emailUser = emailRegister)

            emit(StateNetwork.Success(true))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun sendEmailVerificationFirebaseAuthRepository(): Boolean {
        return networkServiceAuthenticator.sendEmailVerificationFirebaseAuthService()
    }

    override suspend fun verifyEmailFirebaseAuthRepository(): Flow<StateNetwork<Boolean>> = flow {
        while (true) {
            val verifiedEmail = networkServiceAuthenticator.verifyEmailFirebaseAuthService()
            emit(StateNetwork.Success(verifiedEmail))

            if (verifiedEmail) {

                Constants.USER_LOCAL.isEmailVerified = true
                break

            }
            delay(1000L)
        }
    }


    override suspend fun createUserFirebaseRemoteBdRepository(
        name: String,
        lastName: String
    ): Flow<StateNetwork<Boolean>> =
        flow {

            val pattern = "dd-MM-yyyy - HH:mm:ss z"
            val simpleDateFormat1: SimpleDateFormat = SimpleDateFormat(pattern, Locale.getDefault())
            val date = simpleDateFormat1.format(Date())
            val dateToString: Date = simpleDateFormat1.parse(date!!)

            Constants.USER_LOCAL.apply {
                uid = Constants.USER_LOCAL.uid
                nameUser = name
                lastNameUser = lastName
                emailUser = Constants.USER_LOCAL.emailUser
                isEmailVerified = Constants.USER_LOCAL.isEmailVerified
                phoneNumber = ""
                dateRegisterAt = dateToString
                isRegisterSuccessfully = true
                lastLoginDate = dateToString
                isLoginSuccessfully = true
                providerTypeLogin = Constants.EMAIL_AND_PASSWORD
            }

            val createDocumentBd: Boolean =
                networkHostFirebaseRemoteBd.createUserFirebaseRemoteBd(Constants.USER_LOCAL)

            emit(StateNetwork.Success(createDocumentBd))
        }

    override suspend fun loginWithEmailAndPasswordAuthRepository(
        emailLogin: String,
        passwordLogin: String
    ): Flow<StateNetwork<Boolean>> = flow {

        val pattern = "dd-MM-yyyy - HH:mm:ss z"
        val simpleDateFormat1: SimpleDateFormat = SimpleDateFormat(pattern, Locale.getDefault())
        val date = simpleDateFormat1.format(Date())
        val dateToString: Date = simpleDateFormat1.parse(date)!!


        //login with email and password in firebase auth
        val loginResult: AuthResult =
            networkServiceAuthenticator.loginWithEmailAndPasswordAuthService(
                emailLogin,
                passwordLogin
            )

        //update lastLoginDate and isLoginSuccessfully in firebase remote bd
        var updateStatusLogin: Boolean =
            networkHostFirebaseRemoteBd.updateLoginUserFirebaseRemoteBd(
                loginResult.user!!.uid,
                lastLoginDate = dateToString,
                isLoginSuccessfully = true
            )

        //get data User from firebase remote bd
        var getDataLoginUser: User? =
            networkHostFirebaseRemoteBd.getUserFirebaseRemoteBd(loginResult.user!!.uid)

        if (loginResult.user != null && updateStatusLogin && getDataLoginUser != null) {

            //update object USER_LOCAL with data User remote bd
            Constants.USER_LOCAL.apply {
                this.uid = loginResult.user!!.uid
                this.nameUser = getDataLoginUser.nameUser
                this.lastNameUser = getDataLoginUser.lastNameUser
                this.emailUser = getDataLoginUser.emailUser
                this.isEmailVerified = getDataLoginUser.isEmailVerified
                this.phoneNumber = getDataLoginUser.phoneNumber
                this.dateRegisterAt = getDataLoginUser.dateRegisterAt
                this.isRegisterSuccessfully = getDataLoginUser.isRegisterSuccessfully
                this.lastLoginDate = getDataLoginUser.lastLoginDate
                this.isLoginSuccessfully = getDataLoginUser.isLoginSuccessfully
            }


            /*TODO: -SAVE data User in bd Local*/

            emit(StateNetwork.Success(true))

        } else {
            emit(StateNetwork.Success(false))
        }

    }

    override suspend fun logoutFirebaseAuthRepository(context: Context): Flow<StateNetwork<Boolean>> =
        flow {

            val pattern = "dd-MM-yyyy - HH:mm:ss z"
            val simpleDateFormat1: SimpleDateFormat = SimpleDateFormat(pattern, Locale.getDefault())
            val date = simpleDateFormat1.format(Date())
            val dateToString: Date = simpleDateFormat1.parse(date)!!

            //update lastLoginDate and isLoginSuccessfully in firebase remote bd
            var updateStatusLogin: Boolean =
                networkHostFirebaseRemoteBd.updateLogoutUserFirebaseRemoteBd(
                    Constants.USER_LOCAL.uid,
                    isLoginSuccessfully = false
                )

            networkServiceAuthenticator.logoutFirebaseAuthService(context)
            emit(StateNetwork.Success(true))
        }

    override suspend fun recoveryPasswordFirebaseAuthRepository(emailResetPassword: String): Flow<StateNetwork<Boolean>> =
        flow {
            networkServiceAuthenticator.recoveryPasswordFirebaseAuthService(emailResetPassword)
            emit(StateNetwork.Success(true))
        }

    override suspend fun signInWithCredentialRepository(credential: AuthCredential): Flow<StateNetwork<Boolean>> =
        flow {
            val authCredential = networkServiceAuthenticator.signInWithCredentialService(credential)

            if (authCredential != null) {

                val pattern = "dd-MM-yyyy - HH:mm:ss z"
                val simpleDateFormat1: SimpleDateFormat =
                    SimpleDateFormat(pattern, Locale.getDefault())
                val date = simpleDateFormat1.format(Date())
                val dateToString: Date = simpleDateFormat1.parse(date)!!


                //consultar si existe el documento en firebase bd
                var getData =
                    networkHostFirebaseRemoteBd.getUserFirebaseRemoteBd(authCredential.user!!.uid)
                if (getData != null) {
                    authCredential.user?.let { authCredential ->
                        Constants.USER_LOCAL.apply {
                            uid = authCredential.uid
                            nameUser = authCredential.displayName.toString()
                            lastNameUser = ""
                            emailUser = authCredential.email.toString()
                            isEmailVerified = authCredential.isEmailVerified
                            phoneNumber = authCredential.phoneNumber.toString()
                            dateRegisterAt = getData.dateRegisterAt
                            isRegisterSuccessfully = true
                            lastLoginDate = dateToString
                            isLoginSuccessfully = true
                            providerTypeLogin = Constants.GOOGLE_AUTH
                        }
                    }
                } else {
                    authCredential.user?.let { authCredential ->
                        Constants.USER_LOCAL.apply {
                            uid = authCredential.uid
                            nameUser = authCredential.displayName.toString()
                            lastNameUser = ""
                            emailUser = authCredential.email.toString()
                            isEmailVerified = authCredential.isEmailVerified
                            phoneNumber = authCredential.phoneNumber.toString()
                            dateRegisterAt = dateToString
                            isRegisterSuccessfully = true
                            lastLoginDate = dateToString
                            isLoginSuccessfully = true
                            providerTypeLogin = Constants.GOOGLE_AUTH
                        }
                    }
                }

                var temp = Constants.USER_LOCAL
                networkHostFirebaseRemoteBd.createUserFirebaseRemoteBd(Constants.USER_LOCAL)


                /*TODO: -SAVE data User in bd Local*/

                emit(StateNetwork.Success(true))
            } else {
                emit(StateNetwork.Success(false))
            }
        }


}