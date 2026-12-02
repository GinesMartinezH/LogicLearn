package com.example.logiclearn

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.logiclearn.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarInsets()
        configurarEventos()
        verificarSesionYCargarInicio(savedInstanceState)
    }

    private fun configurarInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun configurarEventos() {
        binding.btnLogout.setOnClickListener {
            // TODO: Conectar con authViewModel.logout() y redirigir a LoginActivity (RF-03)
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        }
    }

    private fun verificarSesionYCargarInicio(savedInstanceState: Bundle?) {
        // TODO: Observar authViewModel.estadoSesion (RF-04).
        // Si usuario == null -> startActivity(Intent(this, LoginActivity::class.java)) y finish()

        actualizarCabeceraUsuario(alias = "Alumno", nivel = 1, xpTotal = 0)

        if (savedInstanceState == null) {
            // TODO: Cargar LessonListFragment en binding.fragmentContainer (RF-05)
        }
    }

    fun actualizarCabeceraUsuario(alias: String, nivel: Int, xpTotal: Int) {
        binding.tvUserAlias.text = "¡Hola, $alias!"
        binding.tvUserProgress.text = "Nivel $nivel · $xpTotal XP"
    }
}