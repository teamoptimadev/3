package com.example.a3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {
    EditText editPrincipal, editRate, editTime;
    Button btnCalculate;
    TextView textResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editPrincipal = findViewById(R.id.editPrincipal);
        editRate = findViewById(R.id.editRate);
        editTime = findViewById(R.id.editTime);
        btnCalculate = findViewById(R.id.btnCalculate);
        textResult = findViewById(R.id.textResult);
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateInterest();
            }
        });
    }
    private void calculateInterest() {
        try {
            double p = Double.parseDouble(editPrincipal.getText().toString());
            double r = Double.parseDouble(editRate.getText().toString());
            double t = Double.parseDouble(editTime.getText().toString());
            double si = (p * r * t) / 100;
            double total = p + si;
            textResult.setText("Simple Interest: ₹" + si + "\nTotal Amount: ₹" + total);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid inputs", Toast.LENGTH_SHORT).show();
        }
    }
}