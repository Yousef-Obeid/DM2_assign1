package com.yousefobeid.dm2_assign1;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.yousefobeid.dm2_assign1.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    PlayerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        adapter = new PlayerAdapter();
        binding.listView.setLayoutManager(new LinearLayoutManager(this));
        binding.listView.setAdapter(adapter);

        MyViewModel viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        Team defaultTeam = new Team("allPlayerOfWorld", 0);
        defaultTeam.setId(1);
        viewModel.insertTeam(defaultTeam);

        viewModel.getAllPlayers().observe(this, players -> adapter.setPlayers(players));

        binding.addPlayerBt.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddPlayerActivity.class)));



    }
}