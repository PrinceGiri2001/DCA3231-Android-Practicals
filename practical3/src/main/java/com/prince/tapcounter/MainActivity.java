package com.prince.tapcounter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int tapCount = 0;
    private TextView countText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        countText = findViewById(R.id.tvCount);
        Button tapButton = findViewById(R.id.btnTap);
        Button resetButton = findViewById(R.id.btnReset);

        tapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tapCount++;
                updateCount();
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tapCount = 0;
                updateCount();
            }
        });
    }

    private void updateCount() {
        countText.setText("Tap count: " + tapCount);
    }
}
