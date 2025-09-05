package com.jossecm.jobihat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "hobbies.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_HOBBIES = "hobbies";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOMBRE = "nombre";
    private static final String COLUMN_DIFICULTAD = "dificultad";

    private static final String CREATE_HOBBIES_TABLE =
            "CREATE TABLE " + TABLE_HOBBIES + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_NOMBRE + " TEXT NOT NULL,"
            + COLUMN_DIFICULTAD + " TEXT NOT NULL" + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_HOBBIES_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOBBIES);
        onCreate(db);
    }

    public long insertHobby(String nombre, String dificultad) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, nombre);
        values.put(COLUMN_DIFICULTAD, dificultad);

        long id = db.insert(TABLE_HOBBIES, null, values);
        db.close();
        return id;
    }

    public List<Hobby> getAllHobbies() {
        List<Hobby> hobbiesList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_HOBBIES + " ORDER BY " + COLUMN_NOMBRE;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Hobby hobby = new Hobby();
                hobby.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                hobby.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
                hobby.setDificultad(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFICULTAD)));
                hobbiesList.add(hobby);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return hobbiesList;
    }

    public int updateHobby(int id, String nombre, String dificultad) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, nombre);
        values.put(COLUMN_DIFICULTAD, dificultad);

        int rowsAffected = db.update(TABLE_HOBBIES, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
        return rowsAffected;
    }

    public void deleteHobby(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HOBBIES, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public Hobby getHobby(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HOBBIES,
                new String[]{COLUMN_ID, COLUMN_NOMBRE, COLUMN_DIFICULTAD},
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Hobby hobby = new Hobby();
            hobby.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            hobby.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
            hobby.setDificultad(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFICULTAD)));
            cursor.close();
            db.close();
            return hobby;
        }

        if (cursor != null) cursor.close();
        db.close();
        return null;
    }
}
