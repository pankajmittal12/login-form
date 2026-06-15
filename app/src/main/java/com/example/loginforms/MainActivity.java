package com.example.loginforms;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    protected Button button;

    protected EditText editText, editText2;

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

        editText = findViewById(R.id.emailEditText);

        editText2 = findViewById(R.id.passwordEditText);

        button = findViewById(R.id.loginButton);

        button.setOnClickListener(v -> {
            new DataHolder(editText.getText().toString(), editText2.getText().toString());

            Toast.makeText(this, "submit successfully!", Toast.LENGTH_LONG).show();

            Intent intent = new Intent(MainActivity.this, ListRecycler.class);

            startActivity(intent);
        });
    }
}