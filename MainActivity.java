package com.example.lab3qn3;
// package com.example.yourapp;   <-- keep YOUR original package line here

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etAddress, etOther;
    RadioGroup rgGender;
    CheckBox cbReading, cbMusic, cbSports, cbTravel;
    Spinner spCountry;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etOther = findViewById(R.id.etOther);
        rgGender = findViewById(R.id.rgGender);
        cbReading = findViewById(R.id.cbReading);
        cbMusic = findViewById(R.id.cbMusic);
        cbSports = findViewById(R.id.cbSports);
        cbTravel = findViewById(R.id.cbTravel);
        spCountry = findViewById(R.id.spCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        String[] countries = {"Nepal", "India", "China", "USA", "UK", "Australia", "Japan"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, countries);
        spCountry.setAdapter(adapter);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String address = etAddress.getText().toString().trim();
                String other = etOther.getText().toString().trim();
                String country = spCountry.getSelectedItem().toString();

                String gender = "Not selected";
                int selectedId = rgGender.getCheckedRadioButtonId();
                if (selectedId != -1) {
                    RadioButton rb = findViewById(selectedId);
                    gender = rb.getText().toString();
                }

                StringBuilder hobbies = new StringBuilder();
                if (cbReading.isChecked()) hobbies.append("Reading, ");
                if (cbMusic.isChecked()) hobbies.append("Music, ");
                if (cbSports.isChecked()) hobbies.append("Sports, ");
                if (cbTravel.isChecked()) hobbies.append("Travelling, ");
                String hobbyText = hobbies.length() > 0
                        ? hobbies.substring(0, hobbies.length() - 2)
                        : "None";

                String info = "Name: " + name + "\n"
                        + "Address: " + address + "\n"
                        + "Gender: " + gender + "\n"
                        + "Hobbies: " + hobbyText + "\n"
                        + "Country: " + country + "\n"
                        + "Other Info: " + other;

                Toast.makeText(MainActivity.this, info, Toast.LENGTH_LONG).show();
                tvResult.setText(info);
            }
        });
    }
}