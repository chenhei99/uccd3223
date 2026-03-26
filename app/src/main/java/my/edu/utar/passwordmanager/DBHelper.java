package my.edu.utar.passwordmanager;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "PasswordDB", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE passwords (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "site TEXT," +
                "username TEXT," +
                "password TEXT," +
                "pin TEXT," +
                "question TEXT," +
                "answer TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS passwords");
        onCreate(db);
    }

    public long insert(String site, String username, String password,
                       String pin, String question, String answer) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("site", site);
        cv.put("username", username);
        cv.put("password", password);
        cv.put("pin", pin);
        cv.put("question", question);
        cv.put("answer", answer);

        return db.insert("passwords", null, cv);
    }

    public void update(String id, String site, String username, String password,
                       String pin, String question, String answer) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("site", site);
        cv.put("username", username);
        cv.put("password", password);
        cv.put("pin", pin);
        cv.put("question", question);
        cv.put("answer", answer);

        db.update("passwords", cv, "id=?", new String[]{id});
    }

    public void delete(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("passwords", "id=?", new String[]{id});
    }

    public Cursor getAll() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM passwords", null);
    }
}