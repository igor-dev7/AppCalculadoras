package com.example.appidade

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat

/** Tela de abertura: mostra a logo por 2 segundos e segue para o login. */
class SplashActivity : AppCompatActivity() {

    private val aguardar = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        animarLogo(findViewById(R.id.ivLogo))
        animarLogo(findViewById(R.id.tvAssinatura))
        desenharLogo(findViewById(R.id.ivLogo))

        aguardar.postDelayed({ abrirLogin() }, DURACAO_MS)
    }

    private fun animarLogo(view: View) {
        view.alpha = 0f
        view.scaleX = 0.92f
        view.scaleY = 0.92f
        view.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(700)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    /** A marca aparece peça por peça, da esquerda para a direita. */
    private fun desenharLogo(logo: ImageView) {
        val animada = AnimatedVectorDrawableCompat.create(this, R.drawable.logo_fatec_anim)
        logo.setImageDrawable(animada)
        animada?.start()
    }

    private fun abrirLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish() // tira a splash da pilha: o botão voltar não retorna para ela
    }

    override fun onDestroy() {
        super.onDestroy()
        aguardar.removeCallbacksAndMessages(null)
    }

    companion object {
        private const val DURACAO_MS = 2000L
    }
}
