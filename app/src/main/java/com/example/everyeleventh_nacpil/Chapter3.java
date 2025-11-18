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

public class Chapter3 extends AppCompatActivity {

    Intent i;
    TextView tv_chap3;
    String str_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chapter3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_chap3 = (TextView)findViewById(R.id.tv_chap3);
        i = getIntent();
        str_name = i.getStringExtra("str_name");
        tv_chap3.setText("July 11th came, and Spencer has another dream, sharper and more vivid than before. He's in the car, arguing with someone. His voice is raised, filled with frustration. \n\n“You're leaving?” they yell. “After everything?” \n\nA reply comes, but it's muffled, as if underwater. Spencer catches a glimpse of the person he's arguing with—their hand gripping the steering wheel tightly, a familiar bracelet glinting faintly in the dim light. Then headlights appear, too bright to ignore. The dream cuts off as the impact looms, and Spencer wakes with a start, his heart racing.\n\nFew hours later, " + str_name + "—who's ready to spend the night and the 12th with Spencer—comes to his apartment, a habit born out of concern to ensure his best friend has someone with him every time he wakes up of his sleep every 11th. However, " + str_name + " finds Spencer sitting on the couch wide awake earlier than expected, his knees pulled to their chest. \n\n“Rough night?” " + str_name + " asks gently, sitting beside him. \n\n“It was clearer this time,” Spencer admits. “I was angry, and I said all sorts of things about a person leaving. I don't really understand, but all I'm sure is that I was arguing with someone in a car...” \n\n“I think that someone was you.”");

    }

    public void back (View view) {

        Intent i = new Intent(this, Chapter2.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

    public void next (View view) {

        Intent i = new Intent(this, Chapter4.class);
        i.putExtra("str_name", str_name);
        startActivity(i);

    }

}