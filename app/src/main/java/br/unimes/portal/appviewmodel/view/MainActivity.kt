package br.unimes.portal.appviewmodel.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.viewModels
import br.unimes.portal.appviewmodel.R
import br.unimes.portal.appviewmodel.databinding.ActivityMainBinding
import br.unimes.portal.appviewmodel.viewmodel.UserViewModel



class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val userViewModel: UserViewModel by viewModels()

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

        binding.btnLogar.setOnClickListener {
            val email = binding.edtEmail.text.toString()
            val senha = binding.edtSenha.text.toString()
            val retorno = userViewModel.logar(email,senha)
            val builder = AlertDialog.Builder(this)
            builder.setMessage(retorno).create().show()

        }

        binding.btnCadastrar.setOnClickListener {
            val email = binding.edtEmail.text.toString()
            val senha = binding.edtSenha.text.toString()
            val retorno = userViewModel.cadastrar(email,senha)
            val builder = AlertDialog.Builder(this)
            builder.setMessage(retorno).create().show()

        }


    }
}