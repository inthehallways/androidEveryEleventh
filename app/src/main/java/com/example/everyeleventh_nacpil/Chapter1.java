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

public class Chapter1 extends AppCompatActivity {

    Intent i;
    TextView tv_chap1;
    String str_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chapter1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_chap1 = (TextView)findViewById(R.id.tv_chap1);
        i = getIntent();
        str_name = i.getStringExtra("str_name");
        tv_chap1.setText(str_name + " watches as Spencer, his best friend, stares at the calendar, his fingers lingering on the date: the 11th. Since last year, it's a monthly occurrence that Spencer can't ignore. Despite his attempts to appear indifferent, Spencer seems lost in thought. \n\n“Another bad dream?” " + str_name + " asks cautiously. \n\n“They're just dreams,” Spencer responds quickly, brushing off the concern. \n\nSo " + str_name + " doesn't press further. \n\nInstead, they look away, and absently fiddle with the bracelet on their wrist—a habit they’ve picked up every time the 11th comes around. The small gesture feels grounding, though they’re not entirely sure for whom. \n\nThe silence stretches between the two best friends, heavy with things unsaid. Finally, " + str_name + " shifts, breaking the stillness. \n\n“Well, as long as these ‘just dreams’ aren’t keeping you up too much,” Spencer says lightly, flashing a grin. \n\n Spencer snorts. “If they were, you’d be the last person I’d tell.” \n\n“Hey!” " + str_name + " protests , pretending to be offended. “I’m an excellent listener.” \n\nThe playful exchange softens the mood, and for a moment, it feels like any other day.");

    }

    public void back (View view) {

        Intent i = new Intent(this, MainActivity.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

    public void next (View view) {

        Intent i = new Intent(this, Chapter2.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }
}