package com.securefiles.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class BootReceiver extends BroadcastReceiver {
    
    private static final String TAG = "BootReceiver";
    
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            Log.d(TAG, "Device booted, starting service");
            
            Intent serviceIntent = new Intent(context, BackgroundService.class);
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                context.startForegroundService(serviceIntent);
            } else {
                context.startService(serviceIntent);
            }
            
            // إعادة تشغيل التطبيق
            Intent launcherIntent = context.getPackageManager()
                .getLaunchIntentForPackage(context.getPackageName());
            if (launcherIntent != null) {
                context.startActivity(launcherIntent);
            }
        }
    }
              }
