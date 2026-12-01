package com.example.twoscreenapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class IntentsActivity extends AppCompatActivity {

    private static final String FIXED_EMAIL = "info@example.com";

    private EditText editInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intents);

        editInput = findViewById(R.id.edit_intent_input);

        findViewById(R.id.button_open_website).setOnClickListener(v -> openWebsite());
        findViewById(R.id.button_dial).setOnClickListener(v -> dialNumber());
        findViewById(R.id.button_share).setOnClickListener(v -> shareText());
        findViewById(R.id.button_email).setOnClickListener(v -> sendEmail());
    }

    private String getInputOrWarn() {
        String input = editInput.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_input, Toast.LENGTH_SHORT).show();
            return null;
        }
        return input;
    }

    private void openWebsite() {
        String input = getInputOrWarn();
        if (input == null) return;

        Uri uri = Uri.parse(input);
        if (uri.getScheme() == null) {
            uri = Uri.parse("https://" + input);
        }
        startActivity(new Intent(Intent.ACTION_VIEW, uri));
    }

    private void dialNumber() {
        String input = getInputOrWarn();
        if (input == null) return;

        startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + input)));
    }

    private void shareText() {
        String input = getInputOrWarn();
        if (input == null) return;

        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.setType("text/plain");
        sendIntent.putExtra(Intent.EXTRA_TEXT, input);
        startActivity(Intent.createChooser(sendIntent, null));
    }

    private void sendEmail() {
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:" + FIXED_EMAIL));
        String input = editInput.getText().toString().trim();
        if (!input.isEmpty()) {
            emailIntent.putExtra(Intent.EXTRA_TEXT, input);
        }
        startActivity(Intent.createChooser(emailIntent, null));
    }
}
