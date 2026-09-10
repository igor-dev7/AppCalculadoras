package com.example.appidade

import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator

/**
 * Animação de entrada das telas: cada elemento sobe um pouco e aparece,
 * um depois do outro, para a tela não surgir de uma vez só.
 */
object Animacoes {

    private const val DESLOCAMENTO_DP = 18f
    private const val PASSO_MS = 70L
    private const val DURACAO_MS = 380L

    /** Anima os filhos do container na ordem em que estão na tela, mais os extras (botões). */
    fun entrada(container: ViewGroup, vararg extras: View) {
        val alvos = ArrayList<View>()
        for (i in 0 until container.childCount) {
            alvos.add(container.getChildAt(i))
        }
        alvos.addAll(extras)

        val deslocamento = DESLOCAMENTO_DP * container.resources.displayMetrics.density

        alvos.forEachIndexed { posicao, view ->
            view.alpha = 0f
            view.translationY = deslocamento
            view.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(posicao * PASSO_MS)
                .setDuration(DURACAO_MS)
                .setInterpolator(DecelerateInterpolator())
                .start()
        }
    }
}
