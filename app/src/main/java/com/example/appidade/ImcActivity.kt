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

/** Calcula o IMC (peso / altura²) e classifica pela tabela da OMS. */
class ImcActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var tvImc: TextView
    private lateinit var tvClassificacao: TextView
    private lateinit var btCalcular: MaterialButton
    private lateinit var btLimpar: MaterialButton
    private lateinit var btVoltar: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_imc)

        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        tvImc = findViewById(R.id.tvImc)
        tvClassificacao = findViewById(R.id.tvClassificacao)
        btCalcular = findViewById(R.id.btCalcular)
        btLimpar = findViewById(R.id.btLimpar)
        btVoltar = findViewById(R.id.btVoltar)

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
        etPeso.setText("")
        etAltura.setText("")
        tvImc.setText(R.string.valor_vazio)
        tvClassificacao.text = ""
        etPeso.requestFocus()
    }

    private fun calcular() {

        if (etPeso.text.isEmpty() || etAltura.text.isEmpty()) {
            tvImc.setText(R.string.valor_vazio)
            mostrar(R.string.msg_preencha_campos, R.color.status_erro)
            return // Para a execução do código aqui
        }

        val peso = etPeso.text.toString().toDouble()
        val altura = etAltura.text.toString().toDouble()

        if (peso <= 0 || altura <= 0) {
            tvImc.setText(R.string.valor_vazio)
            mostrar(R.string.imc_erro_valores, R.color.status_erro)
            return
        }

        val imc = peso / (altura * altura)

        val classificacao: Int
        val cor: Int

        if (imc < 18.5) {
            classificacao = R.string.imc_magreza
            cor = R.color.status_alerta
        } else if (imc < 25) {
            classificacao = R.string.imc_normal
            cor = R.color.status_ok
        } else if (imc < 30) {
            classificacao = R.string.imc_sobrepeso
            cor = R.color.status_alerta
        } else if (imc < 35) {
            classificacao = R.string.imc_obesidade_1
            cor = R.color.status_erro
        } else if (imc < 40) {
            classificacao = R.string.imc_obesidade_2
            cor = R.color.status_erro
        } else {
            classificacao = R.string.imc_obesidade_3
            cor = R.color.status_erro
        }

        tvImc.text = getString(R.string.formato_imc, imc)
        mostrar(classificacao, cor)
    }

    private fun mostrar(texto: Int, cor: Int) {
        tvClassificacao.setText(texto)
        tvClassificacao.setTextColor(ContextCompat.getColor(this, cor))
    }
}
