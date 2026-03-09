package com.example.calculathor;

import static java.lang.Double.parseDouble;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText input1;
    private EditText input2;
    private TextView answerOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        input1 = findViewById(R.id.firstInput);
        input2 = findViewById(R.id.secondInput);
        answerOutput = findViewById(R.id.answerField);
        }

        public void plus(View view){
            //The values of the inputs are transformed into doubles here for calculations. Used the same way for all calculations.
            double number1 = parseDouble(String.valueOf(input1.getText()));
            double number2 = parseDouble(String.valueOf(input2.getText()));

            //The answer must be parsed into a string so it can be outputted
            String answer = String.valueOf(number1 + number2);
            answerOutput.setText(answer);
        }
        public void minus(View view){
            double number1 = parseDouble(String.valueOf(input1.getText()));
            double number2 = parseDouble(String.valueOf(input2.getText()));

            String answer = String.valueOf(number1 - number2);
            answerOutput.setText(answer);
        }

        public void multiply(View view){
            double number1 = parseDouble(String.valueOf(input1.getText()));
            double number2 = parseDouble(String.valueOf(input2.getText()));

            String answer = String.valueOf(number1 * number2);
            answerOutput.setText(answer);
        }

        public void divide(View view){
            double number1 = parseDouble(String.valueOf(input1.getText()));
            double number2 = parseDouble(String.valueOf(input2.getText()));

            if(number2 == 0.0){ // In case the user tries to divide by 0
                answerOutput.setText(String.valueOf("Cannot divide by zero."));
            }
            else {
                String answer = String.valueOf(number1 / number2);
                answerOutput.setText(answer);
            }
        }

}