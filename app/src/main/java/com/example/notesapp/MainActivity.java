package com.example.notesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editNote;
    Button btnAddNote;
    ListView listViewNotes;

    ArrayList<String> notesList;
    NotesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNote = findViewById(R.id.editNote);
        btnAddNote = findViewById(R.id.btnAddNote);
        listViewNotes = findViewById(R.id.listViewNotes);

        notesList = new ArrayList<>();
        adapter = new NotesAdapter();
        listViewNotes.setAdapter(adapter);

        btnAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String noteText = editNote.getText().toString().trim();
                if (!noteText.isEmpty()) {
                    notesList.add(noteText);
                    adapter.notifyDataSetChanged();
                    editNote.setText("");
                } else {
                    Toast.makeText(MainActivity.this, "Please enter a note", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    class NotesAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return notesList.size();
        }

        @Override
        public Object getItem(int position) {
            return notesList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(final int position, View convertView, android.view.ViewGroup parent) {
            View view = getLayoutInflater().inflate(R.layout.note_item, null);

            TextView tvNote = view.findViewById(R.id.tvNote);
            ImageView btnDelete = view.findViewById(R.id.btnDelete);

            tvNote.setText(notesList.get(position));

            btnDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    notesList.remove(position);
                    notifyDataSetChanged();
                }
            });

            return view;
        }
    }
}
