package com.ahmet.digitalkart

import android.app.Activity
import android.animation.ObjectAnimator
import android.graphics.Bitmap
import android.graphics.Color
import android.content.Intent
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.content.pm.PackageManager
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix

class MainActivity : Activity() {
    private val phone = "+905442561069"
    private val instagram = "https://www.instagram.com/ahmet.bkee?fqnt=amYzYm9sYWM3cnY4"
    private val cardUrl = "https://webahmett.github.io/index.html/"
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildScreen()
    }

    override fun onResume() {
        super.onResume()
        refreshNfcStatus()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(20), dp(26), dp(20), dp(30))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(4, 13, 34), Color.rgb(9, 35, 75), Color.rgb(5, 18, 43))
            )
        }

        val brandMark = TextView(this).apply {
            text = "A"
            textSize = 36f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(0, 190, 255), Color.rgb(35, 92, 220))).apply {
                shape = GradientDrawable.OVAL
                setStroke(dp(2), Color.argb(130, 180, 235, 255))
            }
            elevation = dp(10).toFloat()
        }
        root.addView(brandMark, centeredParams(86, 86))

        // Temporary New Year decorations, matching the website theme.
        val holidayBanner = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(14), dp(10), dp(14), dp(10))
            background = rounded(Color.argb(225, 92, 28, 49), dp(22), Color.rgb(230, 200, 121))
            elevation = dp(8).toFloat()
        }
        val snowLeft = label("❄  ✨", 23f, Color.rgb(220, 244, 255), true)
        val tree = label("🎄", 62f, Color.WHITE, true)
        val santa = label("🎅", 45f, Color.WHITE, true)
        holidayBanner.addView(snowLeft, LinearLayout.LayoutParams(0, dp(72), 1f))
        holidayBanner.addView(tree, LinearLayout.LayoutParams(0, dp(72), 1.2f))
        holidayBanner.addView(santa, LinearLayout.LayoutParams(0, dp(72), 1f))
        root.addView(holidayBanner, LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = dp(16)
            bottomMargin = dp(12)
        })
        ObjectAnimator.ofFloat(tree, "rotation", -4f, 4f).apply {
            duration = 2600
            repeatCount = ObjectAnimator.INFINITE
            repeatMode = ObjectAnimator.REVERSE
            start()
        }
        ObjectAnimator.ofFloat(santa, "translationY", 0f, -dp(5).toFloat()).apply {
            duration = 1800
            repeatCount = ObjectAnimator.INFINITE
            repeatMode = ObjectAnimator.REVERSE
            start()
        }

        root.addView(label("AHMET TAHA", 29f, Color.WHITE, true).apply {
            setPadding(0, dp(16), 0, dp(3))
            letterSpacing = 0.08f
        })
        root.addView(label("DİJİTAL KARTVİZİT", 12f, Color.rgb(85, 220, 255), true).apply {
            letterSpacing = 0.22f
        })
        root.addView(label("Tek dokunuşla bağlantı kur.", 15f, Color.rgb(205, 222, 244), false).apply {
            setPadding(0, dp(12), 0, dp(7))
        })
        root.addView(label("Bu yılın hediyesi benden: bol kahkaha ve güzel bir tanışma! 🎁", 13f, Color.rgb(255, 226, 164), true).apply {
            setPadding(dp(8), dp(5), dp(8), dp(20))
        })

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(18), dp(16), dp(18))
            background = rounded(Color.argb(225, 13, 34, 68), dp(24), Color.argb(100, 110, 190, 255))
            elevation = dp(8).toFloat()
        }
        status = label("NFC kontrol ediliyor…", 14f, Color.rgb(170, 255, 225), true).apply {
            setPadding(dp(12), dp(15), dp(12), dp(15))
            background = rounded(Color.rgb(9, 62, 65), dp(14), Color.rgb(30, 150, 145))
        }
        card.addView(status, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(16) })

        card.addView(label("İLETİŞİM", 11f, Color.rgb(128, 190, 255), true).apply {
            gravity = Gravity.START
            letterSpacing = 0.18f
            setPadding(dp(3), dp(3), 0, dp(9))
        })
        card.addView(socialButton("◉", "WhatsApp", "Mesaj gönder", Color.rgb(20, 155, 94)) {
            open("https://wa.me/$phone")
        })
        card.addView(socialButton("◎", "Instagram", "@ahmet.bkee", Color.rgb(178, 76, 177)) {
            open(instagram)
        })
        card.addView(socialButton("☎", "Telefon", phone, Color.rgb(30, 115, 220)) {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
        })
        card.addView(socialButton("＋", "Kişiyi kaydet", "Rehberine ekle", Color.rgb(60, 105, 190)) {
            val i = Intent(Intent.ACTION_INSERT).apply {
                type = "vnd.android.cursor.dir/contact"
                putExtra(android.provider.ContactsContract.Intents.Insert.NAME, "Ahmet Taha")
                putExtra(android.provider.ContactsContract.Intents.Insert.PHONE, phone)
            }
            startActivity(i)
        })
        root.addView(card, LinearLayout.LayoutParams(-1, -2).apply {
            bottomMargin = dp(20)
        })

        val qrCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = rounded(Color.rgb(242, 247, 255), dp(24), Color.WHITE)
            elevation = dp(6).toFloat()
        }
        qrCard.addView(label("QR KARTVİZİT", 13f, Color.rgb(17, 48, 90), true).apply {
            letterSpacing = 0.14f
            setPadding(0, 0, 0, dp(12))
        })
        qrCard.addView(ImageView(this).apply {
            setImageBitmap(makeQr(cardUrl))
            contentDescription = "Ahmet Taha dijital kartvizit QR kodu"
        }, centeredParams(190, 190))
        qrCard.addView(label("Kameranla tara ve iletişim bilgilerime ulaş.", 12f, Color.rgb(60, 80, 110), false).apply {
            setPadding(0, dp(12), 0, 0)
        })
        root.addView(qrCard, LinearLayout.LayoutParams(-1, -2))

        root.addView(label("NFC paylaşımı uygulama açıkken otomatik hazırdır.", 12f, Color.rgb(175, 202, 232), false).apply {
            setPadding(dp(10), dp(20), dp(10), 0)
        })
        root.addView(label("Tanıştığımıza memnun oldum. 💙", 13f, Color.rgb(120, 205, 255), true).apply {
            setPadding(0, dp(10), 0, 0)
        })

        setContentView(ScrollView(this).apply {
            isFillViewport = true
            addView(root)
        })
    }

    private fun socialButton(symbol: String, title: String, subtitle: String, accent: Int, action: () -> Unit): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(10), dp(12), dp(10))
            background = rounded(Color.rgb(20, 48, 86), dp(16), Color.argb(55, 140, 190, 255))
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }
        val icon = TextView(this).apply {
            text = symbol
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(accent)
            }
        }
        row.addView(icon, LinearLayout.LayoutParams(dp(46), dp(46)))
        val labels = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
            addView(label(title, 15f, Color.WHITE, true).apply { gravity = Gravity.START })
            addView(label(subtitle, 11f, Color.rgb(174, 199, 229), false).apply {
                gravity = Gravity.START
                setPadding(0, dp(3), 0, 0)
            })
        }
        row.addView(labels, LinearLayout.LayoutParams(0, -2, 1f))
        row.addView(label("›", 27f, Color.rgb(125, 190, 255), false))
        return row.apply {
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply {
                bottomMargin = dp(9)
            }
        }
    }

    private fun refreshNfcStatus() {
        val hasNfc = packageManager.hasSystemFeature(PackageManager.FEATURE_NFC)
        val hasHce = packageManager.hasSystemFeature(PackageManager.FEATURE_NFC_HOST_CARD_EMULATION)
        status.text = when {
            !hasNfc -> "NFC donanımı bulunamadı"
            !hasHce -> "NFC var; kart emülasyonu bu cihazda desteklenmiyor"
            else -> "✓  NFC KARTVİZİT HAZIR  •  Telefonunu yaklaştır"
        }
    }

    private fun rounded(color: Int, radius: Int, stroke: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
        setStroke(dp(1), stroke)
    }

    private fun open(url: String) = startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    private fun label(value: String, size: Float, color: Int, bold: Boolean) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        gravity = Gravity.CENTER
        if (bold) setTypeface(typeface, Typeface.BOLD)
    }
    private fun centeredParams(w: Int, h: Int) = LinearLayout.LayoutParams(dp(w), dp(h)).apply {
        gravity = Gravity.CENTER
    }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun makeQr(value: String): Bitmap {
        val matrix: BitMatrix = MultiFormatWriter().encode(value, BarcodeFormat.QR_CODE, 420, 420)
        val bitmap = Bitmap.createBitmap(420, 420, Bitmap.Config.RGB_565)
        for (x in 0 until 420) for (y in 0 until 420) {
            bitmap.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
        }
        return bitmap
    }
}