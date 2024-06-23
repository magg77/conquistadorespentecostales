package com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server

import android.content.Context
import com.google.android.gms.auth.api.identity.Identity
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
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

class NetworkServiceAuthenticator @Inject constructor(private val serviceAuthenticator: FirebaseAuth) :
    NetworkServiceAuthenticatorContract {

    override suspend fun createAccountWithEmailAndPasswordFirebaseAuthService(
        emailRegister: String,
        passwordRegister: String
    ): AuthResult? {

        //serviceAuthenticator.currentUser.uid.orEmpty()

        return serviceAuthenticator.createUserWithEmailAndPassword(
            emailRegister, passwordRegister
        ).await()

    }

    override suspend fun sendEmailVerificationFirebaseAuthService(): Boolean = runCatching {
        serviceAuthenticator.currentUser?.sendEmailVerification()?.await()
    }.isSuccess


    override suspend fun verifyEmailFirebaseAuthService(): Boolean {
        serviceAuthenticator.currentUser?.reload()?.await()
        return serviceAuthenticator.currentUser?.isEmailVerified ?: false
    }

    override suspend fun loginWithEmailAndPasswordAuthService(
        emailLogin: String,
        passwordLogin: String
    ): AuthResult {

        var result: AuthResult =
            serviceAuthenticator.signInWithEmailAndPassword(emailLogin, passwordLogin).await()
        return result
    }

    override suspend fun logoutFirebaseAuthService(context: Context) {
        serviceAuthenticator.signOut()

        val signInClient = Identity.getSignInClient(context)
        signInClient.signOut()

    }

    override suspend fun recoveryPasswordFirebaseAuthService(emailRecovery: String) {
       serviceAuthenticator.sendPasswordResetEmail(emailRecovery).await()
    }

    override suspend fun signInWithCredentialService(credential: AuthCredential): AuthResult {
        val loging: AuthResult = serviceAuthenticator.signInWithCredential(credential).await()
        return loging
    }

}