package com.jahahenterprise.ospital  // Ajusta al paquete real de tu app

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.jahahenterprise.ospital.databinding.ActivityRegistroVendedorBinding

class RegistroVendedorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistroVendedorBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var progressDialog: ProgressDialog

    private var nombres = ""
    private var email = ""
    private var password = ""
    private var cpassword = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistroVendedorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar Firebase Auth y ProgressDialog
        firebaseAuth = FirebaseAuth.getInstance()
        progressDialog = ProgressDialog(this).apply {
            setTitle("Por favor espera")
            setCanceledOnTouchOutside(false)
        }

        // Botón de registro
        binding.btnRegistrarV.setOnClickListener {
            validarInformacion()
        }
    }

    private fun validarInformacion() {
        nombres = binding.etNombresV.text.toString().trim()
        email = binding.etEmailV.text.toString().trim()
        password = binding.etPasswordV.text.toString().trim()
        cpassword = binding.etCPasswordV.text.toString().trim()

        when {
            nombres.isEmpty() -> {
                binding.etNombresV.error = "Ingrese su nombre completo"
                binding.etNombresV.requestFocus()
            }
            email.isEmpty() -> {
                binding.etEmailV.error = "Ingrese su email"
                binding.etEmailV.requestFocus()
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding.etEmailV.error = "Email no válido"
                binding.etEmailV.requestFocus()
            }
            password.isEmpty() -> {
                binding.etPasswordV.error = "Ingrese su password"
                binding.etPasswordV.requestFocus()
            }
            password.length < 6 -> {
                binding.etPasswordV.error = "Necesita 6 o más caracteres"
                binding.etPasswordV.requestFocus()
            }
            cpassword.isEmpty() -> {
                binding.etCPasswordV.error = "Confirme su password"
                binding.etCPasswordV.requestFocus()
            }
            password != cpassword -> {
                binding.etCPasswordV.error = "No coincide verificación de password"
                binding.etCPasswordV.requestFocus()
            }
            else -> {
                registrarVendedor()
            }
        }
    }

    private fun registrarVendedor() {
        progressDialog.show()

        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                // Actualizar nombre de usuario en perfil
                val user = firebaseAuth.currentUser
                val updates = UserProfileChangeRequest.Builder()
                    .setDisplayName(nombres)
                    .build()

                user?.updateProfile(updates)
                    ?.addOnCompleteListener { task ->
                        progressDialog.dismiss()
                        if (task.isSuccessful) {
                            // Ir a MainActivity
                            startActivity(Intent(this, MainActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(
                                this,
                                "Error actualizando perfil: ${task.exception?.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            }
            .addOnFailureListener { e ->
                progressDialog.dismiss()
                Toast.makeText(
                    this,
                    "Registro fallido: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}
