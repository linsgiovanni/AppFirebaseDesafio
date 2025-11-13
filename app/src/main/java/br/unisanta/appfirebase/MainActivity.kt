package br.unisanta.appfirebase

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.appfirebase.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        auth = Firebase.auth
        val db = Firebase.firestore

        binding.btnLogin.setOnClickListener {
            val email = binding.edtEmail.text.toString()
            val senha = binding.edtSenha.text.toString()
            auth.signInWithEmailAndPassword(email, senha)
                .addOnCompleteListener { task ->
                    if (!task.isSuccessful) {
                        Toast.makeText(
                            this,
                            "Login Inválido ${task.exception?.message}!",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                        db.collection("usuarios").whereEqualTo("email", email).get()
                            .addOnSuccessListener { result ->
                                if(!result.isEmpty) {
                                    var tipo = result.documents[0].getString("tipo")
                                    if (tipo == "Medico") {
                                        val intent = Intent(this, ListaAgendamentosActivity::class.java)
                                        startActivity(intent)
                                    } else {
                                        val intent = Intent(this, CadastroActivity::class.java)
                                        startActivity(intent)
                                    }
                                }

                            }


                }
        }

        binding.btnCadastrar.setOnClickListener {
            val intent = Intent(this,CadastroUsuarioActivity::class.java)
            startActivity(intent)
        }
    }
}