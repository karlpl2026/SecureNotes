package com.example.securenotes;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.lifecycle.ViewModelProvider;
import com.example.securenotes.utils.AnalyticsHelper;
import com.example.securenotes.utils.BiometricHelper;
import com.example.securenotes.viewmodel.NoteViewModel;

public class NoteActivity extends AppCompatActivity {
    private NoteViewModel viewModel;
    private EditText etTitle, etContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);

        AnalyticsHelper.startTimer("NoteActivity_onCreate");
        viewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        Button btnSave = findViewById(R.id.btnSave);

        viewModel.getCurrentNote().observe(this, note -> {
            if (note != null) {
                etTitle.setText(note.getTitle());
                etContent.setText(note.getContent());
            }
        });

        btnSave.setOnClickListener(v -> {
            BiometricHelper.authenticate(this, new BiometricPrompt.AuthenticationCallback() {
                @Override
                public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                    super.onAuthenticationSucceeded(result);
                    String title = etTitle.getText().toString();
                    String content = etContent.getText().toString();
                    viewModel.saveNote(title, content);
                    AnalyticsHelper.logEvent("nota_guardada_con_biometria");
                    Toast.makeText(NoteActivity.this, "Nota guardada", Toast.LENGTH_SHORT).show();
                    finish();
                }

                @Override
                public void onAuthenticationFailed() {
                    super.onAuthenticationFailed();
                    Toast.makeText(NoteActivity.this, "Autenticación fallida", Toast.LENGTH_SHORT).show();
                    AnalyticsHelper.logEvent("fallo_biometria");
                }

                @Override
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    super.onAuthenticationError(errorCode, errString);
                    Toast.makeText(NoteActivity.this, "Error: " + errString, Toast.LENGTH_SHORT).show();
                    AnalyticsHelper.logEvent("error_biometria_" + errorCode);
                }
            });
        });

        AnalyticsHelper.endTimer("NoteActivity_onCreate");
    }
}