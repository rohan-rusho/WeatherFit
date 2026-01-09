package com.gallery.photos.vault.album;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTemperature, editTextRainChance;
    private AppCompatButton btnSuggest, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textWeatherFitResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTemperature = findViewById(R.id.editTextTemperature);
        editTextRainChance = findViewById(R.id.editTextRainChance);
        btnSuggest = findViewById(R.id.btnSuggestWeatherFit);
        btnCopy = findViewById(R.id.btnCopyWeatherFit);
        btnShare = findViewById(R.id.btnShareWeatherFit);
        btnReset = findViewById(R.id.btnResetWeatherFit);
        resultCard = findViewById(R.id.resultCardWeatherFit);
        textWeatherFitResult = findViewById(R.id.textWeatherFitResult);

        resultCard.setVisibility(View.VISIBLE);
        textWeatherFitResult.setText("Outfit suggestion will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnSuggest.setOnClickListener(v -> suggestOutfit());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void suggestOutfit() {
        String tempStr = editTextTemperature.getText().toString().trim();
        String rainStr = editTextRainChance.getText().toString().trim();

        if (tempStr.isEmpty() || rainStr.isEmpty()) {
            Toast.makeText(this, "Enter both temperature and rain chance.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            float temp = Float.parseFloat(tempStr);
            float rain = Float.parseFloat(rainStr);

            StringBuilder sb = new StringBuilder("Outfit Suggestion: ");

            if (temp < 8) {
                sb.append("Wear a heavy jacket/coat, scarf, and warm clothes.");
            } else if (temp < 18) {
                sb.append("Light jacket or sweater, long pants.");
            } else if (temp < 25) {
                sb.append("T-shirt or long sleeves, light pants or jeans.");
            } else if (temp <= 30) {
                sb.append("Shorts, T-shirt, sunglasses/sunblock.");
            } else {
                sb.append("Minimal, loose clothing, hat, use sun protection.");
            }

            if (rain >= 50) {
                sb.append(" Bring an umbrella or raincoat.");
            } else if (rain >= 20) {
                sb.append(" Consider a small umbrella if you plan to be outside.");
            }

            resultText = sb.toString();

            textWeatherFitResult.setText(resultText);
            btnCopy.setVisibility(resultText.startsWith("Outfit Suggestion:") ? View.VISIBLE : View.GONE);
            btnShare.setVisibility(resultText.startsWith("Outfit Suggestion:") ? View.VISIBLE : View.GONE);

        } catch (NumberFormatException e) {
            resultText = "Please enter valid numbers.";
            textWeatherFitResult.setText(resultText);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty() || !resultText.startsWith("Outfit Suggestion:")) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("WeatherFit Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty() || !resultText.startsWith("Outfit Suggestion:")) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTemperature.setText("");
        editTextRainChance.setText("");
        resultText = "";
        textWeatherFitResult.setText("Outfit suggestion will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}