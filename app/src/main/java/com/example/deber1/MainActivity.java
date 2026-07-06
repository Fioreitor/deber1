package com.example.deber1;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.deber1.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private Bitmap fotoCapturada = null;

    // Manejador moderno para recibir el resultado de la cámara
    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bundle extras = result.getData().getExtras();
                    fotoCapturada = (Bitmap) extras.get("data");
                    binding.imgPreview.setImageBitmap(fotoCapturada);
                }
            }
    );

    // Manejador moderno para gestionar la solicitud de permisos en tiempo de ejecución
    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    abrirCamara();
                } else {
                    Toast.makeText(this, "Permiso de cámara denegado", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Botón para capturar fotografía gestionando permisos
        binding.btnCamara.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                abrirCamara();
            } else {
                requestPermissionLauncher.launch(Manifest.permission.CAMERA);
            }
        });

        // Botón para procesar, validar y enviar los datos recopilados
        binding.btnGuardar.setOnClickListener(v -> {
            String nombre = binding.inputNombre.getText().toString().trim();
            String edad = binding.inputEdad.getText().toString().trim();
            String correo = binding.inputCorreo.getText().toString().trim();
            String telefono = binding.inputTelefono.getText().toString().trim();

            // Validaciones básicas de campos vacíos
            if (nombre.isEmpty() || edad.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (fotoCapturada == null) {
                Toast.makeText(this, "Debe capturar una fotografía primero", Toast.LENGTH_SHORT).show();
                return;
            }

            // Uso de Intent Explícito con extras para enviar datos a la otra Activity
            Intent intent = new Intent(MainActivity.this, ResumenActivity.class);
            intent.putExtra("X_NOMBRE", nombre);
            intent.putExtra("X_EDAD", edad);
            intent.putExtra("X_CORREO", correo);
            intent.putExtra("X_TELEFONO", telefono);
            intent.putExtra("X_FOTO", fotoCapturada);
            startActivity(intent);
        });
    }

    private void abrirCamara() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            cameraLauncher.launch(takePictureIntent);
        }
    }
}