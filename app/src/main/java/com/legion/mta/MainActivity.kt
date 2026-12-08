
package com.legion.mta

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val red = Color.rgb(235, 25, 45)
    private val dark = Color.rgb(13, 13, 17)
    private val panel = Color.rgb(28, 28, 35)
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(16, 20, 16, 12)
        root.setBackgroundColor(dark)

        val header = TextView(this)
        header.text = "LEGION\nMTA MOBILE"
        header.textSize = 27f
        header.setTextColor(red)
        header.setTypeface(null, Typeface.BOLD)
        header.gravity = Gravity.CENTER
        root.addView(header)

        val scroll = ScrollView(this)
        content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(0, 20, 0, 20)
        scroll.addView(content)

        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val nav = LinearLayout(this)
        nav.gravity = Gravity.CENTER

        val tabs = listOf(
            "Início", "Personagem", "Veículos",
            "Câmera", "Informações", "Ajustes"
        )

        tabs.forEach { tab ->
            val b = Button(this)
            b.text = tab
            b.textSize = 9f
            b.isAllCaps = false
            b.setOnClickListener { showTab(tab) }
            nav.addView(b, LinearLayout.LayoutParams(0, -2, 1f))
        }

        root.addView(nav)
        setContentView(root)
        showTab("Início")
    }

    private fun addCard(title: String, description: String) {
        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setPadding(16, 14, 16, 14)

        val bg = GradientDrawable()
        bg.setColor(panel)
        bg.cornerRadius = 18f
        box.background = bg

        val t = TextView(this)
        t.text = title
        t.textSize = 17f
        t.setTextColor(red)
        t.setTypeface(null, Typeface.BOLD)

        val d = TextView(this)
        d.text = description
        d.textSize = 13f
        d.setTextColor(Color.LTGRAY)

        box.addView(t)
        box.addView(d)

        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = 12
        content.addView(box, lp)
    }

    private fun showTab(tab: String) {
        content.removeAllViews()

        when (tab) {
            "Início" -> {
                addCard(
                    "BEM-VINDO",
                    "LEGION MTA MOBILE está funcionando."
                )
                addCard(
                    "STATUS",
                    "Painel auxiliar iniciado."
                )
            }

            "Personagem" -> {
                addCard(
                    "PERSONAGEM",
                    "Preferências de aparência e personalização permitidas pelo servidor."
                )
            }

            "Veículos" -> {
                addCard(
                    "VEÍCULOS",
                    "Organize suas preferências visuais de veículos."
                )
            }

            "Câmera" -> {
                addCard(
                    "CÂMERA",
                    "Informações sobre os modos de câmera autorizados."
                )
            }

            "Informações" -> {
                addCard(
                    "INFORMAÇÕES",
                    "LEGION MTA MOBILE - Versão 1.0"
                )
                addCard(
                    "COMPATIBILIDADE",
                    "Android 6.0 ou superior."
                )
            }

            "Ajustes" -> {
                addCard(
                    "CONFIGURAÇÕES",
                    "Preferências e aparência da interface."
                )
            }
        }
    }
}
