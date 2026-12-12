package com.prayerlock.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;

public class PrayerAlarmReceiver extends BroadcastReceiver {

    public static MediaPlayer mediaPlayer;

    @Override
    public void onReceive(Context context, Intent intent) {
        SharedPreferences prefs = context.getSharedPreferences("PrayerPrefs", Context.MODE_PRIVATE);
        int durationMinutes = prefs.getInt("lock_duration", 15);

        // 1. تفعيل مؤقت القفل تلقائياً
        long endTime = System.currentTimeMillis() + (durationMinutes * 60 * 1000L);
        prefs.edit().putLong("lock_end_time", endTime).apply();

        // 2. تشغيل ملف صوت الأذان الخاص بك (athan.mp3)
        try {
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            mediaPlayer = MediaPlayer.create(context, R.raw.athan);
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 3. فتح شاشة التطبيق والمصحف فوراً
        Intent lockIntent = new Intent(context, MainActivity.class);
        lockIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        context.startActivity(lockIntent);
    }
}
