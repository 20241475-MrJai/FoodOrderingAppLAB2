package com.example.foodorderingapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSuccessActivity extends AppCompatActivity {

    TextView txtDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_success);

        txtDetails = findViewById(R.id.txtDetails);

        String name = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");
        String food = getIntent().getStringExtra("food");

        txtDetails.setText(
                "Customer Name: " + name +
                        "\n\nPhone Number: " + phone +
                        "\n\nEmail Address: " + email +
                        "\n\nFood Item Ordered: " + food
        );
    }
}