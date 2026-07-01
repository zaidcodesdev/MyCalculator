package com.example.mycalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    EditText etFirstValue, etSecondValue;
    TextView tvAnswer;
    MaterialButton btAdd, btSubstraction, btMultiplication, btDivision;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etFirstValue = findViewById(R.id.etFirstValue);
        etSecondValue = findViewById(R.id.etSecondValue);
        tvAnswer = findViewById(R.id.tvAnswer);

        btAdd = findViewById(R.id.btAdd);
        btSubstraction = findViewById(R.id.btSubstraction);
        btMultiplication = findViewById(R.id.btMultiplication);
        btDivision = findViewById(R.id.btDivision);

        btAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a = Integer.parseInt(etFirstValue.getText().toString());
                int b = Integer.parseInt(etSecondValue.getText().toString());
                tvAnswer.setText("Answer = " + (a + b));
            }
        });

        btSubstraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a = Integer.parseInt(etFirstValue.getText().toString());
                int b = Integer.parseInt(etSecondValue.getText().toString());
                tvAnswer.setText("Answer = " + (a - b));
            }
        });

        btMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a = Integer.parseInt(etFirstValue.getText().toString());
                int b = Integer.parseInt(etSecondValue.getText().toString());
                tvAnswer.setText("Answer = " + (a * b));
            }
        });

        btDivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a = Integer.parseInt(etFirstValue.getText().toString());
                int b = Integer.parseInt(etSecondValue.getText().toString());
                tvAnswer.setText("Answer = " + (a / b));
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                new OnApplyWindowInsetsListener() {
                    @Override
                    public WindowInsetsCompat onApplyWindowInsets(
                            View v,
                            WindowInsetsCompat insets
                    ) {
                        Insets systemBars = insets.getInsets(
                                WindowInsetsCompat.Type.systemBars()
                        );
                        v.setPadding(
                                systemBars.left,
                                systemBars.top,
                                systemBars.right,
                                systemBars.bottom
                        );
                        return insets;
                    }
                }
        );
    }
}
