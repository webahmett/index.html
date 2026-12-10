package com.ahmet.digitalkart

import android.nfc.cardemulation.HostApduService
import android.os.Bundle
import java.nio.charset.StandardCharsets

class CardEmulationService : HostApduService() {
    private val selectAid = byteArrayOf(
        0x00, 0xA4.toByte(), 0x04, 0x00, 0x07,
        0xF0.toByte(), 0x01, 0x02, 0x03, 0x04, 0x05, 0x06
    )
    private val cardUrl = "https://webahmett.github.io/index.html/"

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        if (commandApdu == null) return byteArrayOf(0x6F, 0x00)
        if (commandApdu.contentEquals(selectAid)) return byteArrayOf(0x90.toByte(), 0x00)
        val command = commandApdu.map { it.toInt() and 0xFF }
        if (command.size >= 2 && command[1] == 0xB0) {
            val payload = cardUrl.toByteArray(StandardCharsets.UTF_8)
            return payload + byteArrayOf(0x90.toByte(), 0x00)
        }
        return byteArrayOf(0x6D, 0x00)
    }

    override fun onDeactivated(reason: Int) = Unit
}