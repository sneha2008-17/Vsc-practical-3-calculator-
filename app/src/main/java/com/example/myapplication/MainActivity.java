package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText input;
    Button zero, one, two, three, four, five, six, seven, eight, nine;
    Button add, sub, mul, div, equal, clear;

    double num1 = 0;
    double num2 = 0;
    double result = 0;
    String operator = "";
    boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Link XML views to Java
        input = findViewById(R.id.input);
        zero = findViewById(R.id.zero);
        one = findViewById(R.id.one);
        two = findViewById(R.id.two);
        three = findViewById(R.id.three);
        four = findViewById(R.id.four);
        five = findViewById(R.id.five);
        six = findViewById(R.id.six);
        seven = findViewById(R.id.seven);
        eight = findViewById(R.id.eight);
        nine = findViewById(R.id.nine);

        add = findViewById(R.id.add);
        sub = findViewById(R.id.sub);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);
        equal = findViewById(R.id.equal);
        clear = findViewById(R.id.clear);

        // Reusable Number Listener
        View.OnClickListener numberListener = v -> {
            if (isNewOp) {
                input.setText("");
                isNewOp = false;
            }
            Button b = (Button) v;
            input.append(b.getText().toString());
        };

        zero.setOnClickListener(numberListener);
        one.setOnClickListener(numberListener);
        two.setOnClickListener(numberListener);
        three.setOnClickListener(numberListener);
        four.setOnClickListener(numberListener);
        five.setOnClickListener(numberListener);
        six.setOnClickListener(numberListener);
        seven.setOnClickListener(numberListener);
        eight.setOnClickListener(numberListener);
        nine.setOnClickListener(numberListener);

        // Operator Listeners
        add.setOnClickListener(v -> setOperator("+"));
        sub.setOnClickListener(v -> setOperator("-"));
        mul.setOnClickListener(v -> setOperator("*"));
        div.setOnClickListener(v -> setOperator("/"));

        // Clear ("ac") Listener
        clear.setOnClickListener(v -> {
            input.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = "";
            isNewOp = true;
        });

        // Equals ("=") Listener
        equal.setOnClickListener(v -> {
            String text = input.getText().toString();
            if (text.isEmpty() || operator.isEmpty()) return;

            num2 = Double.parseDouble(text);

            switch (operator) {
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
                        input.setText("Cannot divide by zero");
                        isNewOp = true;
                        operator = "";
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            input.setText(String.valueOf(result));
            operator = "";
            isNewOp = true;
        });
    }

    private void setOperator(String op) {
        String text = input.getText().toString();
        if (!text.isEmpty()) {
            num1 = Double.parseDouble(text);
            operator = op;
            isNewOp = true;
        }
    }
}
