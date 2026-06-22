package com.thinai.assistant;
import android.content.*; import android.telephony.*; import android.os.*;
public class SmsReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){ if(!c.getSharedPreferences("thinai",0).getBoolean("enabled",false))return;
  PendingResult pr=goAsync(); new Thread(()->{try{for(SmsMessage m:Telephony.Sms.Intents.getMessagesFromIntent(i)){
   String answer=AiClient.reply(c,m.getOriginatingAddress(),m.getMessageBody());
   SmsManager.getDefault().sendTextMessage(m.getOriginatingAddress(),null,answer,null,null);
  }}catch(Exception e){}finally{pr.finish();}}).start();
 }
}