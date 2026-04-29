package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class LostFoundDbHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "lost_found.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_ITEMS = "items";
    private static final String COL_ID = "_id";
    private static final String COL_TYPE = "type";
    private static final String COL_TITLE = "title";
    private static final String COL_CATEGORY = "category";
    private static final String COL_DESCRIPTION = "description";
    private static final String COL_LOCATION = "location";
    private static final String COL_CONTACT = "contact";
    private static final String COL_IMAGE_URI = "image_uri";
    private static final String COL_CREATED_AT = "created_at";

    public LostFoundDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_ITEMS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TYPE + " TEXT NOT NULL, "
                + COL_TITLE + " TEXT NOT NULL, "
                + COL_CATEGORY + " TEXT NOT NULL, "
                + COL_DESCRIPTION + " TEXT NOT NULL, "
                + COL_LOCATION + " TEXT NOT NULL, "
                + COL_CONTACT + " TEXT NOT NULL, "
                + COL_IMAGE_URI + " TEXT NOT NULL, "
                + COL_CREATED_AT + " INTEGER NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEMS);
        onCreate(db);
    }

    public long insertItem(String type, String title, String category, String description,
                           String location, String contact, String imageUri) {
        ContentValues values = new ContentValues();
        values.put(COL_TYPE, type);
        values.put(COL_TITLE, title);
        values.put(COL_CATEGORY, category);
        values.put(COL_DESCRIPTION, description);
        values.put(COL_LOCATION, location);
        values.put(COL_CONTACT, contact);
        values.put(COL_IMAGE_URI, imageUri);
        values.put(COL_CREATED_AT, System.currentTimeMillis());
        return getWritableDatabase().insert(TABLE_ITEMS, null, values);
    }

    public List<LostFoundItem> getItems(String categoryFilter) {
        List<LostFoundItem> items = new ArrayList<>();
        String selection = null;
        String[] selectionArgs = null;
        if (categoryFilter != null && !"All".equals(categoryFilter)) {
            selection = COL_CATEGORY + " = ?";
            selectionArgs = new String[]{categoryFilter};
        }

        try (Cursor cursor = getReadableDatabase().query(
                TABLE_ITEMS,
                null,
                selection,
                selectionArgs,
                null,
                null,
                COL_CREATED_AT + " DESC")) {
            while (cursor.moveToNext()) {
                items.add(new LostFoundItem(
                        cursor.getLong(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_LOCATION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CONTACT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_URI)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(COL_CREATED_AT))));
            }
        }
        return items;
    }

    public void deleteItem(long id) {
        getWritableDatabase().delete(TABLE_ITEMS, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }
}
