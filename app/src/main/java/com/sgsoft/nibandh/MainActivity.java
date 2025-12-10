package com.sgsoft.nibandh;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTasksCompleted, editTextHours;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textProdRateResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTasksCompleted = findViewById(R.id.editTextTasksCompleted);
        editTextHours = findViewById(R.id.editTextHours);
        btnCalc = findViewById(R.id.btnCalculateProdRate);
        btnCopy = findViewById(R.id.btnCopyProdRate);
        btnShare = findViewById(R.id.btnShareProdRate);
        btnReset = findViewById(R.id.btnResetProdRate);
        resultCard = findViewById(R.id.resultCardProdRate);
        textProdRateResult = findViewById(R.id.textProdRateResult);

        resultCard.setVisibility(View.VISIBLE);
        textProdRateResult.setText("Tasks per hour will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateProdRate();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateProdRate() {
        String tasksStr = editTextTasksCompleted.getText().toString().trim();
        String hoursStr = editTextHours.getText().toString().trim();

        if (tasksStr.isEmpty() || hoursStr.isEmpty()) {
            Toast.makeText(this, "Enter tasks completed and hours.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double tasks = Double.parseDouble(tasksStr);
            double hours = Double.parseDouble(hoursStr);

            if (tasks < 0 || hours <= 0) {
                Toast.makeText(this, "Tasks must be non-negative, hours positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double tasksPerHour = tasks / hours;
            resultText = "Tasks per hour: " + format.format(tasksPerHour);
            textProdRateResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("ProdRate Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTasksCompleted.setText("");
        editTextHours.setText("");
        resultText = "";
        textProdRateResult.setText("Tasks per hour will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}