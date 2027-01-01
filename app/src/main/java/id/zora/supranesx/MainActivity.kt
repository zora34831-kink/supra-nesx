package id.zora.supranesx

import android.app.Activity
import android.os.Bundle
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.*

class MainActivity : Activity() {
    private val paper = Color.rgb(248,245,232)
    private val ink = Color.rgb(23,23,23)
    private val yellow = Color.rgb(244,211,79)
    private val blue = Color.rgb(168,201,255)
    private val pink = Color.rgb(255,158,181)
    private lateinit var root: LinearLayout
    private lateinit var body: LinearLayout
    private lateinit var prefs: android.content.SharedPreferences
    private var user = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = paper
        window.navigationBarColor = paper
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        prefs = getSharedPreferences("supra_nesx", Context.MODE_PRIVATE)
        user = prefs.getString("user", "") ?: ""
        if (user.isBlank()) showLogin() else showApp("HOME")
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun bg(color: Int, stroke: Boolean = true): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = dp(2).toFloat(); if (stroke) setStroke(dp(3), ink) }

    private fun text(value: String, size: Float, bold: Boolean = true, color: Int = ink): TextView =
        TextView(this).apply { text = value; textSize = size; setTextColor(color); typeface = if (bold) Typeface.create("sans-serif-black", Typeface.NORMAL) else Typeface.create("sans-serif", Typeface.NORMAL) }

    private fun column(pad: Int = 18): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(pad), dp(pad), dp(pad), dp(pad))
        setBackgroundColor(paper)
    }

    private fun panel(title: String, color: Int = Color.WHITE): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(15), dp(15), dp(15))
            background = bg(color)
            elevation = dp(4).toFloat()
        }
        val heading = text(title, 17f)
        box.addView(heading)
        val lp = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(17) }
        box.layoutParams = lp
        return box
    }

    private fun button(label: String, color: Int = yellow, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            textSize = 12f
            setTextColor(ink)
            typeface = Typeface.create("sans-serif-black", Typeface.NORMAL)
            background = bg(color)
            setPadding(dp(12), dp(8), dp(12), dp(8))
            setOnClickListener { action() }
        }

    private fun showLogin() {
        root = column(20)
        val wrap = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; layoutParams = LinearLayout.LayoutParams(-1, -1) }
        val logo = text("SUPRA\nNESX", 43f).apply { setPadding(dp(12), dp(12), dp(12), dp(12)); background = bg(yellow); rotation = -2f }
        wrap.addView(logo)
        wrap.addView(text("YOUR SPACE. YOUR CONTROL.", 10f).apply { letterSpacing = .18f; setPadding(0, dp(20), 0, dp(20)) })
        val card = panel("MASUK")
        val name = EditText(this).apply { hint = "Username"; textSize = 15f; singleLine = true; setPadding(dp(12), dp(12), dp(12), dp(12)); background = bg(Color.WHITE) }
        val pass = EditText(this).apply { hint = "Password"; textSize = 15f; singleLine = true; inputType = 129; setPadding(dp(12), dp(12), dp(12), dp(12)); background = bg(Color.WHITE) }
        card.addView(name, LinearLayout.LayoutParams(-1, dp(52)).apply { bottomMargin = dp(10) })
        card.addView(pass, LinearLayout.LayoutParams(-1, dp(52)).apply { bottomMargin = dp(14) })
        card.addView(button("MASUK →") {
            val n = name.text.toString().trim()
            if (n.isEmpty() || pass.text.isNullOrEmpty()) Toast.makeText(this, "Isi username dan password.", Toast.LENGTH_SHORT).show()
            else { user = n; prefs.edit().putString("user", n).apply(); showApp("HOME") }
        }, LinearLayout.LayoutParams(-1, dp(52)))
        card.addView(text("Login saat ini tersimpan secara lokal di perangkat.", 11f, false).apply { setPadding(0, dp(12), 0, 0) })
        wrap.addView(card, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(25) })
        root.addView(wrap)
        setContentView(root)
    }

    private fun showApp(page: String) {
        root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(paper) }
        val scroll = ScrollView(this)
        body = column(18)
        val header = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val logo = text("SUPRA NESX", 27f)
        header.addView(logo, LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(text("BETA 1.0.1", 10f).apply { background = bg(pink); setPadding(dp(8), dp(7), dp(8), dp(7)) })
        body.addView(header)
        body.addView(text("CONTROL CENTER", 10f).apply { letterSpacing = .18f; setPadding(0, dp(5), 0, dp(12)) })
        when(page) {
            "HOME" -> homePage()
            "ALAT" -> placeholderPage("ALAT / UTILITIES", "Area alat siap dikembangkan untuk fitur berikutnya.")
            "TOOLS" -> placeholderPage("TOOLS", "Kumpulan tools SUPRA NESX.")
            else -> profilePage()
        }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val nav = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; setPadding(dp(7), dp(8), dp(7), dp(8)); background = bg(Color.WHITE) }
        listOf("HOME", "ALAT", "TOOLS", "PROFIL").forEach { item ->
            val b = Button(this).apply {
                text = item
                textSize = 10f
                setTextColor(ink)
                typeface = Typeface.DEFAULT_BOLD
                background = bg(if (item == page) yellow else Color.WHITE)
                setOnClickListener { showApp(item) }
            }
            nav.addView(b, LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginStart = dp(3); marginEnd = dp(3) })
        }
        root.addView(nav)
        setContentView(root)
    }

    private fun homePage() {
        val hero = panel("FEATURED", blue)
        hero.addView(text("SUPRA NESX", 29f).apply { setPadding(0, dp(20), 0, dp(8)) })
        hero.addView(text("YOUR SPACE. YOUR CONTROL.", 11f, false))
        hero.addView(text("FEATURED CONTENT", 10f).apply { setPadding(0, dp(24), 0, dp(3)) })
        body.addView(hero)
        val status = panel("DEVICE STATUS")
        status.addView(text("HALO, ${user.uppercase()}", 14f).apply { setPadding(0, dp(10), 0, dp(12)) })
        val stats = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val battery = TextView(this).apply { text = "BATTERY\nChecking…"; textSize = 13f; setTextColor(ink); typeface = Typeface.DEFAULT_BOLD; background = bg(yellow); setPadding(dp(12), dp(14), dp(12), dp(14)) }
        stats.addView(battery, LinearLayout.LayoutParams(0, -2, 1f).apply { marginEnd = dp(6) })
        stats.addView(TextView(this).apply { text = "CPU STATUS\nN/A"; textSize = 13f; setTextColor(ink); typeface = Typeface.DEFAULT_BOLD; background = bg(pink); setPadding(dp(12), dp(14), dp(12), dp(14)) }, LinearLayout.LayoutParams(0, -2, 1f).apply { marginStart = dp(6) })
        status.addView(stats)
        try {
            val bm = getSystemService(BATTERY_SERVICE) as android.os.BatteryManager
            battery.text = "BATTERY\n${bm.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY)}%"
        } catch (_: Exception) {}
        status.addView(text("Informasi CPU tidak tersedia melalui antarmuka aplikasi standar.", 10f, false).apply { setPadding(0, dp(10), 0, 0) })
        body.addView(status)
        val news = panel("UPDATE & NEWS")
        news.addView(text("SUPRA NESX IS READY", 14f).apply { setPadding(0, dp(12), 0, dp(5)) })
        news.addView(text("Ruang utama sudah aktif. Jelajahi menu melalui navigasi bawah.", 12f, false))
        body.addView(news)
    }

    private fun placeholderPage(title: String, detail: String) {
        val p = panel(title, blue)
        p.addView(text(detail, 13f, false).apply { setPadding(0, dp(15), 0, dp(5)) })
        body.addView(p)
    }

    private fun profilePage() {
        val p = panel("PROFIL", pink)
        p.addView(text(user.uppercase(), 23f).apply { setPadding(0, dp(18), 0, dp(18)) })
        p.addView(button("KELUAR", yellow) { prefs.edit().remove("user").apply(); user = ""; showLogin() })
        body.addView(p)
    }
}
