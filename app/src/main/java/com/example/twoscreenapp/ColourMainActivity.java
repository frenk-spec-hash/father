package com.example.twoscreenapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ColourMainActivity extends AppCompatActivity {

    private TextView textColourResult;

    private final ActivityResultLauncher<Intent> colourPickerLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            String colourName = result.getData()
                                    .getStringExtra(ColorActivity.EXTRA_COLOUR_NAME);
                            int colourValue = result.getData()
                                    .getIntExtra(ColorActivity.EXTRA_COLOUR_VALUE, Color.GRAY);
                            textColourResult.setText(colourName);
                            textColourResult.setBackgroundColor(colourValue);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_colour);

        textColourResult = findViewById(R.id.text_colour_result);
        Button buttonChooseColour = findViewById(R.id.button_choose_colour);

        buttonChooseColour.setOnClickListener(v ->
                colourPickerLauncher.launch(new Intent(this, ColorActivity.class)));
    }
}
