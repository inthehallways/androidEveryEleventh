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

public class Chapter2 extends AppCompatActivity {

    Intent i;
    TextView tv_chap2;
    String str_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chapter2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_chap2 = (TextView)findViewById(R.id.tv_chap2);
        i = getIntent();
        str_name = i.getStringExtra("str_name");
        tv_chap2.setText("The dreams don't stop. \n\nBy now, " + str_name + " has learned to recognize the signs. The restless nights, the quiet stares at the 11th number in the calendar, the way Spencer avoids talking about certain things—it’s a pattern " + str_name + " knows all too well. \n\n“It's been happening for a year now, ” " + str_name + " says one morning of the 12th, their tone gentle but careful. “Don't you think it's time to talk about it?” \n\nSilence. \n\n“Do you remember anything specific from last night?” " + str_name + " directly asks his best friend now, while casually sipping their coffee. \n\nSpencer hesitates but finally relents, his voice low and uncertain. \n\n“Just fragments. It's always the same,” he begins. “I'm arguing with someone, and then there's a crash... I wake up feeling like I've lost something—someone important.” \n\n" + str_name + " nods slowly, their expression unreadable. “Dreams can be strange that way,” they say softly, their voice careful. \n\nSpencer looks at his best friend, as if searching for something in their face—anything that could help him ease their worries about these dreams. “Do you think it means something?” \n\n" + str_name + " hesitates, then nods, though they don't meet Spencer's gaze. “Maybe, maybe not,” they murmur. “But sometimes, it’s better to let things come naturally instead of trying to figure everything out all at once.” \n\nThe words linger between them, quiet but heavy with meaning, though neither of them says anything more.");


    }

    public void back (View view) {

        Intent i = new Intent(this, Chapter1.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

    public void next (View view) {

        Intent i = new Intent(this, Chapter3.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

}