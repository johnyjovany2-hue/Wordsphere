package com.wordsphere.app;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DictionaryDb extends SQLiteOpenHelper {
    private static final String DB_NAME = "wordsphere.db";
    private static final int DB_VERSION = 1;

    public DictionaryDb(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE words (id INTEGER PRIMARY KEY AUTOINCREMENT, english TEXT NOT NULL, oromo TEXT NOT NULL, meaning TEXT, example TEXT)");
        add(db, "hello", "akkam", "A greeting", "Hello, how are you?");
        add(db, "water", "bishaan", "A clear liquid we drink", "Please give me water.");
        add(db, "book", "kitaaba", "A set of written pages", "I read a book.");
        add(db, "school", "mana barumsaa", "A place for learning", "The school is open.");
        add(db, "student", "barataa", "A person who studies", "The student is learning.");
        add(db, "teacher", "barsiisaa", "A person who teaches", "The teacher explains the lesson.");
        add(db, "friend", "hiriyyaa", "A person you know and like", "My friend is kind.");
        add(db, "house", "mana", "A building people live in", "This is my house.");
        add(db, "food", "nyaata", "Things people eat", "The food is ready.");
        add(db, "love", "jaalala", "A feeling of care and affection", "Love your family.");
        add(db, "sun", "aduu", "The star that gives Earth light", "The sun is bright.");
        add(db, "moon", "ji'a", "The natural satellite of Earth", "The moon is visible.");
        add(db, "family", "maatii", "A group of related people", "My family is important.");
        add(db, "peace", "nagaa", "A state without conflict", "We wish for peace.");
        add(db, "work", "hojii", "An activity or job", "I have work today.");
        add(db, "time", "yeroo", "The measured passing of moments", "What time is it?");
        add(db, "good", "gaarii", "Of a positive or high quality", "This is a good idea.");
        add(db, "day", "guyyaa", "A period of 24 hours", "Have a good day.");
        add(db, "mother", "haadha", "A female parent", "My mother is kind.");
        add(db, "father", "abbaa", "A male parent", "My father is helpful.");
    }

    private void add(SQLiteDatabase db, String en, String om, String meaning, String example) {
        android.content.ContentValues values = new android.content.ContentValues();
        values.put("english", en);
        values.put("oromo", om);
        values.put("meaning", meaning);
        values.put("example", example);
        db.insert("words", null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS words");
        onCreate(db);
    }

    public List<Word> search(String query) {
        List<Word> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String pattern = "%" + query.trim() + "%";
        try (Cursor cursor = db.rawQuery(
                "SELECT english, oromo, meaning, example FROM words WHERE english LIKE ? OR oromo LIKE ? ORDER BY english LIMIT 100",
                new String[]{pattern, pattern})) {
            while (cursor.moveToNext()) {
                result.add(new Word(cursor.getString(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3)));
            }
        }
        return result;
    }

    public List<Word> allWords() {
        return search("");
    }
}
