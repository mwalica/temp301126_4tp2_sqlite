package ch.walica.a66_temp301126_4tp2_sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import ch.walica.a66_temp301126_4tp2_sqlite.model.Note;

public class DatabaseHelper extends SQLiteOpenHelper {

    private Context context;

    public DatabaseHelper(Context context) {
        super(context, "notes_db", null, 1);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE IF NOT EXISTS notes(id INTEGER PRIMARY KEY AUTOINCREMENT, content TEXT, create_date INTEGER)";
        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        String query = "DROP TABLE IF EXISTS notes";
        db.execSQL(query);
        this.onCreate(db);
    }

    public void addNote(Note note) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("content", note.getContent());
        cv.put("create_date", note.getCreateDate());

        long result = db.insert("notes", null, cv);
        if(result == -1) {
            Toast.makeText(context, "Błąd przy dodawaniu danych", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Notatka została dodana", Toast.LENGTH_SHORT).show();
        }
    }

    public Cursor getAllNotes() {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM notes";
        Cursor cursor = null;
        if(db != null) {
            cursor = db.rawQuery(sql, null);
        }
        return cursor;
    }

    public void deleteNote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("notes", "id=?", new String[]{String.valueOf(id)});
        if(result == -1) {
            Toast.makeText(context, "Błąd podczas usuwania notatki", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Notatka została usunieta", Toast.LENGTH_SHORT).show();
        }
    }


    public Cursor getNoteById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        String sql = "SELECT * FROM notes WHERE id = ?";
        Cursor cursor = null;
        if(db != null) {
            cursor = db.rawQuery(sql, new String[]{String.valueOf(id)});
        }

        return cursor;
    }

    public void editNote(Note note) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("content", note.getContent());
        int result = db.update("notes", cv, "id=?", new String[]{String.valueOf(note.getId())});
        if(result == -1) {
            Toast.makeText(context, "Błąd podczas edycji notatki", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Notatka została zmieniona", Toast.LENGTH_SHORT).show();
        }
    }
}
