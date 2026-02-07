package com.example.starswars.ui.helper

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.starswars.permissions.AppRuntimePermission


/**
 * Pide VARIOS permisos a la vez.
 *
 * Devuelve una lambda "trigger" que:
 * - Si ya están concedidos -> onAllGranted()
 * - Si falta alguno -> lanza el diálogo del sistema
 *
 * onResultMap te permite ver qué ha concedido/rechazado el usuario.
 */
@Composable
fun rememberPermissionsLauncher(
    permissions: List<AppRuntimePermission>,
    onAllGranted: () -> Unit,
    onDenied: (denied: List<String>) -> Unit = {},
    onResultMap: (Map<String, Boolean>) -> Unit = {}
): () -> Unit {
    val context = LocalContext.current

    // Solo pedimos los que aplican a este SDK (ej. POST_NOTIFICATIONS solo API33+)
    val permissionsToRequest = remember(permissions) {
        permissions.filter { it.appliesToDevice() }.map { it.permission }
    }
    var a = ""
    permissionsToRequest.forEach { s -> a += s }
    Log.d("Comprobaciones", "PermissionToRequest: ${a}")
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        onResultMap(result)

        val denied = result.filterValues { granted -> !granted }.keys.toList()
        if (denied.isEmpty()) onAllGranted() else onDenied(denied)
    }

    return remember(permissionsToRequest) {
        //Devuelve esta función lambda
        {
            Log.d("Comprobaciones", "Pasa por return")
            // Si no hay nada que pedir (por SDK), lo damos por concedido
            if (permissionsToRequest.isEmpty()) {
                onAllGranted() //Qué hacer cuando está todo concedido
                return@remember //finaliza la ejecución del bloque remember {} sin salir de la función que lo contiene.
            }
            val allGranted = permissionsToRequest.all { perm ->
                Log.d("Comprobaciones", "${perm} -> ${ContextCompat.checkSelfPermission(context, perm)}")
                ContextCompat.checkSelfPermission(context, perm) == PackageManager.PERMISSION_GRANTED
            }

            Log.d("Comprobaciones", "AllGranted -> ${allGranted}")

            if (allGranted) {
                Log.d("Comprobaciones", "Pasa por allGranted")
                onAllGranted() //Ya están todos concedidos
            } else {
                Log.d("Comprobaciones", "Pasa por false")
                // COMPROBACIÓN CLAVE:
                val activity = context as? Activity
                val shouldShowRationale = permissionsToRequest.any { perm ->
                    activity?.let { ActivityCompat.shouldShowRequestPermissionRationale(it, perm) } ?: false
                }

                if (shouldShowRationale) {
                    // Si llegamos aquí y NO están concedidos, es que el usuario
                    // los bloqueó en Ajustes o marcó "No volver a preguntar"
                    Log.d("Comprobaciones", "Permiso bloqueado permanentemente. Redirigiendo a Ajustes.")

                    // Aquí podrías mostrar un Dialog propio explicando:
                    // "Necesitamos el permiso, ve a ajustes" y luego llamar a:
                    abrirAjustes(context = context)
                } else {
                    Log.d("Comprobaciones", "Lanzando popup del sistema")
                    launcher.launch(permissionsToRequest.toTypedArray())
                }
            }
        }
    }
}

fun abrirAjustes(context: Context) {
    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = Uri.fromParts("package", context.packageName, null)
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(intent)

}