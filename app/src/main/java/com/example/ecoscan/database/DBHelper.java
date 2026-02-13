package com.example.ecoscan.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ecoscan.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_SAMPAH = "sampah";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_KATEGORI = "kategori";
    public static final String COLUMN_BERAT = "berat";
    public static final String COLUMN_JENIS = "jenis";
    public static final String COLUMN_TANGGAL = "tanggal";
    public static final String COLUMN_IMAGE_PATH = "image_path";

    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_SAMPAH + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_KATEGORI + " TEXT, " +
                    COLUMN_BERAT + " REAL, " +
                    COLUMN_JENIS + " TEXT, " +
                    COLUMN_TANGGAL + " TEXT, " +
                    COLUMN_IMAGE_PATH + " TEXT" +
                    ");";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SAMPAH);
        onCreate(db);
    }

    public long addSampah(SampahModel sampah) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_KATEGORI, sampah.getKategori());
        values.put(COLUMN_BERAT, sampah.getBerat());
        values.put(COLUMN_JENIS, sampah.getJenis());
        values.put(COLUMN_TANGGAL, sampah.getTanggal());
        values.put(COLUMN_IMAGE_PATH, sampah.getImagePath());

        long id = db.insert(TABLE_SAMPAH, null, values);
        db.close();
        return id;
    }

    public List<SampahModel> getAllSampah() {
        List<SampahModel> sampahList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.query(TABLE_SAMPAH, null, null, null, null, null, COLUMN_ID + " DESC");
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int idIndex = cursor.getColumnIndex(COLUMN_ID);
                    int katIndex = cursor.getColumnIndex(COLUMN_KATEGORI);
                    int beratIndex = cursor.getColumnIndex(COLUMN_BERAT);
                    int jenisIndex = cursor.getColumnIndex(COLUMN_JENIS);
                    int tglIndex = cursor.getColumnIndex(COLUMN_TANGGAL);
                    int imgIndex = cursor.getColumnIndex(COLUMN_IMAGE_PATH);

                    SampahModel sampah = new SampahModel(
                            idIndex != -1 ? cursor.getInt(idIndex) : 0,
                            katIndex != -1 ? cursor.getString(katIndex) : "",
                            beratIndex != -1 ? cursor.getDouble(beratIndex) : 0.0,
                            jenisIndex != -1 ? cursor.getString(jenisIndex) : "",
                            tglIndex != -1 ? cursor.getString(tglIndex) : "",
                            imgIndex != -1 ? cursor.getString(imgIndex) : ""
                    );
                    sampahList.add(sampah);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }
        return sampahList;
    }
}