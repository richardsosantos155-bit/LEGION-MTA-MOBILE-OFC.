
package com.legion.mta

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val red = Color.rgb(245, 25, 48)
    private val dark = Color.rgb(12, 12, 16)
    private val card = Color.rgb(27, 27, 34)
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun makeText(
        value: String,
        size: Float,
        color: Int
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        setPadding(8, 8, 8, 8)
    }

    private fun makeButton(
        value: String,
        action: () -> Unit
    ) = Button(this).apply {
        text = value
        isAllCaps = false
        setTextColor(Color.WHITE)
        setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(red)
        )
        setOnClickListener { action() }
    }

    private fun makeRoot(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 18, 16, 12)
            setBackgroundColor(dark)
        }
    }

    private fun addCard(title: String, description: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 12, 14, 12)

            background = GradientDrawable().apply {
                setColor(card)
                cornerRadius = 22f
            }
        }

        val heading = makeText(title, 18f, red)
        heading.setTypeface(null, Typeface.BOLD)

        box.addView(heading)
        box.addView(makeText(description, 13f, Color.LTGRAY))

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 12
        content.addView(box, params)
    }

    private fun addAction(
        title: String,
        description: String,
        action: () -> Unit
    ) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 8, 12, 8)

            background = GradientDrawable().apply {
                setColor(card)
                cornerRadius = 18f
            }
        }

        box.addView(makeText(title, 17f, red))
        box.addView(makeText(description, 12f, Color.LTGRAY))
        box.addView(makeButton("ABRIR", action))

        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 10
        content.addView(box, params)
    }

    private fun showPage(title: String) {
        val root = makeRoot()

        val header = makeText("LEGION", 28f, red)
        header.gravity = Gravity.CENTER
        header.setTypeface(null, Typeface.BOLD)
        root.addView(header)

        root.addView(makeText(title, 20f, Color.WHITE))

        val scroll = ScrollView(this)

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        root.addView(makeButton("VOLTAR AO INÍCIO") {
            showHome()
        })

        setContentView(root)
    }

    private fun showHome() {
        showPage("PAINEL PRINCIPAL")

        addCard(
            "BEM-VINDO AO LEGION",
            "Painel auxiliar para MTA Mobile."
        )

        addCard(
            "STATUS",
            "Aplicativo iniciado corretamente."
        )

        addAction("PERSONAGEM", "Preferências visuais") {
            showCharacter()
        }

        addAction("VEÍCULOS", "Preferências de veículos") {
            showVehicles()
        }

        addAction("CÂMERA", "Modos autorizados") {
            showCamera()
        }

        addAction("JOGADORES", "Informações do servidor") {
            showPlayers()
        }

        addAction("ALERTAS", "Notificações e sons") {
            showAlerts()
        }

        addAction("MODO VOO", "Recurso autorizado pelo servidor") {
            showFlight()
        }

        addAction("OTIMIZAÇÃO", "Monitoramento do celular") {
            showOptimization()
        }

        addAction("CONFIGURAÇÕES", "Personalize o aplicativo") {
            showSettings()
        }
    }

    private fun showCharacter() {
        showPage("PERSONAGEM")
        addCard(
            "PERSONALIZAÇÃO",
            "Preferências de aparência permitidas pelo servidor."
        )
    }

    private fun showVehicles() {
        showPage("VEÍCULOS")
        addCard(
            "PREFERÊNCIAS",
            "Organize suas preferências visuais de veículos."
        )
    }

    private fun showCamera() {
        showPage("CÂMERA")
        addCard(
            "MODOS DE CÂMERA",
            "Configurações disponíveis conforme as permissões do servidor."
        )
    }

    private fun showPlayers() {
        showPage("JOGADORES")
        addCard(
            "LISTA DE JOGADORES",
            "Aguardando integração com o recurso autorizado do servidor MTA."
        )
    }

    private fun showAlerts() {
        showPage("ALERTAS")
        addCard(
            "NOTIFICAÇÕES",
            "Avisos disponibilizados oficialmente pelo servidor."
        )
    }

    private fun showFlight() {
        showPage("MODO VOO")
        addCard(
            "CONTROLE DE VOO",
            "Disponível somente quando autorizado pelo servidor."
        )
    }

    private fun showOptimization() {
        showPage("OTIMIZAÇÃO")

        addCard(
            "ARMAZENAMENTO",
            "Espaço ocupado pelo aplicativo."
        )

        val button = makeButton("LIMPAR CACHE DO LEGION") {
            try {
                cacheDir.listFiles()?.forEach { it.deleteRecursively() }
                Toast.makeText(
                    this,
                    "Cache do LEGION limpo!",
                    Toast.LENGTH_SHORT
                ).show()
            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "Não foi possível limpar o cache.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        content.addView(button)
    }

    private fun showSettings() {
        showPage("CONFIGURAÇÕES")

        addCard(
            "VERSÃO",
            "LEGION 2.0"
        )

        addCard(
            "DISPOSITIVO",
            "Interface preparada para Android."
        )

        addCard(
            "INFORMAÇÃO",
            "A integração com o MTA depende de um recurso autorizado no servidor."
        )
    }
}
