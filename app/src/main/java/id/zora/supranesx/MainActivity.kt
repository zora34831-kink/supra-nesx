package id.zora.supranesx

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.*
import java.util.Locale

class MainActivity : Activity() {
    private val bg = Color.rgb(246, 247, 249)
    private val ink = Color.rgb(18, 25, 38)
    private val muted = Color.rgb(112, 122, 139)
    private val blue = Color.rgb(45, 105, 232)
    private val paleBlue = Color.rgb(230, 238, 255)
    private val line = Color.rgb(225, 229, 236)
    private var toolTab = 0
    private var page = "HOME"
    private val handler = Handler(Looper.getMainLooper())
    private var splashFinished = false

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun rounded(color: Int, radius: Int = 18, stroke: Int = Color.TRANSPARENT): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            if (stroke != Color.TRANSPARENT) setStroke(dp(1), stroke)
        }

    private fun label(value: String, size: Float, color: Int = ink, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            typeface = Typeface.create(if (bold) "sans-serif" else "sans-serif-medium", if (bold) Typeface.BOLD else Typeface.NORMAL)
            includeFontPadding = false
            gravity = Gravity.CENTER_VERTICAL
        }

    private fun button(value: String, primary: Boolean = true, action: () -> Unit): TextView =
        TextView(this).apply {
            text = value
            textSize = 13f
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            gravity = Gravity.CENTER
            setTextColor(if (primary) Color.WHITE else ink)
            background = rounded(if (primary) blue else Color.WHITE, 14, if (primary) blue else line)
            setPadding(dp(17), dp(14), dp(17), dp(14))
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }

    private fun card(color: Int = Color.WHITE, radius: Int = 20): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = rounded(color, radius, if (color == Color.WHITE) line else Color.TRANSPARENT)
        }

    private fun gap(height: Int) = View(this).apply { layoutParams = LinearLayout.LayoutParams(1, dp(height)) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = Color.WHITE
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        showSplash()
    }

    private fun finishSplash() {
        if (splashFinished) return
        splashFinished = true
        landing()
    }

    private fun showSplash() {
        val root = FrameLayout(this).apply { setBackgroundColor(ink) }
        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }
        val mark = FrameLayout(this).apply {
            background = rounded(blue, 28)
            elevation = dp(18).toFloat()
        }
        mark.addView(label("S", 58f, Color.WHITE, true).apply { gravity = Gravity.CENTER })
        brand.addView(mark, LinearLayout.LayoutParams(dp(112), dp(112)))
        brand.addView(label("SUPRA NESX", 28f, Color.WHITE, true).apply {
            gravity = Gravity.CENTER
            letterSpacing = .12f
            setPadding(0, dp(24), 0, dp(7))
        })
        brand.addView(label("MAKE YOUR DIGITAL SPACE", 10f, Color.rgb(164, 179, 204)).apply {
            gravity = Gravity.CENTER
            letterSpacing = .18f
        })
        root.addView(brand, FrameLayout.LayoutParams(-1, -1))
        val skip = TextView(this).apply {
            text = "SKIP  →"
            textSize = 12f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            background = rounded(0x33ffffff, 12, 0x55ffffff)
            setPadding(dp(18), dp(12), dp(18), dp(12))
            setOnClickListener { finishSplash() }
        }
        root.addView(skip, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.END).apply {
            topMargin = dp(24); marginEnd = dp(20)
        })

        // The video is loaded from app/src/main/res/raw/splash.mp4 when supplied.
        val videoId = resources.getIdentifier("splash", "raw", packageName)
        if (videoId != 0) {
            val video = VideoView(this)
            root.addView(video, 0, FrameLayout.LayoutParams(-1, -1))
            video.setVideoURI(Uri.parse("android.resource://$packageName/$videoId"))
            video.setOnPreparedListener { player ->
                player.isLooping = false
                player.setVolume(0f, 0f)
                video.start()
                brand.bringToFront()
                skip.bringToFront()
                brand.alpha = .0f
                brand.animate().alpha(1f).setDuration(550).start()
            }
            video.setOnCompletionListener { finishSplash() }
            video.setOnErrorListener { _, _, _ -> finishSplash(); true }
            handler.postDelayed({ finishSplash() }, 20_000)
        } else {
            // Keep the intro screen functional while the actual splash.mp4 asset is pending.
            mark.scaleX = .82f
            mark.scaleY = .82f
            mark.animate().scaleX(1f).scaleY(1f).setDuration(700).setInterpolator(DecelerateInterpolator()).start()
            handler.postDelayed({ finishSplash() }, 1800)
        }
        setContentView(root)
    }

    private fun landing() {
        page = "HOME"
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { isFillViewport = true; clipToPadding = false }
        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(26))
        }
        val top = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        val logo = FrameLayout(this).apply { background = rounded(blue, 12) }
        logo.addView(label("S", 20f, Color.WHITE, true).apply { gravity = Gravity.CENTER })
        top.addView(logo, LinearLayout.LayoutParams(dp(42), dp(42)))
        val name = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(11), 0, 0, 0)
            addView(label("SUPRA NESX", 16f, ink, true))
            addView(label("DIGITAL COMPANION", 9f, muted))
        }
        top.addView(name, LinearLayout.LayoutParams(0, -2, 1f))
        top.addView(label("v1.0.7", 10f, muted))
        body.addView(top)

        body.addView(gap(26))
        val hero = FrameLayout(this).apply {
            background = rounded(ink, 26)
            clipToOutline = true
            setPadding(dp(20), dp(22), dp(20), dp(20))
        }
        val art = HeroArt()
        hero.addView(art, FrameLayout.LayoutParams(dp(160), dp(170), Gravity.END or Gravity.CENTER_VERTICAL))
        val heroText = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        heroText.addView(label("A BETTER WAY\nTO GET THINGS\nDONE.", 27f, Color.WHITE, true))
        heroText.addView(label("Your tools. One space.", 11f, 0xffb9c5d8.toInt()).apply { setPadding(0, dp(13), 0, 0) })
        hero.addView(heroText, FrameLayout.LayoutParams(-1, -2, Gravity.START or Gravity.CENTER_VERTICAL).apply { rightMargin = dp(100) })
        body.addView(hero, LinearLayout.LayoutParams(-1, dp(232)))

        body.addView(gap(25))
        body.addView(sectionTitle("QUICK ACCESS", "Open a workspace"))
        body.addView(gap(12))
        val shortcuts = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf(Triple("01", "Downloader", "ALAT"), Triple("02", "Etalase", "TOOLS"), Triple("03", "Profil", "PROFIL")).forEachIndexed { i, item ->
            val tile = card()
            tile.addView(label(item.first, 10f, blue, true))
            tile.addView(label(item.second, 14f, ink, true).apply { setPadding(0, dp(13), 0, dp(4)) })
            tile.addView(label("OPEN  ↗", 9f, muted, true))
            tile.setOnClickListener { if (item.third == "TOOLS") { toolTab = 2; app("TOOLS") } else app(item.third) }
            shortcuts.addView(tile, LinearLayout.LayoutParams(0, dp(112), 1f).apply { marginEnd = if (i < 2) dp(9) else 0 })
        }
        body.addView(shortcuts)
        body.addView(gap(25))
        body.addView(sectionTitle("EXPLORE", "SUPRA NESX spaces"))
        body.addView(gap(12))
        val rows = listOf(
            Triple("Tools center", "Downloader, about, sales and promotions.", "TOOLS"),
            Triple("Utilities", "A focused collection of useful tools.", "ALAT"),
            Triple("Your profile", "Account and application preferences.", "PROFIL")
        )
        rows.forEach { item ->
            val row = card()
            row.orientation = LinearLayout.HORIZONTAL
            val txt = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            txt.addView(label(item.first, 14f, ink, true))
            txt.addView(label(item.second, 10f, muted).apply { setPadding(0, dp(5), 0, 0) })
            row.addView(txt, LinearLayout.LayoutParams(0, -2, 1f))
            row.addView(label("↗", 19f, blue, true))
            row.setOnClickListener { app(item.third) }
            body.addView(row, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        body.addView(gap(12))
        body.addView(label("SUPRA NESX  •  CREATED BY ZORADEV", 9f, muted).apply { gravity = Gravity.CENTER })
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(bottomNav("HOME"))
        setContentView(root)
    }

    private fun sectionTitle(kicker: String, title: String): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(label(kicker, 9f, blue, true).apply { letterSpacing = .12f })
            addView(label(title, 19f, ink, true).apply { setPadding(0, dp(5), 0, 0) })
        }

    private inner class HeroArt : View(this) {
        private val p = Paint(Paint.ANTI_ALIAS_FLAG)
        override fun onDraw(c: Canvas) {
            val w = width.toFloat(); val h = height.toFloat()
            p.color = 0xff315fd0.toInt()
            c.drawRoundRect(w * .15f, h * .08f, w * .92f, h * .88f, dp(24).toFloat(), dp(24).toFloat(), p)
            p.color = 0xff8eb4ff.toInt()
            c.drawCircle(w * .58f, h * .30f, w * .20f, p)
            p.color = 0xfff4c66b.toInt()
            c.drawRoundRect(w * .05f, h * .53f, w * .70f, h * .93f, dp(15).toFloat(), dp(15).toFloat(), p)
            p.color = 0xff18263d.toInt()
            c.drawRoundRect(w * .17f, h * .63f, w * .60f, h * .84f, dp(8).toFloat(), dp(8).toFloat(), p)
            p.color = Color.WHITE
            c.drawCircle(w * .38f, h * .735f, dp(7).toFloat(), p)
        }
    }

    private fun app(target: String) {
        page = target
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(bg) }
        val scroll = ScrollView(this).apply { clipToPadding = false }
        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))
        }
        val head = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        val title = when (target) {
            "ALAT" -> "Utilities"
            "TOOLS" -> "Tools center"
            "PROFIL" -> "Your profile"
            else -> "Welcome back"
        }
        val heading = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        heading.addView(label("SUPRA NESX", 10f, blue, true))
        heading.addView(label(title, 25f, ink, true).apply { setPadding(0, dp(4), 0, 0) })
        head.addView(heading, LinearLayout.LayoutParams(0, -2, 1f))
        head.addView(button("HOME", false) { landing() })
        body.addView(head)
        body.addView(gap(22))

        when (target) {
            "HOME" -> {
                val welcome = card(ink, 24)
                welcome.addView(label("YOUR SPACE", 10f, 0xff91b4ff.toInt(), true))
                welcome.addView(label("Keep it simple.\nKeep moving.", 25f, Color.WHITE, true).apply { setPadding(0, dp(10), 0, dp(8)) })
                welcome.addView(label("A clean place for your digital essentials.", 11f, 0xffc0cada.toInt()))
                body.addView(welcome)
                body.addView(gap(22))
                body.addView(sectionTitle("WORKSPACES", "Choose where to go"))
                body.addView(gap(12))
                listOf(Triple("ALAT", "Downloader and utilities", blue), Triple("TOOLS", "About, sales and promotions", 0xffe8efff.toInt()), Triple("PROFIL", "Account and preferences", 0xffffeee7.toInt())).forEach { item ->
                    val tile = card()
                    tile.orientation = LinearLayout.HORIZONTAL
                    val dot = View(this).apply { background = rounded(item.third, 10) }
                    tile.addView(dot, LinearLayout.LayoutParams(dp(7), dp(48)))
                    val texts = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        setPadding(dp(13), 0, 0, 0)
                        addView(label(item.first, 14f, ink, true))
                        addView(label(item.second, 10f, muted).apply { setPadding(0, dp(4), 0, 0) })
                    }
                    tile.addView(texts, LinearLayout.LayoutParams(0, -2, 1f))
                    tile.addView(label("→", 20f, blue, true))
                    tile.setOnClickListener { app(item.first) }
                    body.addView(tile, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) })
                }
            }
            "ALAT" -> {
                body.addView(sectionTitle("UTILITY", "Download center"))
                body.addView(gap(12))
                val panel = card()
                panel.addView(label("DOWNLOAD FILE", 11f, blue, true))
                panel.addView(label("Paste a direct file link to start a download.", 12f, muted).apply { setPadding(0, dp(8), 0, dp(16) })
                val input = EditText(this).apply {
                    hint = "https://example.com/file.zip"
                    textSize = 13f
                    singleLine = true
                    inputType = android.text.InputType.TYPE_TEXT_VARIATION_URI
                    setTextColor(ink)
                    setHintTextColor(muted)
                    background = rounded(bg, 12, line)
                    setPadding(dp(13), dp(13), dp(13), dp(13))
                }
                panel.addView(input, LinearLayout.LayoutParams(-1, dp(52)))
                panel.addView(button("START DOWNLOAD") {
                    val raw = input.text.toString().trim()
                    val uri = runCatching { Uri.parse(raw) }.getOrNull()
                    if (uri == null || (uri.scheme != "https" && uri.scheme != "http") || uri.host.isNullOrBlank()) {
                        Toast.makeText(this, "Masukkan tautan HTTP/HTTPS yang valid.", Toast.LENGTH_SHORT).show()
                    } else {
                        runCatching {
                            val request = DownloadManager.Request(uri)
                                .setTitle(uri.lastPathSegment?.takeIf { it.isNotBlank() } ?: "SUPRA NESX download")
                                .setDescription("Downloading with SUPRA NESX")
                                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                                .setAllowedOverMetered(true)
                                .setAllowedOverRoaming(false)
                            val manager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
                            manager.enqueue(request)
                            Toast.makeText(this, "Unduhan dimulai. Periksa notifikasi.", Toast.LENGTH_LONG).show()
                        }.onFailure {
                            Toast.makeText(this, "Tidak dapat memulai unduhan.", Toast.LENGTH_SHORT).show()
                        }
                    }
                }, LinearLayout.LayoutParams(-1, dp(50)).apply { topMargin = dp(13) })
                body.addView(panel)
                body.addView(gap(14))
                val note = card(paleBlue)
                note.addView(label("DOWNLOAD INFO", 10f, blue, true))
                note.addView(label("Unduhan dikelola oleh Android Download Manager. Gunakan tautan file langsung yang kamu percaya.", 11f, ink).apply { setPadding(0, dp(7), 0, 0) })
                body.addView(note)
            }
            "TOOLS" -> {
                body.addView(label("Swipe tabs or tap a category.", 11f, muted))
                body.addView(gap(12))
                val names = listOf("DOWNLOADER", "TENTANG", "JUALAN", "PROMOSI")
                val strip = HorizontalScrollView(this).apply { isHorizontalScrollBarEnabled = false; clipToPadding = false }
                val tabs = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                names.forEachIndexed { i, name ->
                    tabs.addView(button(name, i == toolTab) { toolTab = i; app("TOOLS") },
                        LinearLayout.LayoutParams(-2, dp(44)).apply { marginEnd = dp(8) })
                }
                strip.addView(tabs)
                body.addView(strip)
                body.addView(gap(12))
                body.addView(toolContent())
            }
            "PROFIL" -> {
                val profile = card(ink, 24)
                profile.addView(label("GUEST SESSION", 10f, 0xff91b4ff.toInt(), true))
                profile.addView(label("Welcome to\nSUPRA NESX.", 26f, Color.WHITE, true).apply { setPadding(0, dp(12), 0, dp(8)) })
                profile.addView(label("Online account sign-in will be connected in the next stage.", 11f, 0xffc0cada.toInt()))
                body.addView(profile)
                body.addView(gap(16))
                val info = card()
                info.addView(label("ACCOUNT STATUS", 10f, blue, true))
                info.addView(label("Guest · Not signed in", 14f, ink, true).apply { setPadding(0, dp(8), 0, dp(4)) })
                info.addView(label("No account data is stored by this preview.", 10f, muted))
                body.addView(info)
                body.addView(gap(12))
                val about = card()
                about.addView(label("APPLICATION", 10f, blue, true))
                about.addView(label("SUPRA NESX  •  1.0.7", 13f, ink, true).apply { setPadding(0, dp(8), 0, dp(4)) })
                about.addView(label("Created by ZORADEV", 10f, muted))
                body.addView(about)
            }
        }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(bottomNav(target))
        setContentView(root)
    }

    private fun toolContent(): LinearLayout {
        val content = card()
        when (toolTab) {
            0 -> {
                content.addView(label("DOWNLOAD CENTER", 17f, ink, true))
                content.addView(label("Paste a direct link and let Android handle the download.", 11f, muted).apply { setPadding(0, dp(8), 0, 0) })
                content.addView(button("OPEN DOWNLOADER") { app("ALAT") }, LinearLayout.LayoutParams(-1, dp(48)).apply { topMargin = dp(15) })
            }
            1 -> {
                content.addView(label("ABOUT SUPRA NESX", 17f, ink, true))
                content.addView(label("SUPRA NESX is a native Android utility space built by ZORADEV.", 12f, muted).apply { setPadding(0, dp(10), 0, dp(16) })
                listOf("Application  /  SUPRA NESX", "Developer  /  ZORADEV", "Platform  /  Android Native", "Version  /  1.0.7").forEach { row ->
                    content.addView(label(row, 11f, ink).apply {
                        background = rounded(bg, 11, line)
                        setPadding(dp(12), dp(13), dp(12), dp(13))
                        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(7) }
                    })
                }
            }
            2 -> {
                content.addView(label("SALES CATALOG", 17f, ink, true))
                content.addView(label("Product information will appear here when the catalog is published.", 11f, muted).apply { setPadding(0, dp(8), 0, dp(15) })
                listOf("WEBSITE DEVELOPMENT" to "Profile sites, landing pages and custom web projects.", "DIGITAL SERVICES" to "Digital services and project-based work.", "PRODUCT CATALOG" to "Product listings are not published yet.").forEachIndexed { i, item ->
                    val tile = card(listOf(paleBlue, 0xfffff3e5.toInt(), 0xffeef4f0.toInt())[i], 15)
                    tile.addView(label(item.first, 11f, ink, true))
                    tile.addView(label(item.second, 10f, muted).apply { setPadding(0, dp(6), 0, 0) })
                    content.addView(tile, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
                }
            }
            else -> {
                content.addView(label("PROMOTIONS", 17f, ink, true))
                content.addView(label("No active promotion has been published.", 12f, muted).apply { setPadding(0, dp(8), 0, dp(15) })
                val empty = card(paleBlue, 16)
                empty.addView(label("NOTHING NEW YET", 10f, blue, true))
                empty.addView(label("Announcements and campaign details will be shown here when available.", 11f, ink).apply { setPadding(0, dp(7), 0, 0) })
                content.addView(empty)
            }
        }
        return content
    }

    private fun bottomNav(selected: String): LinearLayout {
        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(8), dp(9), dp(8), dp(9))
            setBackgroundColor(Color.WHITE)
            elevation = dp(12).toFloat()
        }
        listOf("HOME", "ALAT", "TOOLS", "PROFIL").forEach { item ->
            val active = item == selected
            val text = TextView(this).apply {
                text = item
                textSize = 10f
                typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER
                setTextColor(if (active) blue else muted)
                background = if (active) rounded(paleBlue, 12) else rounded(Color.WHITE, 12)
                setPadding(dp(4), dp(13), dp(4), dp(13))
                setOnClickListener { app(item) }
            }
            nav.addView(text, LinearLayout.LayoutParams(0, dp(44), 1f).apply { marginStart = dp(3); marginEnd = dp(3) })
        }
        return nav
    }
}
