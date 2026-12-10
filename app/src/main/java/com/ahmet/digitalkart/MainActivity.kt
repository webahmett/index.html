package com.ahmet.digitalkart

import android.app.Activity
import android.app.PendingIntent
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.nfc.NdefMessage
import android.nfc.NdefRecord
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.Ndef
import android.nfc.tech.NdefFormatable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix

class MainActivity : Activity() {
    private val phone = "+905442561069"
    private val instagram = "https://www.instagram.com/ahmet.bkee?fqnt=amYzYm9sYWM3cnY4"
    private val cardUrl = "https://webahmett.github.io/index.html/"
    private var nfcAdapter: NfcAdapter? = null
    private var writeMode = false
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        nfcAdapter = NfcAdapter.getDefaultAdapter(this)
        buildScreen()
        handleTagIntent(intent)
    }

    private fun buildScreen() {
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 34, 28, 28)
            setBackgroundColor(Color.rgb(5, 17, 39))
        }
        content.addView(label("A", 38f, Color.WHITE, true).apply {
            setBackgroundColor(Color.rgb(10, 132, 218))
            width = dp(92); height = dp(92)
        }, centeredParams(92, 92))
        content.addView(label("AHMET", 30f, Color.WHITE, true).apply { setPadding(0, 18, 0, 4) })
        content.addView(label("YENİ BAĞLANTILAR • GÜZEL SOHBETLER", 12f, Color.rgb(91, 225, 255), true))
        content.addView(label("Tanışalım, sohbet edelim, bağlantıda kalalım. ✨", 17f, Color.WHITE, true).apply { setPadding(8, 22, 8, 22) })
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
        content.addView(actionButton("Kartvizit bağlantısını paylaş") {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Ahmet Dijital Kartvizit: $cardUrl")
            }
            startActivity(Intent.createChooser(send, "Kartviziti paylaş"))
        })
        content.addView(label("NFC ETİKETİ", 15f, Color.rgb(91, 225, 255), true).apply { setPadding(0, 22, 0, 8) })
        content.addView(actionButton("NFC etikete kartviziti yaz") {
            if (nfcAdapter == null) status.text = "Bu telefonda NFC özelliği bulunamadı."
            else if (nfcAdapter?.isEnabled != true) {
                status.text = "Önce telefon ayarlarından NFC'yi aç."
                startActivity(Intent(android.provider.Settings.ACTION_NFC_SETTINGS))
            } else {
                writeMode = true
                status.text = "Hazır! Yazılabilir NFC etiketini telefonun arkasına yaklaştır."
            }
        })
        content.addView(actionButton("NFC yazma modunu kapat") {
            writeMode = false
            status.text = "NFC yazma modu kapalı."
        })
        status = label("NFC durumu kontrol ediliyor…", 13f, Color.WHITE, false).apply { setPadding(8, 14, 8, 14) }
        content.addView(status)
        content.addView(label("Kartvizit QR kodu", 15f, Color.WHITE, true).apply { setPadding(0, 12, 0, 8) })
        content.addView(ImageView(this).apply {
            setImageBitmap(makeQr(cardUrl)); setBackgroundColor(Color.WHITE); setPadding(10, 10, 10, 10)
        }, centeredParams(220, 220))
        content.addView(label(cardUrl, 11f, Color.LTGRAY, false).apply { setPadding(0, 12, 0, 0) })
        content.addView(label("Bir merhaba, güzel bir başlangıç olabilir. 💙", 13f, Color.rgb(170, 195, 225), false).apply { setPadding(0, 24, 0, 8) })
        val scroll = ScrollView(this).apply { addView(content) }
        setContentView(scroll)
        status.text = if (nfcAdapter == null) "NFC bu cihazda desteklenmiyor." else if (nfcAdapter?.isEnabled == true) "NFC açık. Etiket yazmaya hazır." else "NFC kapalı."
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
        layoutParams = LinearLayout.LayoutParams(-1, dp(56)).apply { setMargins(0, dp(6), 0, dp(6)) }
    }
    private fun centeredParams(w: Int, h: Int) = LinearLayout.LayoutParams(dp(w), dp(h)).apply { gravity = Gravity.CENTER }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun makeQr(value: String): Bitmap {
        val matrix: BitMatrix = MultiFormatWriter().encode(value, BarcodeFormat.QR_CODE, 420, 420)
        val bitmap = Bitmap.createBitmap(420, 420, Bitmap.Config.RGB_565)
        for (x in 0 until 420) for (y in 0 until 420) bitmap.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
        return bitmap
    }
    override fun onResume() {
        super.onResume()
        val adapter = nfcAdapter ?: return
        if (!adapter.isEnabled) return
        val pending = PendingIntent.getActivity(this, 0, Intent(this, javaClass).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE)
        adapter.enableForegroundDispatch(this, pending, null, null)
    }
    override fun onPause() {
        super.onPause()
        nfcAdapter?.disableForegroundDispatch(this)
    }
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent); setIntent(intent); handleTagIntent(intent)
    }
    private fun handleTagIntent(intent: Intent?) {
        @Suppress("DEPRECATION")
        val tag = intent?.getParcelableExtra<Tag>(NfcAdapter.EXTRA_TAG) ?: return
        if (writeMode) writeCardToTag(tag) else readTag(tag)
    }
    private fun readTag(tag: Tag) {
        val ndef = Ndef.get(tag) ?: run { status.text = "NDEF biçiminde NFC etiketi bulunamadı."; return }
        try {
            ndef.connect()
            val uri = ndef.ndefMessage?.records?.firstOrNull()?.toUri()
            status.text = if (uri != null) "Etiketteki bağlantı: $uri" else "NFC etiketi okundu."
        } catch (e: Exception) {
            status.text = "Etiket okunamadı: ${e.localizedMessage ?: "bilinmeyen hata"}"
        } finally { try { ndef.close() } catch (_: Exception) {} }
    }
    private fun writeCardToTag(tag: Tag) {
        val message = NdefMessage(arrayOf(
            NdefRecord.createUri(cardUrl),
            NdefRecord.createTextRecord("tr", "Ahmet • 0544 256 10 69 • Instagram: @ahmet.bkee")
        ))
        try {
            val ndef = Ndef.get(tag)
            if (ndef != null) {
                ndef.connect()
                if (!ndef.isWritable) throw IllegalStateException("Bu NFC etiketi yazmaya kapalı.")
                if (ndef.maxSize < message.toByteArray().size) throw IllegalStateException("NFC etiketi kapasitesi yetersiz.")
                ndef.writeNdefMessage(message); ndef.close()
            } else {
                val formatable = NdefFormatable.get(tag) ?: throw IllegalStateException("Bu etiket NDEF olarak yazılamıyor.")
                formatable.connect(); formatable.format(message); formatable.close()
            }
            writeMode = false
            status.text = "Kartvizit NFC etiketine yazıldı!"
            Toast.makeText(this, "NFC kartvizit yazıldı", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            status.text = "NFC yazma hatası: ${e.localizedMessage ?: "bilinmeyen hata"}"
        }
    }
}
