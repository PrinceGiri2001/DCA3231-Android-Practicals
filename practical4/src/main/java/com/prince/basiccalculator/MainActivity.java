package com.prince.basiccalculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    private EditText firstInput, secondInput;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        firstInput = findViewById(R.id.etFirst);
        secondInput = findViewById(R.id.etSecond);
        resultText = findViewById(R.id.tvResult);

        setOperation(R.id.btnAdd, "+");
        setOperation(R.id.btnSubtract, "-");
        setOperation(R.id.btnMultiply, "*");
        setOperation(R.id.btnDivide, "/");
    }

    private void setOperation(int buttonId, String operation) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                calculate(operation);
            }
        });
    }

    private void calculate(String operation) {
        String first = firstInput.getText().toString().trim();
        String second = secondInput.getText().toString().trim();
        if (first.isEmpty()) {
            firstInput.setError("Enter the first number");
            return;
        }
        if (second.isEmpty()) {
            secondInput.setError("Enter the second number");
            return;
        }
        try {
            double a = Double.parseDouble(first);
            double b = Double.parseDouble(second);
            double answer;
            switch (operation) {
                case "+": answer = a + b; break;
                case "-": answer = a - b; break;
                case "*": answer = a * b; break;
                case "/":
                    if (b == 0) {
                        resultText.setText("Cannot divide by zero.");
                        return;
                    }
                    answer = a / b;
                    break;
                default: return;
            }
            resultText.setText("Result: " + answer);
        } catch (NumberFormatException e) {
            resultText.setText("Please enter valid numbers.");
        }
    }
}
