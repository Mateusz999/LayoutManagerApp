package com.example.layoutmanagerapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityFrame extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frame); // musi pasować do nazwy pliku XML
    }
}
