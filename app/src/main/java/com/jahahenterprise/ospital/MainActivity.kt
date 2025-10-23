package com.jahahenterprise.ospital

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.jahahenterprise.ospital.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var firebaseAuth : FirebaseAuth?= null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtenemos NavController del NavHostFragment
        val navController = findNavController(R.id.nav_host_fragment_activity_main)

        // Configuramos BottomNavigationView con NavController
        val bottomNav = binding.navView as BottomNavigationView
        bottomNav.setupWithNavController(navController)


        firebaseAuth =FirebaseAuth.getInstance()
        comprobarSesion()


        // Listener opcional: asignar navegación manual
        bottomNav.setOnItemSelectedListener { item ->
            // Navega al fragmento cuyo ID coincide con itemId
            navController.navigate(item.itemId)
            true
        }

        // Listener para búsqueda
        binding.searchCard.setOnClickListener {
            Toast.makeText(this, "Buscar: ${binding.searchEditText.text}", Toast.LENGTH_SHORT).show()
        }

        // Listener para carrito
        binding.cartIcon.setOnClickListener {
            Toast.makeText(this, "Carrito presionado", Toast.LENGTH_SHORT).show()
        }


    }

    private fun comprobarSesion() {
        if(firebaseAuth!!.currentUser ==null){
            /* SI EL USUARIO NO HA INICIADO LO DIRIJE A LA OPCION DE LOGIN*/
            startActivity(Intent(applicationContext, RegistroVendedorActivity::class.java))
            Toast.makeText(applicationContext, "Vendedor no registrado o logueado", Toast.LENGTH_SHORT).show()
        }else{
            Toast.makeText(applicationContext, "Vendedor en Linea", Toast.LENGTH_SHORT).show()

        }
    }

}
