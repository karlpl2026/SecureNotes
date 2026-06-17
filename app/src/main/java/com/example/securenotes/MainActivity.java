package com.example.securenotes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.securenotes.utils.AnalyticsHelper;
import com.example.securenotes.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity {
    private NoteViewModel viewModel;
    private TextView tvLastNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AnalyticsHelper.startTimer("MainActivity_onCreate");
        viewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        tvLastNote = findViewById(R.id.tvLastNote);
        Button btnNewNote = findViewById(R.id.btnNewNote);
        Button btnViewPerformance = findViewById(R.id.btnViewPerformance);

        btnNewNote.setContentDescription("Crear una nueva nota");
        btnViewPerformance.setContentDescription("Ver métricas de rendimiento");

        viewModel.getCurrentNote().observe(this, note -> {
            if (note != null) {
                tvLastNote.setText("Última nota: " + note.getTitle());
            } else {
                tvLastNote.setText("No hay notas guardadas");
            }
        });

        btnNewNote.setOnClickListener(v -> {
            AnalyticsHelper.logEvent("click_nueva_nota");
            startActivity(new Intent(MainActivity.this, NoteActivity.class));
        });

        btnViewPerformance.setOnClickListener(v -> {
            AnalyticsHelper.logEvent("click_ver_rendimiento");
            mostrarRendimiento();
        });

        AnalyticsHelper.endTimer("MainActivity_onCreate");
    }

    private void mostrarRendimiento() {
        android.util.Log.d("Performance", "Memoria libre: " + Runtime.getRuntime().freeMemory());
        android.util.Log.d("Performance", "Memoria total: " + Runtime.getRuntime().totalMemory());
    }
}