package com.hamadamsp.simplecalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private double operand1 = 0;
    private double operand2 = 0;
    private char operator = ' ';
    private boolean operatorPressed = false;
    private boolean decimalPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        // Initialize all buttons
        int[] buttonIds = {
                R.id.btnC, R.id.btnBackspace, R.id.btnDivide, R.id.btnMultiply,
                R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnSubtract,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btnAdd,
                R.id.btn1, R.id.btn2, R.id.btn3, R.id.btnEqual,
                R.id.btn0, R.id.btnDecimal
        };

        String[] buttonLabels = {
                "C", "⌫", "÷", "×",
                "7", "8", "9", "-",
                "4", "5", "6", "+",
                "1", "2", "3", "=",
                "0", "."
        };

        for (int i = 0; i < buttonIds.length; i++) {
            final int index = i;
            Button button = findViewById(buttonIds[i]);
            button.setOnClickListener(v -> onButtonClick(buttonLabels[index]));
        }
    }

    private void onButtonClick(String label) {
        switch (label) {
            case "C":
                clearDisplay();
                break;
            case "⌫":
                backspace();
                break;
            case "÷":
                setOperator('/');
                break;
            case "×":
                setOperator('*');
                break;
            case "-":
                setOperator('-');
                break;
            case "+":
                setOperator('+');
                break;
            case "=":
                calculateResult();
                break;
            case ".":
                addDecimal();
                break;
            default:
                appendNumber(label.charAt(0));
                break;
        }
    }

    private void clearDisplay() {
        tvDisplay.setText("0");
        operand1 = 0;
        operand2 = 0;
        operator = ' ';
        operatorPressed = false;
        decimalPressed = false;
    }

    private void backspace() {
        String text = tvDisplay.getText().toString();
        if (text.length() > 1) {
            text = text.substring(0, text.length() - 1);
            tvDisplay.setText(text);
        } else {
            tvDisplay.setText("0");
        }
    }

    private void appendNumber(char digit) {
        String current = tvDisplay.getText().toString();
        // If display shows "Error", reset to 0
        if (current.startsWith("Error")) {
            tvDisplay.setText("0");
            current = "0";
        }
        if (current.equals("0") && !operatorPressed) {
            tvDisplay.setText(String.valueOf(digit));
        } else if (operatorPressed && !decimalPressed) {
            // After operator, start new number
            tvDisplay.setText(String.valueOf(digit));
            operatorPressed = false;
        } else {
            // Allow typing digits after decimal point
            tvDisplay.append(String.valueOf(digit));
        }
    }

    private void addDecimal() {
        if (!decimalPressed) {
            if (tvDisplay.getText().toString().contains(".")) {
                // Already has decimal, just append
                tvDisplay.append(".");
            } else {
                tvDisplay.append(".");
            }
            decimalPressed = true;
        }
    }

    private void setOperator(char op) {
        String current = tvDisplay.getText().toString();
        // If display shows "Error", reset to 0
        if (current.startsWith("Error")) {
            current = "0";
        }
        operand1 = Double.parseDouble(current);
        operator = op;
        operatorPressed = true;
        decimalPressed = false;
    }

    private void calculateResult() {
        String current = tvDisplay.getText().toString();
        // If display shows "Error", reset to 0
        if (current.startsWith("Error")) {
            current = "0";
        }
        operand2 = Double.parseDouble(current);

        double result;
        String errorMessage = null;

        switch (operator) {
            case '+':
                result = operand1 + operand2;
                break;
            case '-':
                result = operand1 - operand2;
                break;
            case '*':
                result = operand1 * operand2;
                break;
            case '/':
                if (operand2 == 0) {
                    errorMessage = "Error: Division by zero";
                    tvDisplay.setText(errorMessage);
                    return;
                }
                result = operand1 / operand2;
                break;
            default:
                tvDisplay.setText("Error");
                return;
        }

        if (errorMessage == null) {
            // Format result - remove trailing zeros
            tvDisplay.setText(formatResult(result));
        }

        operatorPressed = true;
        decimalPressed = false;
    }

    private String formatResult(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.format("%.0f", value);
        }
        return String.valueOf(value);
    }
}