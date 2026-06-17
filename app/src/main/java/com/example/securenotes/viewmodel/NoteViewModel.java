package com.example.securenotes.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.securenotes.data.NoteRepository;
import com.example.securenotes.model.Note;

public class NoteViewModel extends AndroidViewModel {
    private NoteRepository repository;
    private MutableLiveData<Note> currentNote = new MutableLiveData<>();

    public NoteViewModel(Application app) {
        super(app);
        repository = new NoteRepository(app.getApplicationContext());
        loadNote();
    }

    public LiveData<Note> getCurrentNote() { return currentNote; }

    public void loadNote() {
        Note note = repository.getNote();
        currentNote.setValue(note);
    }

    public void saveNote(String title, String content) {
        Note note = new Note(title, content, System.currentTimeMillis());
        repository.saveNote(note);
        currentNote.setValue(note);
    }
}