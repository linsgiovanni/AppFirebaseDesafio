package br.unisanta.appfirebase

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.appfirebase.databinding.ActivityCadastroBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class CadastroActivity : AppCompatActivity() {
        private lateinit var binding: ActivityCadastroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCadastroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val db = Firebase.firestore

        binding.btnSalvar.setOnClickListener{
            val nome = binding.edtNome.text.toString()
            val agendamento = hashMapOf(
                "nome" to nome,
            )
            db.collection("agendamentos").add(agendamento)
                .addOnSuccessListener { Toast.makeText(this,"Cadastrado",Toast.LENGTH_SHORT).show() }
                .addOnFailureListener { Toast.makeText(this,"Não Cadastrado",Toast.LENGTH_SHORT).show() }
        }

    }
}