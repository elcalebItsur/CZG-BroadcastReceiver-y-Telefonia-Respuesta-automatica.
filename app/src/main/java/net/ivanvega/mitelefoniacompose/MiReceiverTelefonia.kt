package net.ivanvega.mitelefoniacompose

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import android.telephony.SmsMessage
import android.util.Log
import android.widget.Toast


class MiReceiverTelefonia: BroadcastReceiver()
{


    override fun onReceive(context: Context?, intent: Intent?) {
        val action: String? = intent?.action
        
        if (action == android.telephony.TelephonyManager.ACTION_PHONE_STATE_CHANGED) {
            val state = intent.getStringExtra(android.telephony.TelephonyManager.EXTRA_STATE)
            if (state == android.telephony.TelephonyManager.EXTRA_STATE_RINGING) {
                val incomingNumber = intent.getStringExtra(android.telephony.TelephonyManager.EXTRA_INCOMING_NUMBER)
                
                if (context != null && incomingNumber != null) {
                    val sharedPrefs = context.getSharedPreferences("auto_sms_prefs", Context.MODE_PRIVATE)
                    val targetNumber = sharedPrefs.getString("target_number", "")
                    val message = sharedPrefs.getString("sms_message", "Respuesta automática")
                    
                    if (incomingNumber == targetNumber) {
                        try {
                            val smsManager = android.telephony.SmsManager.getDefault()
                            smsManager.sendTextMessage(targetNumber, null, message, null, null)
                            Log.d("MiReceiverTelefonia", "SMS enviado a $targetNumber")
                        } catch (e: Exception) {
                            Log.e("MiReceiverTelefonia", "Error enviando SMS: ${e.message}")
                        }
                    }
                }
            }
        }

        if (action == android.provider.Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            // ... (keep existing SMS logic if needed, but the focus is on phone state)
            val bndSMS: Bundle? = intent.extras
            val pdus = bndSMS?.get("pdus") as Array<Any>?
            pdus?.let {
                var strMensaje = ""
                for (i in it.indices) {
                    val sms = android.telephony.SmsMessage.createFromPdu(it[i] as ByteArray)
                    strMensaje += "Mensaje: ${sms.originatingAddress}\n${sms.messageBody}"
                }
                Log.d("MiBroadcast", strMensaje)
            }
        }
    }
}