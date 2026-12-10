package com.ahmet.digitalkart

import android.app.Activity
import android.graphics.Bitmap
import android.graphics.Color
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import android.content.pm.PackageManager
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
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(30), dp(24), dp(26))
            setBackgroundColor(Color.rgb(5, 17, 39))
        }
        val avatar = TextView(this).apply {
            text = "A"; textSize = 38f; setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(10, 132, 218))
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }
        content.addView(avatar, centeredParams(88, 88))
        content.addView(label("AHMET", 30f, Color.WHITE, true).apply { setPadding(0, dp(16), 0, dp(3)) })
        content.addView(label("DİJİTAL KARTVİZİT", 12f, Color.rgb(91, 225, 255), true))
        content.addView(label("Telefonunu yaklaştıran kişiler kartvizit bilgilerine ulaşabilsin.", 15f, Color.WHITE, false).apply { setPadding(dp(8), dp(18), dp(8), dp(18)) })
        status = label("NFC kontrol ediliyor…", 14f, Color.rgb(145, 255, 220), true).apply {
            setPadding(dp(12), dp(14), dp(12), dp(14))
            setBackgroundColor(Color.rgb(9, 55, 66))
        }
        content.addView(status, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(16) })
        content.addView(actionButton("WhatsApp'tan yaz") { open("https://wa.me/$phone") })
        content.addView(actionButton("Telefonla ara") { startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))) })
        content.addView(actionButton("Instagram profilim") { open(instagram) })
        content.addView(actionButton("Kişiyi rehbere kaydet") {
            val i = Intent(Intent.ACTION_INSERT).apply {
                type = "vnd.android.cursor.dir/contact"
                putExtra(android.provider.ContactsContract.Intents.Insert.NAME, "Ahmet")
                putExtra(android.provider.ContactsContract.Intents.Insert.PHONE, phone)
            }
            startActivity(i)
        })
        content.addView(label("QR KARTVİZİT", 14f, Color.WHITE, true).apply { setPadding(0, dp(22), 0, dp(10)) })
        content.addView(ImageView(this).apply {
            setImageBitmap(makeQr(cardUrl)); setBackgroundColor(Color.WHITE); setPadding(dp(10), dp(10), dp(10), dp(10))
            contentDescription = "Ahmet dijital kartvizit QR kodu"
        }, centeredParams(210, 210))
        content.addView(label("NFC paylaşımı uygulama açıkken otomatik hazırdır.", 12f, Color.LTGRAY, false).apply { setPadding(0, dp(16), 0, 0) })
        content.addView(label("Bir merhaba, güzel bir başlangıç olabilir. 💙", 13f, Color.rgb(170, 195, 225), false).apply { setPadding(0, dp(18), 0, 0) })
        setContentView(ScrollView(this).apply { addView(content) })
    }

    private fun refreshNfcStatus() {
        val hasNfc = packageManager.hasSystemFeature(PackageManager.FEATURE_NFC)
        val hasHce = packageManager.hasSystemFeature(PackageManager.FEATURE_NFC_HOST_CARD_EMULATION)
        status.text = when {
            !hasNfc -> "Bu telefonda NFC donanımı bulunamadı."
            !hasHce -> "NFC var ancak telefon kart emülasyonunu (HCE) desteklemiyor."
            else -> "NFC KARTVİZİT HAZIR • Telefonunu yaklaştır"
        }
    }

    private fun open(url: String) = startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    private fun label(value: String, size: Float, color: Int, bold: Boolean) = TextView(this).apply {
        text = value; textSize = size; setTextColor(color); gravity = Gravity.CENTER
        if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
    }
    private fun actionButton(value: String, action: () -> Unit) = Button(this).apply {
        text = value; isAllCaps = false; textSize = 15f; setTextColor(Color.WHITE)
        setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(10, 132, 218)))
        setOnClickListener { action() }
        layoutParams = LinearLayout.LayoutParams(-1, dp(54)).apply { setMargins(0, dp(5), 0, dp(5)) }
    }
    private fun centeredParams(w: Int, h: Int) = LinearLayout.LayoutParams(dp(w), dp(h)).apply { gravity = Gravity.CENTER }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun makeQr(value: String): Bitmap {
        val matrix: BitMatrix = MultiFormatWriter().encode(value, BarcodeFormat.QR_CODE, 420, 420)
        val bitmap = Bitmap.createBitmap(420, 420, Bitmap.Config.RGB_565)
        for (x in 0 until 420) for (y in 0 until 420) bitmap.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
        return bitmap
    }
}