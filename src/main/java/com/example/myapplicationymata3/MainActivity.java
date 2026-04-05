package com.example.myapplicationymata3;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTextNote;
    Button buttonAdd;
    ListView listViewNotes;

    ArrayList<String> notesList;
    ArrayAdapter<String> adapter;

    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNote = findViewById(R.id.editTextNote);
        buttonAdd = findViewById(R.id.buttonAdd);
        listViewNotes = findViewById(R.id.listViewNotes);

        notesList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                notesList
        );

        listViewNotes.setAdapter(adapter);

        // ➕ ADD / UPDATE NOTE
        buttonAdd.setOnClickListener(v -> {
            String note = editTextNote.getText().toString().trim();

            if (!note.isEmpty()) {

                if (selectedIndex == -1) {
                    // Add new note
                    notesList.add(note);
                } else {
                    // Update existing note
                    notesList.set(selectedIndex, note);
                    selectedIndex = -1;
                    buttonAdd.setText("Add Note");
                }

                adapter.notifyDataSetChanged();
                editTextNote.setText("");

            } else {
                Toast.makeText(this, "Enter a note", Toast.LENGTH_SHORT).show();
            }
        });

        // ✏️ CLICK = EDIT
        listViewNotes.setOnItemClickListener((parent, view, position, id) -> {
            editTextNote.setText(notesList.get(position));
            selectedIndex = position;
            buttonAdd.setText("Update Note");
        });

        // 🗑️ LONG CLICK = DELETE
        listViewNotes.setOnItemLongClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Note")
                    .setMessage("Are you sure you want to delete this note?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        notesList.remove(position);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Note deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();

            return true;
        });
    }
}