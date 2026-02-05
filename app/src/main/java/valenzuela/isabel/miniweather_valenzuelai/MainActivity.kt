package valenzuela.isabel.miniweather_valenzuelai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Crear variables de los componentes
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        val tvCity = findViewById<TextView>(R.id.tvCity)
        val ivWeather = findViewById<ImageView>(R.id.ivWeather)
        val tvTemperature = findViewById<TextView>(R.id.tvTemperature)
        val tvWeather = findViewById<TextView>(R.id.tvWeather)
        val btnChangeWeather = findViewById<Button>(R.id.btnChangeWeather)

        // Asignarles datos iniciales
        tvGreeting.setText("Buenas noches!")
        tvCity.setText("Ciudad Obregón")
        tvTemperature.setText("20°")
        tvWeather.setText("Nublado")
        ivWeather.setImageResource(R.drawable.ic_cloudy)
        btnChangeWeather.setText("Cambiar el clima")

        // Función para cambiar el clima
        var indice = 0
        fun cambiarClima(tvWeather: TextView, ivWeather: ImageView) {
            // Las listas van sincronizadas con los indices
            val climas = listOf("Soleado", "Nublado", "Lluvioso", "Nieve", "Tormenta", "Ventoso")
            val icons = listOf(R.drawable.ic_sunny, R.drawable.ic_cloudy, R.drawable.ic_rainy, R.drawable.ic_snowy, R.drawable.ic_snowy, R.drawable.ic_windy)

            tvWeather.text = climas[indice]
            ivWeather.setImageResource(icons[indice])

            indice = (indice + 1) % climas.size
        }

        // Evento para cambiar el clima, se incluye el intent para lanzar la segunda activity
        btnChangeWeather.setOnClickListener {
            cambiarClima(tvWeather, ivWeather)

            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

    }
}