package com.example.appidade

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import java.util.Calendar

/** Calcula a idade em anos completos e converte para meses e dias. */
class IdadeActivity : AppCompatActivity() {

    private lateinit var etAnoAtual: EditText
    private lateinit var etAnoNascimento: EditText
    private lateinit var tvIdadeAnos: TextView
    private lateinit var tvIdadeMeses: TextView
    private lateinit var tvIdadeDias: TextView
    private lateinit var tvMensagem: TextView
    private lateinit var btCalcular: MaterialButton
    private lateinit var btLimpar: MaterialButton
    private lateinit var btVoltar: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_idade)

        etAnoAtual = findViewById(R.id.etAnoAtual)
        etAnoNascimento = findViewById(R.id.etAnoNascimento)
        tvIdadeAnos = findViewById(R.id.tvIdadeAnos)
        tvIdadeMeses = findViewById(R.id.tvIdadeMeses)
        tvIdadeDias = findViewById(R.id.tvIdadeDias)
        tvMensagem = findViewById(R.id.tvMensagem)
        btCalcular = findViewById(R.id.btCalcular)
        btLimpar = findViewById(R.id.btLimpar)
        btVoltar = findViewById(R.id.btVoltar)

        // Já sugere o ano atual do aparelho, mas o usuário pode alterar
        etAnoAtual.setText(Calendar.getInstance().get(Calendar.YEAR).toString())
        etAnoNascimento.requestFocus()

        btCalcular.setOnClickListener { calcular() }

        btLimpar.setOnClickListener {
            Toast.makeText(this, R.string.msg_campos_limpos, Toast.LENGTH_SHORT).show()
            limpar()
        }

        btVoltar.setOnClickListener { finish() }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Animacoes.entrada(findViewById(R.id.conteudo), btCalcular, btLimpar)
    }

    private fun limpar() {
        etAnoAtual.setText(Calendar.getInstance().get(Calendar.YEAR).toString())
        etAnoNascimento.setText("")
        zerarResultado()
        tvMensagem.text = ""
        etAnoNascimento.requestFocus()
    }

    private fun calcular() {

        if (etAnoAtual.text.isEmpty() || etAnoNascimento.text.isEmpty()) {
            zerarResultado()
            mostrar(R.string.msg_preencha_campos, R.color.status_erro)
            return // Para a execução do código aqui
        }

        val anoAtual = etAnoAtual.text.toString().toInt()
        val anoNascimento = etAnoNascimento.text.toString().toInt()

        if (anoAtual < 1000 || anoNascimento < 1000) {
            zerarResultado()
            mostrar(R.string.idade_erro_invalido, R.color.status_erro)
            return
        }

        if (anoNascimento > anoAtual) {
            zerarResultado()
            mostrar(R.string.idade_erro_futuro, R.color.status_erro)
            return
        }

        val idadeAnos = anoAtual - anoNascimento
        val idadeMeses = idadeAnos * 12
        val idadeDias = idadeAnos * 365

        animarValor(tvIdadeAnos, idadeAnos, null)
        animarValor(tvIdadeMeses, idadeMeses, R.string.formato_meses)
        animarValor(tvIdadeDias, idadeDias, R.string.formato_dias)

        tvMensagem.text = ""
    }

    private fun zerarResultado() {
        tvIdadeAnos.setText(R.string.valor_vazio)
        tvIdadeMeses.setText(R.string.valor_vazio)
        tvIdadeDias.setText(R.string.valor_vazio)
    }

    private fun mostrar(texto: Int, cor: Int) {
        tvMensagem.setText(texto)
        tvMensagem.setTextColor(ContextCompat.getColor(this, cor))
    }

    /** Faz o número subir de 0 até o valor final, só para deixar o resultado mais vivo. */
    private fun animarValor(alvo: TextView, valorFinal: Int, formato: Int?) {
        ValueAnimator.ofInt(0, valorFinal).apply {
            duration = 600
            interpolator = DecelerateInterpolator()
            addUpdateListener { animacao ->
                val valor = animacao.animatedValue as Int
                alvo.text = if (formato == null) valor.toString() else getString(formato, valor)
            }
            start()
        }
    }
}
