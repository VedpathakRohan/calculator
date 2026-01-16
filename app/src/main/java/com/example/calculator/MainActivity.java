package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // TextView & EditText
        TextView ans = findViewById(R.id.ans);
        EditText firstValue = findViewById(R.id.firstValue);
        EditText secValue = findViewById(R.id.secValue);

        // Buttons
        Button addBtn = findViewById(R.id.addBtn);
        Button subBtn = findViewById(R.id.subBtn);
        Button mulBtn = findViewById(R.id.mulBtn);
        Button divBtn = findViewById(R.id.divBtn);

        // ADD
        addBtn.setOnClickListener(v -> calculate(ans, firstValue, secValue, "+"));

        // SUB
        subBtn.setOnClickListener(v -> calculate(ans, firstValue, secValue, "-"));

        // MUL
        mulBtn.setOnClickListener(v -> calculate(ans, firstValue, secValue, "*"));

        // DIV
        divBtn.setOnClickListener(v -> calculate(ans, firstValue, secValue, "/"));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calculate(TextView ans, EditText firstValue, EditText secValue, String op) {
        String v1 = firstValue.getText().toString();
        String v2 = secValue.getText().toString();

        if (v1.isEmpty() || v2.isEmpty()) {
            Toast.makeText(this, "Enter Value", Toast.LENGTH_SHORT).show();
            ans.setText("Result: ");
            return;
        }

        int num1 = Integer.parseInt(v1);
        int num2 = Integer.parseInt(v2);
        int result = 0;

        switch (op) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
                break;
        }

        ans.setText("Result: " + result);
    }
}
