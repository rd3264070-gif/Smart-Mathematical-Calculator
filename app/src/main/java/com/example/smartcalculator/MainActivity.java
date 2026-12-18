package com.example.smartcalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

public class MainActivity extends Activity {
    static {
        System.loadLibrary("calculator");
    }

    private native double calculateNative(double a, double b, int operation);

    private EditText firstInput, secondInput;
    private TextView resultView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 36, 28, 24);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.rgb(239, 247, 250));

        TextView title = new TextView(this);
        title.setText("WELCOME TO\nSMART MATHEMATICAL CALCULATOR");
        title.setTextColor(Color.rgb(0, 90, 110));
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        title.setPadding(8, 20, 8, 28);
        title.setTypeface(null, 1);
        root.addView(title, matchWrap());

        TextView subtitle = new TextView(this);
        subtitle.setText("Enter two numbers to perform calculations");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle, matchWrap());

        firstInput = makeInput("Enter first number");
        secondInput = makeInput("Enter second number");
        root.addView(firstInput, matchWrap());
        root.addView(secondInput, matchWrap());

        addOperationButton(root, "Addition  (+)", 0);
        addOperationButton(root, "Subtraction  (-)", 1);
        addOperationButton(root, "Multiplication  (×)", 2);
        addOperationButton(root, "Division  (÷)", 3);

        resultView = new TextView(this);
        resultView.setText("Result will appear here");
        resultView.setTextColor(Color.rgb(0, 70, 90));
        resultView.setTextSize(20);
        resultView.setGravity(Gravity.CENTER);
        resultView.setPadding(8, 28, 8, 8);
        root.addView(resultView, matchWrap());

        setContentView(root);
    }

    private EditText makeInput(String hint) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextSize(18);
        input.setSingleLine(true);
        input.setInputType(8194); // numberDecimal | numberSigned
        input.setPadding(18, 10, 18, 10);
        return input;
    }

    private void addOperationButton(LinearLayout root, String label, int operation) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextSize(16);
        button.setAllCaps(false);
        root.addView(button, matchWrap());
        button.setOnClickListener(v -> calculate(operation));
    }

    private void calculate(int operation) {
        String aText = firstInput.getText().toString().trim();
        String bText = secondInput.getText().toString().trim();

        if (aText.isEmpty() || bText.isEmpty()) {
            resultView.setText("Please enter both numbers.");
            return;
        }

        try {
            double a = Double.parseDouble(aText);
            double b = Double.parseDouble(bText);

            if (operation == 3 && b == 0) {
                resultView.setText("Cannot divide by zero.");
                return;
            }

            double answer = calculateNative(a, b, operation);
            String[] names = {"Addition", "Subtraction", "Multiplication", "Division"};
            resultView.setText(String.format(Locale.getDefault(),
                    "%s result: %.2f", names[operation], answer));
        } catch (NumberFormatException ex) {
            resultView.setText("Please enter valid numbers.");
        }
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
    }
}
