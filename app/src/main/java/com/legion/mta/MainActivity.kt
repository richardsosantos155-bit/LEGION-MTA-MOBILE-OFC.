
package com.legion.mta

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val red = Color.rgb(235, 25, 50)
    private val bg = Color.rgb(10, 10, 14)
    private val panel = Color.rgb(25, 25, 32)
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        home()
    }

    private fun shape(color: Int, radius: Float = 20f) =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
        }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) setTypeface(null, Typeface.BOLD)
        setPadding(8, 8, 8, 8)
    }

    private fun button(value: String, action: () -> Unit) =
        Button(this).apply {
            text = value
            isAllCaps = false
            setTextColor(Color.WHITE)
            backgroundTintList =
                android.content.res.ColorStateList.valueOf(red)
            setOnClickListener { action() }
        }

    private fun root(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 12)
            setBackgroundColor(bg)
        }
    }

    private fun card(title: String, description: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 12, 14, 12)
            background = shape(panel)
        }

        box.addView(text(title, 17f, red, true))
        box.addView(text(description, 13f, Color.LTGRAY))

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 12
        content.addView(box, params)
    }

    private fun actionCard(
        title: String,
        description: String,
        action: () -> Unit
    ) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 10, 12, 10)
            background = shape(panel)
        }

        box.addView(text(title, 17f, Color.WHITE, true))
        box.addView(text(description, 12f, Color.LTGRAY))
        box.addView(button("ABRIR", action))

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 10
        content.addView(box, params)
    }

    private fun page(title: String) {
        val layout = root()

        val header = text("LEGION", 28f, red, true)
        header.gravity = Gravity.CENTER
        layout.addView(header)

        layout.addView(text(title, 20f, Color.WHITE, true))

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        scroll.addView(content)
        layout.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        layout.addView(button("VOLTAR") { home() })
        setContentView(layout)
    }

    private fun home() {
        page("PAINEL PRINCIPAL")

        card(
            "LEGION MTA MOBILE",
            "Central mobile de personalização e informações."
        )

        card(
            "STATUS",
            "Aplicativo iniciado."
        )

        actionCard("PERSONAGEM", "Preferências de aparência") {
            character()
        }

        actionCard("VEÍCULOS", "Personalização visual") {
            vehicles()
        }

        actionCard("CÂMERA", "Configurações de câmera autorizadas") {
            camera()
        }

        actionCard("JOGADORES", "Lista fornecida pelo servidor") {
            players()
        }

        actionCard("ALERTAS", "Notificações autorizadas") {
            alerts()
        }

        actionCard("MODO VOO", "Disponível em servidores autorizados") {
            flight()
        }

        actionCard("OTIMIZAÇÃO", "Limpeza do cache do aplicativo") {
            optimization()
        }

        actionCard("CONFIGURAÇÕES", "Personalize o LEGION") {
            settings()
        }
    }

    private fun character() {
        page("PERSONAGEM")
        card(
            "PERSONALIZAÇÃO",
            "Preferências de aparência disponibilizadas pelo servidor."
        )
    }

    private fun vehicles() {
        page("VEÍCULOS")
        card(
            "VEÍCULOS",
            "Preferências visuais e informações do veículo."
        )
    }

    private fun camera() {
        page("CÂMERA")
        card(
            "CÂMERA",
            "Configurações permitidas pelo servidor."
        )
    }

    private fun players() {
        page("JOGADORES")
        card(
            "LISTA DE JOGADORES",
            "Aguardando conexão com o recurso autorizado do servidor MTA."
        )
    }

    private fun alerts() {
        page("ALERTAS")
        card(
            "NOTIFICAÇÕES",
            "Avisos enviados pelo servidor."
        )
    }

    private fun flight() {
        page("MODO VOO")
        card(
            "MODO VOO",
            "Este recurso depende de autorização e implementação no servidor."
        )
    }

    private fun optimization() {
        page("OTIMIZAÇÃO")

        card(
            "LIMPEZA",
            "Apague arquivos temporários do próprio LEGION."
        )

        content.addView(button("LIMPAR CACHE") {
            val sucesso = cacheDir.listFiles()?.all {
                it.deleteRecursively()
            } ?: true

            Toast.makeText(
                this,
                if (sucesso) "Cache limpo!" else "Não foi possível limpar.",
                Toast.LENGTH_SHORT
            ).show()
        })
    }

    private fun settings() {
        page("CONFIGURAÇÕES")

        card("VERSÃO", "LEGION MOBILE 3.0")
        card("TEMA", "Preto e vermelho neon")
        card("DISPOSITIVO", "Interface Android")
        card(
            "INTEGRAÇÃO",
            "A conexão com o MTA depende de um recurso autorizado no servidor."
        )
    }
}
