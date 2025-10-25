package com.example.layoutmanagerapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityGrid extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid); // musi pasować do nazwy pliku XML
    }
}
