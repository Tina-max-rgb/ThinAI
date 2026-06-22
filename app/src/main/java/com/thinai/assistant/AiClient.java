package com.thinai.assistant;
import android.content.*; import java.net.*; import java.io.*;
public class AiClient {
 public static String reply(Context c,String from,String message) throws Exception {
  String endpoint=c.getSharedPreferences("thinai",0).getString("url","");
  if(endpoint.isEmpty()) return "Bonjour, ThinAi a bien reçu votre message. Je vous répondrai dès que possible.";
  HttpURLConnection h=(HttpURLConnection)new URL(endpoint).openConnection();h.setRequestMethod("POST");h.setDoOutput(true);h.setRequestProperty("Content-Type","application/json");
  String body="{\"assistant\":\"ThinAi\",\"from\":\""+from.replace(""","")+"\",\"message\":\""+message.replace(""","")+"\"}";
  h.getOutputStream().write(body.getBytes()); BufferedReader r=new BufferedReader(new InputStreamReader(h.getInputStream()));
  return r.readLine(); // backend attendu: texte brut
 }
}