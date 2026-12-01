package com.yousefobeid.dm2_assign1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import android.net.Uri;
import android.widget.Toast;

import java.io.IOException;

import com.yousefobeid.dm2_assign1.databinding.ActivityAddPlayerBinding;

public class AddPlayerActivity extends AppCompatActivity {

    ActivityAddPlayerBinding binding;
    MyViewModel viewModel;


    Bitmap playerImage;

    ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {
                    if (o.getResultCode() == RESULT_OK && o.getData() != null) {
                        Uri uri = o.getData().getData();
                        try {
                            Bitmap original = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                            playerImage = Bitmap.createScaledBitmap(original, 300, 300, true);
                            binding.playerImageIv.setImageBitmap(playerImage);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddPlayerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.takePicIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent I = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                launcher.launch(I);
            }
        });


        viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        binding.backArrowIc.setOnClickListener(v -> finish());

        binding.addPlayerBt.setOnClickListener(v -> {
            String name = binding.playerNameEt.getText().toString().trim();
            String shirt = binding.ShirtNumEt.getText().toString().trim();
            String year = binding.yearOfBirthEt.getText().toString().trim();

            if (name.isEmpty() || shirt.isEmpty() || year.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Player player = new Player(
                    name,
                    Integer.parseInt(shirt),
                    1,
                    playerImage,
                    Long.parseLong(year)
            );
            viewModel.insertPlayer(player);
            finish();
        });

    }
}