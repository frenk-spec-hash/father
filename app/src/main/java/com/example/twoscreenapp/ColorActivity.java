package com.example.twoscreenapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ColorActivity extends AppCompatActivity {

    public static final String EXTRA_COLOUR_NAME = "extra_colour_name";
    public static final String EXTRA_COLOUR_VALUE = "extra_colour_value";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color_picker);

        Button buttonRed = findViewById(R.id.button_red);
        Button buttonGreen = findViewById(R.id.button_green);
        Button buttonBlue = findViewById(R.id.button_blue);

        buttonRed.setOnClickListener(v -> returnColour("Red", Color.RED));
        buttonGreen.setOnClickListener(v -> returnColour("Green", Color.GREEN));
        buttonBlue.setOnClickListener(v -> returnColour("Blue", Color.BLUE));
    }

    private void returnColour(String name, int value) {
        Intent result = new Intent();
        result.putExtra(EXTRA_COLOUR_NAME, name);
        result.putExtra(EXTRA_COLOUR_VALUE, value);
        setResult(RESULT_OK, result);
        finish();
    }
}
