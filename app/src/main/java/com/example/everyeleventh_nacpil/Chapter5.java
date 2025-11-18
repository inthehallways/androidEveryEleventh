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

public class Chapter5 extends AppCompatActivity {

    Intent i;
    TextView tv_chap5;
    String str_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chapter5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_chap5 = (TextView)findViewById(R.id.tv_chap5);
        i = getIntent();
        str_name = i.getStringExtra("str_name");
        tv_chap5.setText("Spencer leans forward, his hand reaching out to gently touch " + str_name + "'s. “Why didn’t you tell me?” \n\n" + str_name + " looks up, their eyes filled with sorrow. “Because I didn’t want to hurt you again.“After the accident, when you didn’t remember... I thought it was better that way. I thought I should just stay by your side as a best friend and make up for it somehow.” \n\nSpencer is silent, his mind reeling. Finally, he whispers, “You should have told me.” \n\n“I know,” " + str_name + " replies,  tears glistening in their eyes. “I just... didn’t want to lose you.” \n\nThe truth sits between them, fragile and raw. For the first time, Spencer sees " + str_name + " in a new light—not just as his best friend but as someone who has carried the weight of their shared past alone. \n\n“I don't know if I can feel the same way again, I don’t even know if I can remember everything,” Spencer admits, his voice barely above a whisper. \n\n“You don’t have to,” " + str_name + " says softly. “We can figure it out together. Or... if you’d rather not, I’ll understand.” \n\nSpencer stared at " + str_name + ". All the pieces finally falling into place. Those dreams weren’t just dreams—they were echoes of a life he’d forgotten. A life with " + str_name + ". \n\n“But I want to try. Maybe we can start over, " + str_name + "”. “Hmm, okay. One step at a time, Spence?.” \n\nSpence. The nickname that " + str_name + " hasn't spoken in God knows how long. \n\nAnd for the first time in forever, the weight of the 11th didn’t feel so heavy for the both of them.");

    }

    public void back (View view) {

        Intent i = new Intent(this, Chapter4.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

    public void next (View view) {

        Intent i = new Intent(this, MainActivity.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

}