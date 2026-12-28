package com.mwi.pocketsignal

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val ekran = LinearLayout(this)
        ekran.orientation = LinearLayout.VERTICAL
        ekran.gravity = Gravity.CENTER
        ekran.setPadding(24, 30, 24, 30)
        ekran.setBackgroundColor(Color.rgb(10, 10, 10))

        fun dodajTekst(tresc: String, rozmiar: Float, kolor: Int) {
            val tekst = TextView(this)
            tekst.text = tresc
            tekst.textSize = rozmiar
            tekst.setTextColor(kolor)
            tekst.gravity = Gravity.CENTER
            tekst.setPadding(8, 15, 8, 15)
            ekran.addView(tekst)
        }

        val zloto = Color.rgb(218, 180, 75)

        dodajTekst("♛", 65f, zloto)
        dodajTekst("MWI", 38f, zloto)
        dodajTekst("POCKET SIGNAL AI 2027", 20f, Color.WHITE)
        dodajTekst("SMART STRATEGY 2027", 16f, zloto)
        dodajTekst("PANEL GŁÓWNY", 22f, Color.WHITE)
        dodajTekst("Analiza rynku: oczekiwanie na dane", 16f, zloto)
        dodajTekst("RSI 14  |  EMA 9/21/50  |  MACD", 14f, Color.WHITE)
        dodajTekst("INTERWAŁY: S5 • S15 • S30 • M1 • M5", 14f, zloto)
        dodajTekst("SYGNAŁ: BRAK", 22f, Color.WHITE)
        dodajTekst("Aplikacja MWI – wersja 1.0", 13f, Color.GRAY)

        setContentView(ekran)
    }
}
