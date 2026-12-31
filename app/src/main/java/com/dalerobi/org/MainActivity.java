package com.dalerobi.org;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View primaryButton = findViewById(R.id.primaryButton);
        primaryButton.setOnClickListener(view ->
            Toast.makeText(this, "It works!", Toast.LENGTH_SHORT).show());
    }
}
