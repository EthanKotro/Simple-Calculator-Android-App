package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void HandleAddition(View V){
        EditText FirstNo = findViewById(R.id.editTextNumber);
        EditText SecondNo = findViewById(R.id.editTextNumber2);
        String first_num = FirstNo.getText().toString();
        String second_num = SecondNo.getText().toString();

        int sum = Integer.parseInt(first_num) + Integer.parseInt(second_num);
//        Log.i(String.valueOf(sum));
        TextView result = findViewById(R.id.Result);

        result.setText(String.valueOf(sum));
    }
    
    public void HandleSubtraction(View v) {
        EditText FirstNo = findViewById(R.id.editTextNumber);
        EditText SecondNo = findViewById(R.id.editTextNumber2);

        String first_num = FirstNo.getText().toString();
        String second_num = SecondNo.getText().toString();

        if (!first_num.isEmpty() && !second_num.isEmpty()) {
            int num1 = Integer.parseInt(first_num);
            int num2 = Integer.parseInt(second_num);

            int diff = num1 - num2;

            TextView result = findViewById(R.id.Result);
            result.setText(String.valueOf(diff));
        } else {
            TextView result = findViewById(R.id.Result);
            result.setText("Enter numbers");
        }
    }

}
