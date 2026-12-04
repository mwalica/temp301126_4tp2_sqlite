package ch.walica.a66_temp301126_4tp2_sqlite;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import ch.walica.a66_temp301126_4tp2_sqlite.model.Note;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;
    private TextView tvMsg;

    private List<Note> notes = new ArrayList<>();
    private DatabaseHelper databaseHelper;
    private NoteAdapter noteAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);
        tvMsg = findViewById(R.id.tvMsg);

        databaseHelper = new DatabaseHelper(MainActivity.this);

        storeNotesInList();

        noteAdapter = new NoteAdapter(notes, (position, view) -> {
            if(view.getId() == R.id.ivDelete) {
                databaseHelper.deleteNote(notes.get(position).getId());
                notes.remove(position);
                noteAdapter.notifyItemRemoved(position);
                noteAdapter.notifyItemRangeChanged(position, notes.size());
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
        recyclerView.setAdapter(noteAdapter);


        fabAdd.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            startActivity(intent);
        });
    }


    private void storeNotesInList() {
        Cursor cursor= databaseHelper.getAllNotes();
        if(cursor.getCount() == 0) {
            tvMsg.setVisibility(VISIBLE);
        } else {
            tvMsg.setVisibility(GONE);
            while(cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String content = cursor.getString(1);
                long dateCreate = cursor.getLong(2);
                notes.add(new Note(id, content, dateCreate));
            }
            Log.d("my_log", "storeNotesInList: " + notes.size());
        }
    }
}