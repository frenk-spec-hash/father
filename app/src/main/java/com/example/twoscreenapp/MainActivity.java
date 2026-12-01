package com.example.twoscreenapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.button_go_to_second).setOnClickListener(v ->
                startActivity(new Intent(this, SecondActivity.class)));

        findViewById(R.id.button_open_task_2).setOnClickListener(v ->
                startActivity(new Intent(this, RegistrationActivity.class)));

        findViewById(R.id.button_open_task_3).setOnClickListener(v ->
                startActivity(new Intent(this, ColourMainActivity.class)));

        findViewById(R.id.button_open_task_4).setOnClickListener(v ->
                startActivity(new Intent(this, IntentsActivity.class)));
    }
}
