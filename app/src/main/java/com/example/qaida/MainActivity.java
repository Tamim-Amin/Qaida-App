package com.example.qaida;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView; // <-- This line is important!
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button button1, button2;

    TextView textClickHerePrayerTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);

        textClickHerePrayerTime = findViewById(R.id.textClickHerePrayerTime);

        button1.setOnClickListener(view -> {
            Intent myIntent = new Intent(MainActivity.this, Okkhor_poricito.class);
            startActivity(myIntent);
            Toast.makeText(view.getContext(), "অক্ষর পরিচিতি ...", Toast.LENGTH_SHORT).show();
        });

        button2.setOnClickListener(view -> {
            Intent myIntent = new Intent(MainActivity.this, Makraj.class);
            startActivity(myIntent);
            Toast.makeText(view.getContext(), "মাখরাজ পরিচিতি ...", Toast.LENGTH_SHORT).show();
        });

        TextView textClickHere = findViewById(R.id.textClickHere);
        textClickHere.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Login.class);
            startActivity(intent);
            Toast.makeText(MainActivity.this, "লগইন পেইজে যাচ্ছেন...", Toast.LENGTH_SHORT).show();
        });

        textClickHerePrayerTime.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FireBasData.class);
            startActivity(intent);
            Toast.makeText(MainActivity.this, "নামাজ এর সময়সূচি...", Toast.LENGTH_SHORT).show();
        });





    }
}
