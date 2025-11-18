package com.example.everyeleventh_nacpil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Chapter4 extends AppCompatActivity {

    Intent i;
    TextView tv_chap4;
    String str_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chapter4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_chap4 = (TextView)findViewById(R.id.tv_chap4);
        i = getIntent();
        str_name = i.getStringExtra("str_name");
        tv_chap4.setText(str_name + " freezes, their breath catching for just a moment before they recover. “Maybe you remembered wro-” \n\n“Hey...” Spencer begins, his voice soft but steady. “You know how much you mean to me, right? You're my best-est friend... but can you be honest with me?” \n\nSpencer continued. “These dreams... they're not just dreams, are they? They're memories.” \n\n" + str_name + " looks away, their fingers instinctively moving to their bracelet. “What makes you say that?” \n\n“Because as much as you see through me, I see through you, " + str_name + ". And that—” Spencer points to " + str_name + "'s bracelet. “—is a detail I can never miss. That's yours. And it couldn't be anyone else's because that's personalized.” \n\n“And I know because I was the one who gave that to you before.” \n\n" + str_name + ", in shock, exhales shakily, their eyes glistening. “You remember?” they ask quietly.\n\n“Not everything,” Spencer admits. “Just flashes. We were in a car. We were arguing. And then... the crash. I feel like there's more to us than what I know.”\n\n" + str_name + "'s shoulders sag, as if the weight of the truth has been pressing on them for far too long. They look down at their hands, their voice barely above a whisper. “It was my fault. We were way more than friends. We were... everything to each other. Then July 11 came, we were driving home after celebrating our 4th anniversary, we argued because I told you I was leaving for a job opportunity. You were upset because your life is here and you didn't want to move, and I didn’t handle it well. And then the accident happened and you lost your memory.”");

    }

    public void back (View view) {

        Intent i = new Intent(this, Chapter3.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

    public void next (View view) {

        Intent i = new Intent(this, Chapter5.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

}