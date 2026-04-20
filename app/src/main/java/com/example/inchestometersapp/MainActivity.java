package com.example.inchestometersapp;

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

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    // Class variables:

    private EditText mInchesEditText;
    private Button mCalculateButton;
    private TextView mMetersTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        findViews();
        setupButtomClickListener();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void findViews() {
        mInchesEditText = findViewById(R.id.edit_text_inches);
        mCalculateButton = findViewById(R.id.button_calculate);
        mMetersTextView = findViewById(R.id.text_view_result);
    }

    private void setupButtomClickListener() {
        mCalculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double metersResult = 0;
                String inchesText = mInchesEditText.getText().toString();
                if (inchesText.isEmpty()) {
                    // Toast.makeText method is implemented for showing a message
                    // if the user did not enter any value:
                    Toast.makeText(MainActivity.this,
                            "Please enter inches",
                            Toast.LENGTH_SHORT).show();
                } else {
                    metersResult = calculateHeight(inchesText);
                }

                displayResult(metersResult);

            }
        });
    }

    private double calculateHeight(String inchesText) {
        int inches = Integer.parseInt(inchesText);
        double meters = inches * 0.0254;
        return meters;
    }

    private void displayResult(double heightInMeters) {
        // We will use format to 2 decimals:
        DecimalFormat mydecimalFormat = new DecimalFormat("0.00");
        String result = mydecimalFormat.format(heightInMeters);
        mMetersTextView.setText(result);
    }


}