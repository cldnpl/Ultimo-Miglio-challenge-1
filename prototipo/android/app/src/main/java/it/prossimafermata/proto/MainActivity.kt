package it.prossimafermata.proto

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import it.prossimafermata.proto.ui.App
import it.prossimafermata.proto.ui.TemaProssimaFermata

class MainActivity : ComponentActivity() {
    private val vm: ProtoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        // Light screens with dark system icons, even when the phone is in dark mode.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
        )
        super.onCreate(savedInstanceState)
        LiveUpdate.preparaCanale(this)
        if (savedInstanceState == null) eseguiExtra(intent)
        setContent { TemaProssimaFermata { App(vm) } }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        eseguiExtra(intent)
    }

    /**
     * Launch extras for demos and checks from the terminal (README.md), for example
     * `adb shell am start -n it.prossimafermata.proto/.MainActivity --ez avvia true`.
     */
    private fun eseguiExtra(intent: Intent) {
        val e = intent.extras ?: return
        if (e.getBoolean("ricomincia")) vm.ricomincia()
        if (e.containsKey("passo")) vm.vaiAlPasso(e.getInt("passo"))
        if (e.getBoolean("avvia")) vm.avvisami(true)
        if (e.getBoolean("ferma")) vm.avvisami(false)
        if (e.getBoolean("avanza")) vm.passoSuccessivo()
        val dopo = e.getInt("avanzaDopo", 0)
        if (dopo > 0) Handler(Looper.getMainLooper()).postDelayed({ vm.passoSuccessivo() }, dopo * 1000L)
        when (e.getString("schermata")) {
            "chat" -> vm.schermata = Schermata.CHAT
            "cura" -> vm.schermata = Schermata.CURA
        }
        if (e.getBoolean("intanto")) {
            vm.schermata = Schermata.CURA
            vm.intantoAperto = true
        }
        if (e.getBoolean("dettagli")) {
            vm.schermata = Schermata.CURA
            vm.dettagliAperti = true
        }
        e.getString("domanda")?.let {
            vm.schermata = Schermata.CHAT
            vm.chiedi(it)
        }
    }
}
