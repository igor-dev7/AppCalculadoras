package com.example.appidade

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

/** Tela de entrada do app. Só libera o menu com o usuário e a senha da turma. */
class LoginActivity : AppCompatActivity() {

    private lateinit var etUsuario: EditText
    private lateinit var etSenha: EditText
    private lateinit var tvErro: TextView
    private lateinit var btEntrar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        etUsuario = findViewById(R.id.etUsuario)
        etSenha = findViewById(R.id.etSenha)
        tvErro = findViewById(R.id.tvErro)
        btEntrar = findViewById(R.id.btEntrar)

        btEntrar.setOnClickListener {
            entrar()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Animacoes.entrada(findViewById(R.id.conteudo), btEntrar)
    }

    private fun entrar() {
        val usuario = etUsuario.text.toString().trim()
        val senha = etSenha.text.toString()

        if (usuario.isEmpty() || senha.isEmpty()) {
            tvErro.setText(R.string.login_erro_vazio)
            return // Para a execução do código aqui
        }

        if (usuario != USUARIO || senha != SENHA) {
            tvErro.setText(R.string.login_erro_invalido)
            etSenha.setText("")
            return
        }

        tvErro.text = ""
        val intent = Intent(this, MenuActivity::class.java)
        intent.putExtra(EXTRA_USUARIO, usuario)
        startActivity(intent)
        finish() // impede voltar para o login pelo botão de voltar
    }

    companion object {
        const val EXTRA_USUARIO = "usuario"
        private const val USUARIO = "aluno"
        private const val SENHA = "1234"
    }
}
