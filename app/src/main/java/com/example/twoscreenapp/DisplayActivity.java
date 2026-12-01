package com.example.twoscreenapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {

    public static final String EXTRA_FULL_NAME = "extra_full_name";
    public static final String EXTRA_REG_NUMBER = "extra_reg_number";
    public static final String EXTRA_COURSE = "extra_course";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        TextView textDetails = findViewById(R.id.text_student_details);

        String fullName = getIntent().getStringExtra(EXTRA_FULL_NAME);
        String regNumber = getIntent().getStringExtra(EXTRA_REG_NUMBER);
        String course = getIntent().getStringExtra(EXTRA_COURSE);

        String details = "Full Name: " + fullName + "\n\n"
                + "Registration Number: " + regNumber + "\n\n"
                + "Course: " + course;
        textDetails.setText(details);
    }
}
