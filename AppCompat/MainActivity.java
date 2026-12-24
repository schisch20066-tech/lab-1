package com.example.myhelper;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText nameInput;
    private TextView resultText;
    private Button greetButton;
    private Button clearButton;
    private int clicks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        resultText = findViewById(R.id.resultText);
        greetButton = findViewById(R.id.greetButton);
        clearButton = findViewById(R.id.clearButton);

        if (savedInstanceState != null) {
            clicks = savedInstanceState.getInt("clicks", 0);
        }

        greetButton.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                String date = new SimpleDateFormat("d MMMM yyyy", new Locale("ru"))
                        .format(new Date());
                Toast.makeText(MainActivity.this,
                        date + "\nНажатий: " + clicks, Toast.LENGTH_LONG).show();
                return true;
            }
        });

        greetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clicks++;
                String name = nameInput.getText()
                        .toString()
                        .trim();

                if (name.isEmpty()) {
                    Toast.makeText(
                            MainActivity.this,
                            "Введите имя",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                String greeting = "Привет, " + name
                        + "! Рад видеть тебя в приложении.";

                resultText.setText(greeting);
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                nameInput.setText("");
                resultText.setText("");
                nameInput.requestFocus();
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("clicks", clicks);
        super.onSaveInstanceState(outState);
    }
}
