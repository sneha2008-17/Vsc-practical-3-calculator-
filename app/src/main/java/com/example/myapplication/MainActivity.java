package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Class-level variables so all listeners can access them
    double num1 = 0;
    double num2 = 0;
    String operator = "";
    boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText input = findViewById(R.id.input);

        // 1. Define numberListener BEFORE attaching it
        View.OnClickListener numberListener = v -> {
            if (isNewOp) {
                input.setText("");
                isNewOp = false;
            }
            Button b = (Button) v;
            input.append(b.getText().toString());
        };

        int[] numberIds = {R.id.zero, R.id.one, R.id.two, R.id.three, R.id.four,
                R.id.five, R.id.six, R.id.seven, R.id.eight, R.id.nine};
        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberListener);
        }

        // 2. Define AND attach operatorListener
        View.OnClickListener operatorListener = v -> {
            String currentText = input.getText().toString();
            if (!currentText.isEmpty()) {
                num1 = Double.parseDouble(currentText);
                Button b = (Button) v;
                operator = b.getText().toString();
                isNewOp = true;
            }
        };

        int[] operatorIds = {R.id.add, R.id.sub, R.id.mul, R.id.div};
        for (int id : operatorIds) {
            findViewById(id).setOnClickListener(operatorListener);
        }

        // 3. Equals button (=)
        findViewById(R.id.equal).setOnClickListener(v -> {
            String currentText = input.getText().toString();
            if (!currentText.isEmpty() && !operator.isEmpty()) {
                num2 = Double.parseDouble(currentText);
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/":
                        if (num2 == 0) {
                            input.setText("Error");
                            isNewOp = true;
                            return;
                        }
                        result = num1 / num2;
                        break;
                }

                if (result == (long) result) {
                    input.setText(String.valueOf((long) result));
                } else {
                    input.setText(String.valueOf(result));
                }
                operator = "";
                isNewOp = true;
            }
        });

        // 4. Clear button (C)
        findViewById(R.id.clear).setOnClickListener(v -> {
            input.setText("");
            num1 = 0;
            num2 = 0;
            operator = "";
            isNewOp = true;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
