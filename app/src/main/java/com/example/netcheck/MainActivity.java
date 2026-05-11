package com.example.netcheck;

import android.content.Context;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private ImageButton myButton;
    private ImageView statusImage;
    private ConstraintLayout constraintLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myButton = (ImageButton) findViewById(R.id.myButton);
        statusImage = (ImageView) findViewById(R.id.statusImage);
        constraintLayout = (ConstraintLayout) findViewById(R.id.constraintLayout);
    }

    public void onClick(View view) {
        ConnectivityManager connectivityManager =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();

        if (networkInfo != null && networkInfo.isConnected()) {
            myButton.setVisibility(View.INVISIBLE);
            statusImage.setImageResource(R.drawable.online);
            statusImage.setVisibility(View.VISIBLE);
            constraintLayout.setBackgroundColor(Color.parseColor("#E8F5E9"));
            Toast.makeText(this, "Подключение установлено", Toast.LENGTH_SHORT).show();
        } else {
            myButton.setVisibility(View.INVISIBLE);
            statusImage.setImageResource(R.drawable.offline);
            statusImage.setVisibility(View.VISIBLE);
            constraintLayout.setBackgroundColor(Color.parseColor("#FFEBEE"));
            Toast.makeText(this, "Подключение отсутствует", Toast.LENGTH_SHORT).show();
        }
    }
}
