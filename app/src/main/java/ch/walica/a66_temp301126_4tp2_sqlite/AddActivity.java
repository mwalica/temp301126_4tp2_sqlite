package ch.walica.a66_temp301126_4tp2_sqlite;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ch.walica.a66_temp301126_4tp2_sqlite.model.Note;

public class AddActivity extends AppCompatActivity {

    private EditText etContent;
    private Button btnAdd;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etContent = findViewById(R.id.etContent);
        btnAdd = findViewById(R.id.btnAdd);

        databaseHelper = new DatabaseHelper(AddActivity.this);

        btnAdd.setOnClickListener(view -> {
            String content = etContent.getText().toString().trim();
            if(!content.isEmpty()) {
                databaseHelper.addNote(new Note(content));
                etContent.getText().clear();
            } else {
                Toast.makeText(this, "Prosze wpisac treść notatki", Toast.LENGTH_SHORT).show();
            }
        });
    }
}