package com.example.heartsync_mobile;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class dataPage extends AppCompatActivity {

    CardView cardName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.data_page);

//        // Initialize cardName
        cardName = findViewById(R.id.data);

        // Set click listener for cardName
        cardName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start SecondActivity when cardName is clicked
                Intent intent = new Intent(dataPage.this, AppCompatActivity.class);
                startActivity(intent);

                // Optionally, you can finish the current activity
                // finish();

                // Display a toast message
//                Toast.makeText(dataPage.this, "Card Clicked!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
