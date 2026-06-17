package com.example.securenotes.utils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import java.util.concurrent.Executor;

public class BiometricHelper {
    public static void authenticate(AppCompatActivity activity, BiometricPrompt.AuthenticationCallback callback) {
        Executor executor = activity.getMainExecutor();
        BiometricPrompt biometricPrompt = new BiometricPrompt(activity, executor, callback);
        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Autenticación requerida")
                .setSubtitle("Usa tu huella o reconocimiento facial")
                .setNegativeButtonText("Cancelar")
                .build();
        biometricPrompt.authenticate(promptInfo);
    }
}