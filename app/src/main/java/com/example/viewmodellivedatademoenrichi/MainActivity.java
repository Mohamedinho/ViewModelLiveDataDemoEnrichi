package com.example.viewmodellivedatademoenrichi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private CounterViewModel viewModel;
    private TextView tvCount;
    private TextView tvStatus;
    private Button btnIncrement, btnDecrement, btnReset, btnBackground;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des vues
        tvCount = findViewById(R.id.tvCount);
        tvStatus = findViewById(R.id.tvStatus);
        btnIncrement = findViewById(R.id.btnIncrement);
        btnDecrement = findViewById(R.id.btnDecrement);
        btnReset = findViewById(R.id.btnReset);
        btnBackground = findViewById(R.id.btnBackground);

        // 1. Initialisation du ViewModel
        viewModel = new ViewModelProvider(this).get(CounterViewModel.class);

        // 2. Observation du LiveData
        viewModel.getCount().observe(this, count -> {
            tvCount.setText(String.valueOf(count));
            tvStatus.setText("Dernière mise à jour : " + new java.util.Date().toString());
        });

        // 3. Actions utilisateur
        btnIncrement.setOnClickListener(v -> viewModel.increment());
        btnDecrement.setOnClickListener(v -> viewModel.decrement());
        btnReset.setOnClickListener(v -> viewModel.reset());
        
        btnBackground.setOnClickListener(v -> {
            Toast.makeText(this, "Lancement incrément différé (2s)...", Toast.LENGTH_SHORT).show();
            viewModel.incrementFromBackground();
        });

        // Feedback visuel pour la rotation
        if (savedInstanceState != null) {
            Toast.makeText(this, "Activity Recréée ! Données restaurées par le ViewModel.", Toast.LENGTH_SHORT).show();
        }
    }
}
