package com.example.s72388_soalan2;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "Rotate Detection";
    private int counter = 0;

    private TextView tvCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvCounter = findViewById(R.id.tvCounter);

        if (savedInstanceState != null) {
        // rotate je akan tambah 1
            counter = savedInstanceState.getInt("COUNTER_VAL") + 1;
        } else {
        // buka mula2 0
            counter = 0;
        }

        tvCounter.setText(String.valueOf(counter));
        Log.d(TAG, "onCreate()"); // Lifecycle logging
    }


    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("COUNTER_VAL", counter);
        Log.d(TAG, "onSaveInstanceState()");
    }

    // Lifecycle Logging
    @Override protected void onStart() { super.onStart(); Log.d(TAG, "onStart()"); }
    @Override protected void onResume() { super.onResume(); Log.d(TAG, "onResume()"); }
    @Override protected void onPause() { super.onPause(); Log.d(TAG, "onPause()"); }
    @Override protected void onStop() { super.onStop(); Log.d(TAG, "onStop()"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy()"); }
}