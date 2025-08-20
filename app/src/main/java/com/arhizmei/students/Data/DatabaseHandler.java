package com.arhizmei.students.Data;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.arhizmei.students.Model.Student;
import com.arhizmei.students.Utils.Util;

import java.util.ArrayList;
import java.util.List;


public class DatabaseHandler extends SQLiteOpenHelper {

    public DatabaseHandler(Context context) {
        super(context, Util.TABLE_NAME, null, Util.DATA_BASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String CREATE_STUDENTS_TABLE = "CREATE TABLE "
                + Util.TABLE_NAME + " ( "
                + Util.KEY_ID + " INTEGER PRIMARY KEY, "
                + Util.KEY_FACULTY + " TEXT,"
                + Util.KEY_SURNAME + " TEXT,"
                + Util.KEY_NAME + " TEXT,"
                + Util.KEY_AVERAGE_SCORE + " TEXT"
                + ")";
        sqLiteDatabase.execSQL(CREATE_STUDENTS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Util.TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    public void addStudent(Student student) {
        SQLiteDatabase database = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(Util.KEY_FACULTY, student.getName());
        contentValues.put(Util.KEY_SURNAME, student.getSurname());
        contentValues.put(Util.KEY_NAME, student.getName());
        contentValues.put(Util.KEY_AVERAGE_SCORE, student.getAverageScore());

        database.insert(Util.TABLE_NAME, null, contentValues);
        database.close();
    }

    public Student getStudent(int id) {
        SQLiteDatabase database = this.getReadableDatabase();

        @SuppressLint("Recycle") Cursor cursor = database.query(Util.TABLE_NAME, new String[]{Util.KEY_ID, Util.KEY_FACULTY,
                        Util.KEY_SURNAME, Util.KEY_NAME, Util.KEY_AVERAGE_SCORE},
                Util.KEY_ID + "=?", new String[]{String.valueOf(id)},
                null, null,
                null, null);
        cursor.moveToFirst();
        return new Student(Integer.parseInt(cursor.getString(0)), cursor.getString(1),
                cursor.getString(2), cursor.getString(3),cursor.getDouble(4));
    }

    public List<Student> getAllStudents(){
        SQLiteDatabase database = this.getReadableDatabase();

        List<Student> studentsList = new ArrayList<>();

        String selectStudents = "SELECT * FROM " + Util.TABLE_NAME;
        Cursor cursor = database.rawQuery(selectStudents, null);
        if(cursor.moveToFirst()){
            do{
                Student student = new Student();
                student.setId(cursor.getInt(0));

                student.setFaculty(cursor.getString(1));
                student.setSurname(cursor.getString(2));
                student.setName(cursor.getString(3));
                student.setAverageScore(cursor.getDouble(4));

                studentsList.add(student);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return studentsList;
    }
    public int updateStudent(Student student){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();

        contentValues.put(Util.KEY_FACULTY, student.getFaculty());
        contentValues.put(Util.KEY_SURNAME, student.getSurname());
        contentValues.put(Util.KEY_NAME, student.getName());
        contentValues.put(Util.KEY_AVERAGE_SCORE, student.getAverageScore());

        return db.update(Util.TABLE_NAME, contentValues, Util.KEY_ID + "+?",
                new String[]{String.valueOf(student.getId())});
    }
    public void deleteStudent(Student student) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(Util.TABLE_NAME, Util.KEY_ID + " =?",
                new String[]{String.valueOf(student.getId())});

        db.close();
    }

    public int getStudentsCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        String countQuery = "SELECT * FROM " + Util.TABLE_NAME;
        Cursor cursor = db.rawQuery(countQuery, null);

        int count = -1;
        try {
            count = cursor.getCount();
        } finally {
            cursor.close();
        }
        return count;
    }


}

