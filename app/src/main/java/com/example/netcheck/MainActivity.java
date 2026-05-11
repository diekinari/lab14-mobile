package com.example.netcheck;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private ImageButton myButton;
    private ConstraintLayout constraintLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myButton = (ImageButton) findViewById(R.id.myButton);
        constraintLayout = (ConstraintLayout) findViewById(R.id.constraintLayout);
    }

    public void onClick(View view) {
        ConnectivityManager connectivityManager =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();

        if (networkInfo != null && networkInfo.isConnected()) {
            myButton.setVisibility(View.INVISIBLE);
            constraintLayout.setBackgroundResource(R.drawable.online);
            Toast.makeText(this, "Подключение установлено", Toast.LENGTH_SHORT).show();
        } else {
            myButton.setVisibility(View.INVISIBLE);
            constraintLayout.setBackgroundResource(R.drawable.offline);
            Toast.makeText(this, "Подключение отсутствует", Toast.LENGTH_SHORT).show();
        }
    }
}
