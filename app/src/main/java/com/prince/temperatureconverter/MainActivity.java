package com.prince.temperatureconverter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Locale;

public class MainActivity extends Activity {
    private EditText fahrenheitInput;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fahrenheitInput = findViewById(R.id.etFahrenheit);
        Button convertButton = findViewById(R.id.btnConvert);
        resultText = findViewById(R.id.tvResult);

        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                convertTemperature();
            }
        });
    }

    private void convertTemperature() {
        String input = fahrenheitInput.getText().toString().trim();

        if (input.isEmpty()) {
            fahrenheitInput.setError("Enter a Fahrenheit temperature");
            resultText.setText("Please enter a value.");
            return;
        }

        try {
            double fahrenheit = Double.parseDouble(input);
            double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;
            resultText.setText(String.format(Locale.getDefault(),
                    "%.2f °F = %.2f °C", fahrenheit, celsius));
        } catch (NumberFormatException exception) {
            fahrenheitInput.setError("Enter a valid number");
            resultText.setText("Invalid input.");
        }
    }
}
