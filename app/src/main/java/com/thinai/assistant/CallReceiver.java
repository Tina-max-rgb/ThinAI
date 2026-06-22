package com.thinai.assistant;
import android.content.*; import android.telephony.*; import androidx.core.app.NotificationCompat;
public class CallReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){if(TelephonyManager.ACTION_PHONE_STATE_CHANGED.equals(i.getAction())&&TelephonyManager.EXTRA_STATE_RINGING.equals(i.getStringExtra(TelephonyManager.EXTRA_STATE))){
  NotificationManager n=c.getSystemService(NotificationManager.class);String id="calls"; n.createNotificationChannel(new NotificationChannel(id,"Appels ThinAi",NotificationManager.IMPORTANCE_HIGH));
  n.notify(7,new NotificationCompat.Builder(c,id).setSmallIcon(android.R.drawable.sym_action_call).setContentTitle("ThinAi : appel entrant").setContentText("Un appel est en cours de réception.").build());
 }}
}