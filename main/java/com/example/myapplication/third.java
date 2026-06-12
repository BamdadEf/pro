package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class third extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);
        //thread,runable
//       Runnable runnable=new Runnable() {
//           @Override
//           public void run() {
//               try {
//                   Thread.sleep(3000);
//               } catch (InterruptedException e) {
//                   throw new RuntimeException(e);
//               }
//
//           }
//       };
//        Thread thread=new Thread(runnable);
//        thread.start();
        //.......
        TextView shownane=findViewById(R.id.Showname);
        TextView showpassword=findViewById(R.id.showpassword);
        TextView showusername=findViewById(R.id.Showusername);
        Button accept=findViewById(R.id.acceptes);
        Button back=findViewById(R.id.back);

Bundle bundle=getIntent().getExtras();

if(bundle!=null){
    contactmodel value=getIntent().getExtras().getParcelable("contactmodele");
    String names=value.getName();
    String usernames=value.getUsername();
    String passwords=value.getPassword();
    shownane.setText(names);
    showusername.setText(usernames);
    showpassword.setText(passwords);
//    String names=bundle.getString("name","null");
//    String usernames=bundle.getString("username","null");
//    String passwords=bundle.getString("password","null");
//    shownane.setText(names);
//    showusername.setText(usernames);
//    showpassword.setText(passwords);

}
accept.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        Bundle bundleee=getIntent().getExtras();

        String names=bundleee.getString("name","null");

        String usernames=bundleee.getString("username","null");
        String passwords=bundleee.getString("password","null");
        Toast.makeText( third.this,"names      :  "+names+"  usernames    :  "+usernames+"   password   :  "+passwords,Toast.LENGTH_SHORT).show();
    }
});
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backintent=new Intent(third.this,logpassword.class);
                third.this.startActivity(backintent);
            }

        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}