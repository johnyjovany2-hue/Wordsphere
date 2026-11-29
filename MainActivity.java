package com.wordsphere.app;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private DictionaryDb database;
    private EditText searchInput;
    private LinearLayout resultsContainer;
    private TextToSpeech textToSpeech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        database = new DictionaryDb(this);
        searchInput = findViewById(R.id.searchInput);
        resultsContainer = findViewById(R.id.resultsContainer);
        Button searchButton = findViewById(R.id.searchButton);
        Button allButton = findViewById(R.id.allButton);

        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) textToSpeech.setLanguage(Locale.ENGLISH);
        });

        searchButton.setOnClickListener(v -> showWords(database.search(searchInput.getText().toString())));
        allButton.setOnClickListener(v -> showWords(database.allWords()));
        showWords(database.allWords());
    }

    private void showWords(List<Word> words) {
        resultsContainer.removeAllViews();
        if (words.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("No matching words found. Try another spelling.");
            empty.setPadding(12, 20, 12, 20);
            resultsContainer.addView(empty);
            return;
        }

        for (Word word : words) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(20, 16, 20, 16);
            card.setBackgroundResource(R.drawable.word_card_bg);

            TextView pair = new TextView(this);
            pair.setText(word.english + "  —  " + word.oromo);
            pair.setTextSize(19);
            pair.setTextColor(getColor(R.color.green_dark));
            pair.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView meaning = new TextView(this);
            meaning.setText("Meaning: " + word.meaning + "\nExample: " + word.example);
            meaning.setTextSize(15);
            meaning.setPadding(0, 8, 0, 8);

            Button speak = new Button(this);
            speak.setText("Pronounce English");
            speak.setOnClickListener(v -> {
                if (textToSpeech != null) textToSpeech.speak(word.english,
                        TextToSpeech.QUEUE_FLUSH, null, "wordsphere_word");
            });

            card.addView(pair);
            card.addView(meaning);
            card.addView(speak);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(0, 0, 0, 14);
            resultsContainer.addView(card, params);
        }
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        if (database != null) database.close();
        super.onDestroy();
    }
}
