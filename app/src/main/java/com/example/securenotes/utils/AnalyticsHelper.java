package com.example.securenotes.utils;

import android.util.Log;
import java.util.HashMap;

public class AnalyticsHelper {
    private static HashMap<String, Long> timers = new HashMap<>();

    public static void startTimer(String event) {
        timers.put(event, System.currentTimeMillis());
        Log.d("Analytics", "Inicio: " + event);
    }

    public static void endTimer(String event) {
        Long start = timers.get(event);
        if (start != null) {
            long duration = System.currentTimeMillis() - start;
            Log.d("Analytics", "Fin: " + event + " - Duración: " + duration + " ms");
        }
    }

    public static void logEvent(String eventName) {
        Log.d("Analytics", "Evento: " + eventName + " - Timestamp: " + System.currentTimeMillis());
    }
}