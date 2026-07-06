package com.example.deber1;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.deber1.databinding.ActivityResumenBinding;

public class ResumenActivity extends AppCompatActivity {

    private ActivityResumenBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResumenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Recepción y desempaquetado de los datos enviados por la actividad anterior
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nombre = extras.getString("X_NOMBRE");
            String edad = extras.getString("X_EDAD");
            String correo = extras.getString("X_CORREO");
            String telefono = extras.getString("X_TELEFONO");
            Bitmap foto = (Bitmap) extras.getParcelable("X_FOTO");

            // Construcción estructurada del texto resumen
            StringBuilder info = new StringBuilder();
            info.append("> NOMBRE: ").append(nombre).append("\n\n")
                    .append("> EDAD: ").append(edad).append(" años\n\n")
                    .append("> CORREO: ").append(correo).append("\n\n")
                    .append("> TELÉFONO: ").append(telefono).append("\n\n")
                    .append("-----------------------------\n")
                    .append("ESTADO: PERFIL EMITIDO LOCALMENTE");

            binding.txtResumenData.setText(info.toString());

            if (foto != null) {
                binding.imgFotoPerfil.setImageBitmap(foto);
            }
        }

        // Finalización de la actividad actual para retornar al estado previo en la pila del ciclo de vida
        binding.btnRegresar.setOnClickListener(v -> finish());
    }
}