package com.surpriseegg.surprisetoy;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputText;
    private AppCompatButton btnCrazycAse, btnCopyCrazyCase, btnShareCrazyCase, btnResetCrazyCase;
    private CardView resultCardCrazyCase;
    private TextView textCrazyCaseResult;
    private String crazyCaseResultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputText = findViewById(R.id.inputText);
        btnCrazycAse = findViewById(R.id.btnCrazycAse);
        btnCopyCrazyCase = findViewById(R.id.btnCopyCrazyCase);
        btnShareCrazyCase = findViewById(R.id.btnShareCrazyCase);
        btnResetCrazyCase = findViewById(R.id.btnResetCrazyCase);
        resultCardCrazyCase = findViewById(R.id.resultCardCrazyCase);
        textCrazyCaseResult = findViewById(R.id.textCrazyCaseResult);

        btnCrazycAse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                randomizeCase();
            }
        });

        btnCopyCrazyCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyCrazyCaseResult();
            }
        });

        btnShareCrazyCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareCrazyCaseResult();
            }
        });

        btnResetCrazyCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });

        btnCopyCrazyCase.setVisibility(View.GONE);
        btnShareCrazyCase.setVisibility(View.GONE);
        resultCardCrazyCase.setVisibility(View.GONE);
    }

    private void randomizeCase() {
        String text = inputText.getText().toString();
        if (TextUtils.isEmpty(text)) {
            crazyCaseResultText = "Please enter some text!";
            textCrazyCaseResult.setText(crazyCaseResultText);
            resultCardCrazyCase.setVisibility(View.VISIBLE);
            btnCopyCrazyCase.setVisibility(View.GONE);
            btnShareCrazyCase.setVisibility(View.GONE);
            return;
        }
        crazyCaseResultText = memeRandomize(text);
        textCrazyCaseResult.setText(crazyCaseResultText);
        resultCardCrazyCase.setVisibility(View.VISIBLE);
        btnCopyCrazyCase.setVisibility(View.VISIBLE);
        btnShareCrazyCase.setVisibility(View.VISIBLE);
    }

    private String memeRandomize(String text) {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                if (rand.nextBoolean()) {
                    sb.append(Character.toUpperCase(c));
                } else {
                    sb.append(Character.toLowerCase(c));
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private void copyCrazyCaseResult() {
        if (!TextUtils.isEmpty(crazyCaseResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("CrazyCase Result", crazyCaseResultText);
            clipboard.setPrimaryClip(clip);
            showToast("Text copied to clipboard");
        }
    }

    private void shareCrazyCaseResult() {
        if (!TextUtils.isEmpty(crazyCaseResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, crazyCaseResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Meme Text"));
        }
    }

    private void resetAll() {
        inputText.setText("");
        resultCardCrazyCase.setVisibility(View.GONE);
        btnCopyCrazyCase.setVisibility(View.GONE);
        btnShareCrazyCase.setVisibility(View.GONE);
        crazyCaseResultText = "";
    }

    private void showToast(String msg) {
        android.widget.Toast.makeText(this, msg, android.widget.Toast.LENGTH_SHORT).show();
    }
}