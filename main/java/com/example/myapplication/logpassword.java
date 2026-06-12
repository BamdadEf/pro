package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class logpassword extends AppCompatActivity {
    public static String name1="";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.logpassword);
EditText valuname=findViewById(R.id.name);
EditText valupassword=findViewById(R.id.password);
EditText valuusernaame=findViewById(R.id.username);
        Button back=findViewById(R.id.back);
        Button next=findViewById(R.id.next);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backintent=new Intent(logpassword.this,MainActivity.class);
                logpassword.this.startActivity(backintent);
            }

        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Handler handler=new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        contactmodel contactmodele=new contactmodel(valuname.getText().toString(),valuusernaame.getText().toString(),valupassword.getText().toString());
                        Intent nextintent=new Intent(logpassword.this,third.class);
                        contactmodele.getName();
                        contactmodele.getUsername();
                        contactmodele.getPassword();
                        nextintent.putExtra("contactmodele",contactmodele);
//                        String NAME=valuname.getText().toString();
//                        String PASSWORD=valupassword.getText().toString();
//                        String USERNAME=valuusernaame.getText().toString();
//                        nextintent.putExtra("name",NAME);
//                        nextintent.putExtra("username",USERNAME);
//                        nextintent.putExtra("password",PASSWORD);
                        logpassword.this.startActivity(nextintent);
                    }
                },3000);



            }
        });

    }
}
