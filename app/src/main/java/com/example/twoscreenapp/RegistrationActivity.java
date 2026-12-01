package com.example.twoscreenapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        EditText editFullName = findViewById(R.id.edit_full_name);
        EditText editRegNumber = findViewById(R.id.edit_reg_number);
        Spinner spinnerCourse = findViewById(R.id.spinner_course);
        Button buttonSubmit = findViewById(R.id.button_submit);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.courses, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourse.setAdapter(adapter);

        buttonSubmit.setOnClickListener(v -> {
            String fullName = editFullName.getText().toString().trim();
            String regNumber = editRegNumber.getText().toString().trim();
            String course = spinnerCourse.getSelectedItem().toString();

            if (fullName.isEmpty()) {
                Toast.makeText(this, R.string.error_empty_name, Toast.LENGTH_SHORT).show();
                return;
            }
            if (regNumber.isEmpty()) {
                Toast.makeText(this, R.string.error_empty_reg, Toast.LENGTH_SHORT).show();
                return;
            }
            if (spinnerCourse.getSelectedItemPosition() == 0) {
                Toast.makeText(this, R.string.error_empty_course, Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, DisplayActivity.class);
            intent.putExtra(DisplayActivity.EXTRA_FULL_NAME, fullName);
            intent.putExtra(DisplayActivity.EXTRA_REG_NUMBER, regNumber);
            intent.putExtra(DisplayActivity.EXTRA_COURSE, course);
            startActivity(intent);
        });
    }
}
