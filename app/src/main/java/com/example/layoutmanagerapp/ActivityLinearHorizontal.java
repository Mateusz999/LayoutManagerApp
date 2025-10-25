package com.example.layoutmanagerapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ActivityLinearHorizontal extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linear_horizontal); // musi pasować do nazwy pliku XML
    }
}
