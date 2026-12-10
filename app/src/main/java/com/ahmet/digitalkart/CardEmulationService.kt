package com.ahmet.digitalkart

import android.nfc.cardemulation.HostApduService
import android.os.Bundle

/** Standard NFC Forum Type 4 Tag emulation with a read-only NDEF URI. */
class CardEmulationService : HostApduService() {
    private val ndefAid = hex("D2760000850101")
    private val ccFileId = hex("E103")
    private val ndefFileId = hex("E104")
    private val cardUrl = "https://webahmett.github.io/index.html/"
    private var selectedFile: ByteArray? = null

    private val capabilityContainer = hex(
        "000F" + "20" + "003B" + "0034" +
        "0406" + "E104" + "00FF" + "00" + "FF"
    )

    private val ndefFile: ByteArray by lazy {
        val uri = cardUrl.removePrefix("https://").toByteArray(Charsets.UTF_8)
        val payload = byteArrayOf(0x04) + uri // 0x04 = https:// URI prefix
        val record = byteArrayOf(0xD1.toByte(), 0x01, payload.size.toByte()) +
            byteArrayOf(0x55) + payload // TNF well-known, type "U"
        byteArrayOf((record.size shr 8).toByte(), record.size.toByte()) + record
    }

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        if (commandApdu == null || commandApdu.size < 4) return status(0x6700)
        val cla = commandApdu[0].toInt() and 0xFF
        val ins = commandApdu[1].toInt() and 0xFF
        val p1 = commandApdu[2].toInt() and 0xFF
        val p2 = commandApdu[3].toInt() and 0xFF
        if (cla != 0x00) return status(0x6E00)

        return when (ins) {
            0xA4 -> {
                if (commandApdu.size < 5) return status(0x6700)
                val length = commandApdu[4].toInt() and 0xFF
                if (commandApdu.size < 5 + length) return status(0x6700)
                val data = commandApdu.copyOfRange(5, 5 + length)
                when {
                    p1 == 0x04 && data.contentEquals(ndefAid) -> {
                        selectedFile = null
                        status(0x9000)
                    }
                    p1 == 0x00 && data.contentEquals(ccFileId) -> {
                        selectedFile = capabilityContainer
                        status(0x9000)
                    }
                    p1 == 0x00 && data.contentEquals(ndefFileId) -> {
                        selectedFile = ndefFile
                        status(0x9000)
                    }
                    else -> status(0x6A82)
                }
            }
            0xB0 -> {
                val file = selectedFile ?: return status(0x6986)
                val offset = (p1 shl 8) or p2
                val requested = if (commandApdu.size >= 5) commandApdu[4].toInt() and 0xFF else 0
                if (offset > file.size) return status(0x6B00)
                val count = if (requested == 0) 256 else requested
                file.copyOfRange(offset, minOf(file.size, offset + count)) + status(0x9000)
            }
            else -> status(0x6D00)
        }
    }

    override fun onDeactivated(reason: Int) {
        selectedFile = null
    }

    private fun status(sw: Int) = byteArrayOf((sw shr 8).toByte(), sw.toByte())
    private fun hex(value: String): ByteArray =
        value.chunked(2).map { it.toInt(16).toByte() }.toByteArray()
}
