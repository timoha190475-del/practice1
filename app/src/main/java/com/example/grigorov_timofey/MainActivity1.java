package com.example.grigorov_timofey;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity1 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main1);

        TextView resultText = findViewById(R.id.textViewResult);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("name");
            String group = extras.getString("group");
            String age = extras.getString("age");
            String grade = extras.getString("grade");

            String info = "ФИО: " + name + "\n" + "Группа: " + group + "\n" +  "Возраст: " + age + "\n" + "Оценка: " + grade;
            resultText.setText(info);
        }
    }
}