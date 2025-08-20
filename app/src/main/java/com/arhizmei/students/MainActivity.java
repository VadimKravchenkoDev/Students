package com.arhizmei.students;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.arhizmei.students.Data.DatabaseHandler;
import com.arhizmei.students.Model.Student;

import java.util.List;

public class MainActivity extends AppCompatActivity {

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
        DatabaseHandler databaseHandler = new DatabaseHandler(this);
        Log.d("student", String.valueOf(databaseHandler.getStudentsCount()));

        databaseHandler.addStudent(new Student(1,"Oxford", "Dubod", "Vasil",4.5));
        databaseHandler.addStudent(new Student(2,"Oxford", "Turov", "Vados",3.5));
        databaseHandler.addStudent(new Student(3,"Oxford", "Durov", "Gados",4.7));


        List<Student> studentList = databaseHandler.getAllStudents();

        for (Student student: studentList){
            Log.d("student", "ID " + student.getId() + " name " + student.getName() +
                    ", surname" + student.getSurname());
        }
    }
}