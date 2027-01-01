package com.example.courseslistapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Programming and Software Development", "14 Lessons", R.drawable.marah1));
        courses.add(new Course("Databases", "12 Lessons", R.drawable.marah2));
        courses.add(new Course("Networks and Cybersecurity", "15 Lessons", R.drawable.marah3));
        courses.add(new Course("Software Engineering", "10 Lessons", R.drawable.marah4));
        courses.add(new Course("Artificial Intelligence", "16 Lessons", R.drawable.marah5));
        courses.add(new Course("Theory of Computation", "11 Lessons", R.drawable.marah6));
        courses.add(new Course("Entrepreneurship and Freelancing", "8 Lessons", R.drawable.marah7));
        courses.add(new Course("Business and Accounting", "13 Lessons", R.drawable.marah8));

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new CourseAdapter(courses));
        recyclerView.setHasFixedSize(true);
    }
}