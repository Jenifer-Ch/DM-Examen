package com.game.simpsonslemas;

import androidx.core.content.ContextCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.game.simpsonslemas.models.Personajes;
import com.squareup.picasso.Picasso;

public class DetailsActivity extends AppCompatActivity {

    ImageView imgPersonaje;
    TextView tvNombrePersonaje;
    TextView tvOcupacionPersonaje;
    TextView tvEdadPersonaje;
    TextView tvEstadoPersonaje;
    TextView tvFrasePersonaje;
    Personajes personajes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        imgPersonaje         = findViewById(R.id.img_detalle_personaje);
        tvNombrePersonaje    = findViewById(R.id.tv_detalle_nombre);
        tvOcupacionPersonaje = findViewById(R.id.tv_detalle_ocupacion);
        tvEdadPersonaje      = findViewById(R.id.tv_detalle_edad);
        tvEstadoPersonaje    = findViewById(R.id.tv_detalle_estado);
        tvFrasePersonaje     = findViewById(R.id.tv_detalle_frase);

        // TODO: Implementar la lógica para mostrar los datos del personaje
        // 1. Obtener el objeto Personajes del Intent usando getIntent().getParcelableExtra() o getSerializableExtra()
        Bundle extras = getIntent().getExtras();
        // 2. Validar que el objeto no sea null
        if (extras != null) {
            personajes = (Personajes) extras.getSerializable("PERSONAJE");
        }
        // 3. Cargar la imagen del personaje usando Picasso con la URL: "https://cdn.thesimpsonsapi.com/200" + portrait_path
        String urlImagen = "https://cdn.thesimpsonsapi.com/200" + personajes.getPortrait_path();
        Picasso.get()
                .load(urlImagen)
                .into(imgPersonaje);
        // 4. Mostrar el nombre del personaje en tvNombrePersonaje
        tvNombrePersonaje.setText(personajes.getName());
        // 5. Mostrar la ocupación en tvOcupacionPersonaje
        tvOcupacionPersonaje.setText(personajes.getOccupation());
        // 6. Mostrar la edad en tvEdadPersonaje (si la edad es 0, ocultar el TextView)
        if(personajes.getAge() == 0) {
            tvEdadPersonaje.setVisibility(View.GONE);
        } else {
            tvEdadPersonaje.setText(personajes.getAge()+"");
        }
        // 7. Mostrar el estado (status) en tvEstadoPersonaje
        //    - Si el estado es "Deceased", usar fondo rectangle_deceased_textview y color rojo
        //    - Si el estado es diferente, usar fondo rectangle_alive_textview y color verde
        if (personajes.getStatus().equalsIgnoreCase("Deceased")) {
            tvEstadoPersonaje.setBackground(ContextCompat.getDrawable(this, R.drawable.rectangle_deceased_textview));
            tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.red));
        } else {
            tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.green));
        }
        // 8. Mostrar la primera frase del array de phrases en tvFrasePersonaje (si no hay frases, mostrar "Sin frase")
        StringBuilder textoConcatenado = new StringBuilder();
        textoConcatenado.append("\t\t Frase del personaje: \n \n");
        for (String textoFrase: personajes.getPhrases()) {
            textoConcatenado.append(" - "+textoFrase + "\n");
        }
        tvFrasePersonaje.setText(textoConcatenado);

    }
}