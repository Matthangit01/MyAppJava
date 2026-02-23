package com.example.myappjava;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView questionTextView;
    private Button pressButton;
    private List<String> questions;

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

        questionTextView = findViewById(R.id.textView);
        pressButton = findViewById(R.id.button);

        initializeQuestions();

        pressButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandomQuestion();
            }
        });
    }

    private void initializeQuestions() {
        questions = new ArrayList<>();
        questions.add("If you could know one absolute truth about life, what would you want it to be?");
        questions.add("Is a good life defined more by happiness or by meaning?");
        questions.add("If everyone thought exactly like you, would the world be better or worse?");
        questions.add("Can something be morally right but emotionally wrong?");
        questions.add("Is it better to be honest or kind when the two conflict?");
        questions.add("If memories could be erased, should we erase painful ones?");
        questions.add("Does free will truly exist, or is everything predetermined?");
        questions.add("Are people shaped more by their past or their future goals?");
        questions.add("If no one remembered you after death, would your life still matter?");
        questions.add("Is suffering necessary for growth?");
        questions.add("Can silence communicate more than words?");
        questions.add("If time is an illusion, what does that say about aging?");
        questions.add("Are humans naturally good, naturally bad, or neutral?");
        questions.add("If emotions were visible, how would society change?");
        questions.add("Is ignorance sometimes a form of peace?");
        questions.add("Does technology bring us closer together or push us further apart?");
        questions.add("Can you love someone without fully understanding them?");
        questions.add("Is progress always good?");
        questions.add("If success had no social recognition, would you still chase it?");
        questions.add("Do people change, or do they just reveal who they always were?");
        questions.add("If you could relive one moment, would you choose joy or regret?");
        questions.add("Is fear a weakness or a survival tool?");
        questions.add("Can something be valuable even if it’s temporary?");
        questions.add("Is happiness a choice or a result?");
        questions.add("If we never questioned anything, would truth still exist?");
        questions.add("Does knowing more make life easier or harder?");
        questions.add("Is being alone the same as being lonely?");
        questions.add("If everyone had unlimited resources, would conflict still exist?");
        questions.add("Can doing nothing ever be productive?");
        questions.add("Is peace an internal state or an external condition?");
        questions.add("If emotions were programmable, should we control them?");
        questions.add("Is it better to seek truth even if it hurts?");
        questions.add("Does power reveal character or change it?");
        questions.add("Are rules meant to be followed or questioned?");
        questions.add("If humans lived forever, would life lose its value?");
        questions.add("Can failure be more useful than success?");
        questions.add("Is identity something we discover or create?");
        questions.add("Do people fear death or the unknown more?");
        questions.add("If you could see the consequences of every action, would you act differently?");
        questions.add("Is justice the same as fairness?");
        questions.add("Can love exist without sacrifice?");
        questions.add("Is reality shaped more by perception than facts?");
        questions.add("If everyone told the truth for one day, what would happen?");
        questions.add("Is hope a strength or an illusion?");
        questions.add("Can a person be truly selfless?");
        questions.add("If language didn’t exist, how would humans connect?");
        questions.add("Is change something we control or something that happens to us?");
        questions.add("Does time heal wounds or just make them easier to live with?");
        questions.add("Is freedom about having choices or having no limits?");
        questions.add("If meaning is self-created, does anything truly matter?");
    }

    private void showRandomQuestion() {
        if (questions != null && !questions.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(questions.size());
            String randomQuestion = questions.get(randomIndex);
            questionTextView.setText(randomQuestion);
        }
    }
}