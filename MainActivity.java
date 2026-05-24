package com.example.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
{
    private EditText inputText;
    private TextView sentenceTextView,timerTextView,resultTextView;
    private String sentence;
    private int wordsTyped,errorCount;
    private long startTime,endTime;
    private final int WORDS_PER_MINUTE=60;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inputText=findViewById(R.id.inputText);
        sentenceTextView=findViewById(R.id.sentenceTextView);
        timerTextView=findViewById(R.id.timerTextView);
        resultTextView=findViewById(R.id.resultTextView);
        sentence="Studying is the main source of knowledge. Books are indeed never failing friends of man. For a mature mind, reading is the greatest source of pleasure and solace to distressed minds.";
        sentenceTextView.setText(sentence);
        inputText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                wordsTyped=charSequence.toString().trim().split("\\s+").length;
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                wordsTyped=charSequence.toString().trim().split("\\s+").length;
                errorCount=0;
                highlightIncorrect(charSequence.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) { }
        });
    }
    public void startTypingTest(View view)
    {
        inputText.getText().clear();
        resultTextView.setText("");
        errorCount=0;
        new CountDownTimer(60000,1000)
        {
            public void onTick(long millisUntilFinished)
            {
                timerTextView.setText("Time:"+millisUntilFinished/1000+"s");
            }
            public void onFinish()
            {
                calculateResults();
            }
        }.start();
        sentenceTextView.setText(sentence);
        startTime=System.currentTimeMillis();
    }
    private void highlightIncorrect(String userInput)
    {
        int minLength=Math.min(userInput.length(),sentence.length());
        for(int i=0;i<minLength;i++)
        {
            if(userInput.charAt(i)!=sentence.charAt(i))
            {
                inputText.getEditableText().setSpan(new android.text.style.BackgroundColorSpan(Color.RED),i,i+1,0);
                errorCount++;
            }
            else
            {
                inputText.getEditableText().setSpan(new android.text.style.BackgroundColorSpan(Color.WHITE),i,i+1,0);
            }
        }
    }
    public void calculateResults()
    {
        endTime = System.currentTimeMillis();
        int elapsedTimeInSeconds=(int) (endTime -startTime)/1000;
        int wpm=(int)(wordsTyped /(elapsedTimeInSeconds/(float)WORDS_PER_MINUTE));
        int totalCharacters=sentence.length();
        int accuracy=(int)(((float)(totalCharacters-errorCount)/totalCharacters)*100);
        resultTextView.setText("WPM:"+wpm+"\nAccuracy:"+accuracy+"%"+"\nError:"+errorCount);
        Toast.makeText(this,"Typing test completed!",Toast.LENGTH_SHORT).show();
    }
}