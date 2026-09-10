package com.example.appidade

import android.os.Bundle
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

/**
 * Média final da disciplina: média das duas notas e situação considerando as faltas.
 * Regra vinda do AppMediaFinal: aprovado com média >= 6 e no máximo 20 faltas.
 */
class MediaActivity : AppCompatActivity() {

    private lateinit var etNota1: EditText
    private lateinit var etNota2: EditText
    private lateinit var etFaltas: EditText
    private lateinit var tvNotaFinal: TextView
    private lateinit var tvSituacao: TextView
    private lateinit var btCalcular: MaterialButton
    private lateinit var btLimpar: MaterialButton
    private lateinit var btVoltar: ImageButton
    private lateinit var confete: ConfeteView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_media)

        etNota1 = findViewById(R.id.etNota1)
        etNota2 = findViewById(R.id.etNota2)
        etFaltas = findViewById(R.id.etFaltas)
        tvNotaFinal = findViewById(R.id.tvNotaFinal)
        tvSituacao = findViewById(R.id.tvSituacao)
        btCalcular = findViewById(R.id.btCalcular)
        btLimpar = findViewById(R.id.btLimpar)
        btVoltar = findViewById(R.id.btVoltar)
        confete = findViewById(R.id.confete)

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
        etNota1.setText("")
        etNota2.setText("")
        etFaltas.setText("")
        tvNotaFinal.setText(R.string.valor_vazio)
        tvSituacao.text = ""
        etNota1.requestFocus()
    }

    private fun calcular() {

        if (etNota1.text.isEmpty() || etNota2.text.isEmpty() || etFaltas.text.isEmpty()) {
            tvNotaFinal.setText(R.string.valor_vazio)
            mostrar(R.string.msg_preencha_campos, R.color.status_erro)
            return // Para a execução do código aqui
        }

        val nota1 = etNota1.text.toString().toDouble()
        val nota2 = etNota2.text.toString().toDouble()
        val faltas = etFaltas.text.toString().toInt()

        val notaFinal = (nota1 + nota2) / 2

        val situacao: Int
        val cor: Int

        if (notaFinal >= 6 && faltas <= 20) {
            situacao = R.string.media_aprovado
            cor = R.color.status_ok
            confete.soltar() // comemora a aprovação
        } else if (notaFinal >= 6 && faltas > 20) {
            situacao = R.string.media_reprovado_frequencia
            cor = R.color.status_erro
        } else if (notaFinal < 6 && faltas <= 20) {
            situacao = R.string.media_reprovado_nota
            cor = R.color.status_erro
        } else {
            situacao = R.string.media_reprovado_ambos
            cor = R.color.status_erro
        }

        tvNotaFinal.text = getString(R.string.formato_nota_final, notaFinal)
        mostrar(situacao, cor)
    }

    private fun mostrar(texto: Int, cor: Int) {
        tvSituacao.setText(texto)
        tvSituacao.setTextColor(ContextCompat.getColor(this, cor))
    }
}
