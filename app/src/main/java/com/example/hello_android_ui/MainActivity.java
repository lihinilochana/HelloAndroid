package com.example.hello_android_ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set Toolbar as AppBar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Button Toast
        Button btnClickMe = findViewById(R.id.btnClickMe);
        btnClickMe.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Button Clicked!", Toast.LENGTH_SHORT).show()
        );
    }
}
