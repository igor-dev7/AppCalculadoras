package com.example.appidade

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/** Menu com as três calculadoras disponíveis depois do login. */
class MenuActivity : AppCompatActivity() {

    private lateinit var tvSaudacao: TextView
    private lateinit var cardImc: View
    private lateinit var cardIdade: View
    private lateinit var cardMedia: View
    private lateinit var cardSair: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        tvSaudacao = findViewById(R.id.tvSaudacao)
        cardImc = findViewById(R.id.cardImc)
        cardIdade = findViewById(R.id.cardIdade)
        cardMedia = findViewById(R.id.cardMedia)
        cardSair = findViewById(R.id.cardSair)

        val usuario = intent.getStringExtra(LoginActivity.EXTRA_USUARIO) ?: ""
        tvSaudacao.text = getString(R.string.menu_saudacao, usuario)

        cardImc.setOnClickListener { abrir(ImcActivity::class.java) }
        cardIdade.setOnClickListener { abrir(IdadeActivity::class.java) }
        cardMedia.setOnClickListener { abrir(MediaActivity::class.java) }

        cardSair.setOnClickListener { sair() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Animacoes.entrada(findViewById(R.id.conteudo))
    }

    private fun abrir(tela: Class<*>) {
        startActivity(Intent(this, tela))
    }

    private fun sair() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
