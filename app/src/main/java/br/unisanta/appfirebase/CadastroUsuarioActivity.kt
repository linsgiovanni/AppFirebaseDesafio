package br.unisanta.appfirebase

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.appfirebase.databinding.ActivityCadastroBinding
import br.unisanta.appfirebase.databinding.ActivityCadastrousuarioBinding
import br.unisanta.appfirebase.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class CadastroUsuarioActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCadastrousuarioBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCadastrousuarioBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        auth = Firebase.auth
        val db = Firebase.firestore

        binding.btnEnviarCadastro.setOnClickListener {
            val email = binding.edtEmailuser.text.toString()
            val senha = binding.edtSenhauser.text.toString()
            val tipo = binding.edtTipouser.text.toString()

            val usuario = hashMapOf(
                "email" to email,
                "senha" to senha,
                "tipo" to tipo)

            auth.createUserWithEmailAndPassword(email,senha)
                .addOnSuccessListener { Toast.makeText(this,"Cadastrado!",Toast.LENGTH_SHORT).show() }
                .addOnFailureListener { Toast.makeText(this,"Não Cadastrado",Toast.LENGTH_SHORT).show() }

            db.collection("usuarios").add(usuario)
                .addOnSuccessListener { Toast.makeText(this,"Cadastrado no Banco",Toast.LENGTH_SHORT).show() }
                .addOnFailureListener { Toast.makeText(this,"Não Cadastrado no Banco",Toast.LENGTH_SHORT).show() }
        }
        binding.btnLoginUser.setOnClickListener {
            val intent = Intent(this,MainActivity::class.java)
            startActivity(intent)
        }
    }

    }
