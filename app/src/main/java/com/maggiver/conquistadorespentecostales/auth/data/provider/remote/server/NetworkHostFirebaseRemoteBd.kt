package com.maggiver.conquistadorespentecostales.auth.data.provider.remote.server

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.maggiver.conquistadorespentecostales.appCore.valueObject.Constants
import com.maggiver.conquistadorespentecostales.auth.domain.domainEntities.User
import kotlinx.coroutines.tasks.await
import java.util.Date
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

class NetworkHostFirebaseRemoteBd @Inject constructor(private val firebaseFirestore: FirebaseFirestore) :
    NetworkHostFirebaseRemoteBdContract {

    override suspend fun createUserFirebaseRemoteBd(user: User): Boolean =
        runCatching {
            //val generateId = firebaseFirestore.collection("cities").document()

            var temp = user

            firebaseFirestore.collection(Constants.USER_COLLECTION).document(user.uid).set(user, SetOptions.merge())
                .await()
        }.isSuccess


    override suspend fun updateLoginUserFirebaseRemoteBd(
        uid: String,
        lastLoginDate: Date,
        isLoginSuccessfully: Boolean
    ): Boolean = kotlin.runCatching {

        firebaseFirestore.collection(Constants.USER_COLLECTION).document(uid)
            .update("lastLoginDate", lastLoginDate, "isLoginSuccessfully", isLoginSuccessfully)
            .await()

    }.isSuccess

    override suspend fun updateLogoutUserFirebaseRemoteBd(
        uid: String,
        isLoginSuccessfully: Boolean
    ): Boolean = runCatching {
        firebaseFirestore.collection(Constants.USER_COLLECTION).document(uid)
            .update( "isLoginSuccessfully", isLoginSuccessfully)
            .await()
    }.isSuccess


    override suspend fun getUserFirebaseRemoteBd(uid: String): User? {
        return firebaseFirestore.collection(Constants.USER_COLLECTION).document(uid).get().await()
            .toObject(User::class.java)
    }

}