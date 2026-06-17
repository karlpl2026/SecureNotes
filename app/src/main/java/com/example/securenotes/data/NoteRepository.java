package com.example.securenotes.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.securenotes.model.Note;
import javax.crypto.SecretKey;

public class NoteRepository {
    private SharedPreferences prefs;
    private SecretKey secretKey;

    public NoteRepository(Context context) {
        prefs = context.getSharedPreferences("secure_notes", Context.MODE_PRIVATE);
        try {
            secretKey = EncryptionHelper.generateKey();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveNote(Note note) {
        try {
            String encryptedTitle = EncryptionHelper.encrypt(note.getTitle(), secretKey);
            String encryptedContent = EncryptionHelper.encrypt(note.getContent(), secretKey);
            prefs.edit()
                    .putString("title", encryptedTitle)
                    .putString("content", encryptedContent)
                    .putLong("timestamp", note.getTimestamp())
                    .apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Note getNote() {
        try {
            String encryptedTitle = prefs.getString("title", null);
            String encryptedContent = prefs.getString("content", null);
            long timestamp = prefs.getLong("timestamp", 0);
            if (encryptedTitle != null && encryptedContent != null) {
                String title = EncryptionHelper.decrypt(encryptedTitle, secretKey);
                String content = EncryptionHelper.decrypt(encryptedContent, secretKey);
                return new Note(title, content, timestamp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}