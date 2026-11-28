package com.example.helloandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView welcomeText, nameText;
    Button changeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        welcomeText = findViewById(R.id.welcomeText);
        nameText = findViewById(R.id.nameText);
        changeButton = findViewById(R.id.changeButton);

        changeButton.setOnClickListener(v -> {
            welcomeText.setText("Welcome!");
            nameText.setText("You successfully interacted with the app!");
            changeButton.setText("Clicked!");
        });
    }
}
