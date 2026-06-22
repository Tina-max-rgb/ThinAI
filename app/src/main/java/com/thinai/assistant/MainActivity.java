package com.thinai.assistant;
import android.Manifest; import android.app.*; import android.os.*; import android.content.pm.PackageManager; import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.VERTICAL);l.setPadding(40,40,40,40);
  TextView t=new TextView(this);t.setText("ThinAi\nAssistant personnel");t.setTextSize(26); l.addView(t);
  EditText url=new EditText(this);url.setHint("URL du backend IA");l.addView(url);
  Switch enabled=new Switch(this);enabled.setText("Réponses automatiques");l.addView(enabled);
  Button save=new Button(this);save.setText("Enregistrer");l.addView(save);setContentView(l);
  var p=getSharedPreferences("thinai",0);url.setText(p.getString("url",""));
  save.setOnClickListener(v->p.edit().putString("url",url.getText().toString()).putBoolean("enabled",enabled.isChecked()).apply());
  if(Build.VERSION.SDK_INT>=33) requestPermissions(new String[]{Manifest.permission.RECEIVE_SMS,Manifest.permission.SEND_SMS,Manifest.permission.READ_PHONE_STATE,Manifest.permission.POST_NOTIFICATIONS},1);
 }
}