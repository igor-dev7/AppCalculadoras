package com.example.appidade

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import kotlin.math.sin
import kotlin.random.Random

/**
 * Chuva de confete desenhada no próprio Canvas, sem biblioteca externa.
 * Cada papelzinho cai com velocidade própria, gira e balança para os lados.
 */
class ConfeteView @JvmOverloads constructor(
    context: Context,
    atributos: AttributeSet? = null
) : View(context, atributos) {

    private class Papel(
        val x: Float,
        var y: Float,
        val largura: Float,
        val altura: Float,
        val velocidade: Float,
        val cor: Int,
        val giroInicial: Float,
        val velocidadeGiro: Float,
        val amplitude: Float,
        val fase: Float
    )

    private val papeis = ArrayList<Papel>()
    private val pincel = Paint(Paint.ANTI_ALIAS_FLAG)
    private val retangulo = RectF()
    private var tempoAnterior = 0L
    private var tempoTotal = 0f

    private val cores by lazy {
        intArrayOf(
            ContextCompat.getColor(context, R.color.icone_aco),
            ContextCompat.getColor(context, R.color.icone_verde),
            ContextCompat.getColor(context, R.color.icone_areia),
            ContextCompat.getColor(context, R.color.status_ok),
            ContextCompat.getColor(context, R.color.branco)
        )
    }

    /** Solta o confete do topo da tela. */
    fun soltar(quantidade: Int = 90) {
        val densidade = resources.displayMetrics.density
        val largura = if (width > 0) width else resources.displayMetrics.widthPixels
        val altura = if (height > 0) height else resources.displayMetrics.heightPixels

        papeis.clear()
        repeat(quantidade) {
            papeis.add(
                Papel(
                    x = Random.nextFloat() * largura,
                    y = -Random.nextFloat() * altura * 0.7f - 20f,
                    largura = (5f + Random.nextFloat() * 5f) * densidade,
                    altura = (8f + Random.nextFloat() * 7f) * densidade,
                    velocidade = (150f + Random.nextFloat() * 260f) * densidade,
                    cor = cores[Random.nextInt(cores.size)],
                    giroInicial = Random.nextFloat() * 360f,
                    velocidadeGiro = -240f + Random.nextFloat() * 480f,
                    amplitude = (8f + Random.nextFloat() * 24f) * densidade,
                    fase = Random.nextFloat() * 6.28f
                )
            )
        }
        tempoAnterior = 0L
        tempoTotal = 0f
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (papeis.isEmpty()) return

        val agora = System.nanoTime()
        val decorrido = if (tempoAnterior == 0L) 0f else (agora - tempoAnterior) / 1_000_000_000f
        tempoAnterior = agora
        tempoTotal += decorrido

        var aindaNaTela = 0

        for (papel in papeis) {
            papel.y += papel.velocidade * decorrido
            if (papel.y - papel.altura < height) {
                aindaNaTela++
            }

            val balanco = sin(tempoTotal * 2.2f + papel.fase) * papel.amplitude
            val centroX = papel.x + balanco

            pincel.color = papel.cor
            canvas.save()
            canvas.rotate(papel.giroInicial + papel.velocidadeGiro * tempoTotal, centroX, papel.y)
            retangulo.set(
                centroX - papel.largura / 2,
                papel.y - papel.altura / 2,
                centroX + papel.largura / 2,
                papel.y + papel.altura / 2
            )
            canvas.drawRoundRect(retangulo, 3f, 3f, pincel)
            canvas.restore()
        }

        if (aindaNaTela > 0) {
            postInvalidateOnAnimation()
        } else {
            papeis.clear() // acabou a festa
        }
    }
}
