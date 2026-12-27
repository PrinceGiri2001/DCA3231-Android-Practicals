package com.prince.bmicalculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {
    private EditText weightInput, heightInput;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        weightInput = findViewById(R.id.etWeight);
        heightInput = findViewById(R.id.etHeight);
        resultText = findViewById(R.id.tvResult);
        Button calculateButton = findViewById(R.id.btnCalculate);
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) { calculateBmi(); }
        });
    }

    private void calculateBmi() {
        String weightText = weightInput.getText().toString().trim();
        String heightText = heightInput.getText().toString().trim();
        if (weightText.isEmpty()) {
            weightInput.setError("Enter weight in kilograms");
            return;
        }
        if (heightText.isEmpty()) {
            heightInput.setError("Enter height in metres");
            return;
        }
        try {
            double weight = Double.parseDouble(weightText);
            double height = Double.parseDouble(heightText);
            if (weight <= 0 || height <= 0) {
                resultText.setText("Weight and height must be greater than zero.");
                return;
            }
            double bmi = weight / (height * height);
            String category;
            if (bmi < 18.5) category = "Underweight";
            else if (bmi < 25.0) category = "Normal weight";
            else if (bmi < 30.0) category = "Overweight";
            else category = "Obese";
            resultText.setText(String.format(Locale.getDefault(),
                    "Your BMI: %.2f\nCategory: %s", bmi, category));
        } catch (NumberFormatException e) {
            resultText.setText("Please enter valid numeric values.");
        }
    }
}
