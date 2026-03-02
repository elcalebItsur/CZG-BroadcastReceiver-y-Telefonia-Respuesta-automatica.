package net.ivanvega.mitelefoniacompose

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.provider.Telephony
import android.telephony.SmsMessage
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
import androidx.lifecycle.viewmodel.compose.viewModel

=======
>>>>>>> b3ce70f (Completed)
import net.ivanvega.mitelefoniacompose.ui.theme.MiTelefoniaComposeTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import android.widget.Toast

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiTelefoniaComposeTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
<<<<<<< HEAD
fun SystemBroadcastReceiver(
    systemAction: String,
    onSystemEvent: (intent: Intent?) -> Unit
) {
    // Grab the current context in this part of the UI tree
    val context = LocalContext.current
    // Safely use the latest onSystemEvent lambda passed to the function
    val currentOnSystemEvent by rememberUpdatedState(onSystemEvent)
    // If either context or systemAction changes, unregister and register again
    DisposableEffect(context, systemAction) {
        val intentFilter = IntentFilter(systemAction)
        val broadcast = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                currentOnSystemEvent(intent)
            }
        }
        context.registerReceiver(broadcast, intentFilter)
        // When the effect leaves the Composition, remove the callback
        onDispose {
            context.unregisterReceiver(broadcast)
        }
    }
}

@Composable
fun HomeScreen(homeViewModel: ScreenViewModel = viewModel()) {

    SystemBroadcastReceiver(Telephony.Sms.Intents.SMS_RECEIVED_ACTION) { intent ->
        var strMensaje = ""
        val bndSMS: Bundle? = intent?.getExtras()
        val pdus = bndSMS?.get("pdus") as Array<Any>?
        val smms: Array<SmsMessage?> = arrayOfNulls<SmsMessage>(pdus!!.size)
        for (i in smms.indices) {
            smms[i] = SmsMessage.createFromPdu(pdus!![i] as ByteArray)
            strMensaje +="${"Mensaje: " + smms[i]?.getOriginatingAddress()}\n" +
                    "${smms[i]?.getMessageBody().toString()}"
        }
        Log.d("MiBroadcastEnEjecucion", strMensaje)
=======
fun HomeScreen() {
    val context = LocalContext.current
    val sharedPrefs = remember { context.getSharedPreferences("auto_sms_prefs", Context.MODE_PRIVATE) }
    
    var targetNumber by remember { mutableStateOf(sharedPrefs.getString("target_number", "") ?: "") }
    var smsMessage by remember { mutableStateOf(sharedPrefs.getString("sms_message", "Respuesta automática") ?: "") }
    
    val permissions = arrayOf(
        android.Manifest.permission.SEND_SMS,
        android.Manifest.permission.READ_PHONE_STATE,
        android.Manifest.permission.READ_CALL_LOG
    )

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { _ ->
        // Handle results if needed
    }
    
    DisposableEffect(Unit) {
        launcher.launch(permissions)
        onDispose {}
>>>>>>> b3ce70f (Completed)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
<<<<<<< HEAD
            .padding(16.dp)
    ) {
        Text(
            text = "Enviar SMS",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
=======
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextField(
            value = targetNumber,
            onValueChange = { targetNumber = it },
            label = { Text("Número a responder") },
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = smsMessage,
            onValueChange = { smsMessage = it },
            label = { Text("Mensaje de respuesta") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                sharedPrefs.edit().apply {
                    putString("target_number", targetNumber)
                    putString("sms_message", smsMessage)
                    apply()
                }
                Toast.makeText(context, "Configuración guardada", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar Configuración")
        }
    }
}
>>>>>>> b3ce70f (Completed)

        OutlinedTextField(
            value = homeViewModel.phoneNumber,
            onValueChange = { homeViewModel.onPhoneNumberChange(it) },
            label = { Text("Número de teléfono") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = homeViewModel.message,
            onValueChange = { homeViewModel.onMessageChange(it) },
            label = { Text("Mensaje") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { homeViewModel.sendSMS() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Enviar SMS")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MiTelefoniaComposeTheme {
        HomeScreen()
    }
}
