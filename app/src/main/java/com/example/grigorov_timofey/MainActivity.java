package com.example.grigorov_timofey;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    private static final String TAG = "Test";

    EditText editName, editGroup, editAge, editGrade;
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: Создание");

        editName = findViewById(R.id.editTextText4);
        editGroup = findViewById(R.id.editTextText3);
        editAge = findViewById(R.id.editTextText2);
        editGrade = findViewById(R.id.editTextText);
        btnStart = findViewById(R.id.button);

        //Программный переход
        btnStart.setOnClickListener(v -> {
            sendData();
        });
    }

    // Декларативный переход
    public void onStartClick(View view) {
        sendData();
    }

    private void sendData() {
        Intent intent = new Intent(MainActivity.this, MainActivity1.class);
        intent.putExtra("name", editName.getText().toString());
        intent.putExtra("group", editGroup.getText().toString());
        intent.putExtra("age", editAge.getText().toString());
        intent.putExtra("grade", editGrade.getText().toString());
        startActivity(intent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Видимость");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: В фокусе");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Пауза");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Скрытие");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Уничтожение");
    }
}