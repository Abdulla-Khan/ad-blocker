package com.adskip.android.engine

object DnsPacketParser {
    fun extractQueryDomain(payload: ByteArray): String? {
        if (payload.size < 12) return null

        val flags = ((payload[2].toInt() and 0xFF) shl 8) or (payload[3].toInt() and 0xFF)
        val isQuery = (flags and 0x8000) == 0
        if (!isQuery) return null

        val questionCount = ((payload[4].toInt() and 0xFF) shl 8) or (payload[5].toInt() and 0xFF)
        if (questionCount == 0) return null

        val sb = StringBuilder()
        var pos = 12

        while (pos < payload.size) {
            val labelLength = payload[pos].toInt() and 0xFF
            if (labelLength == 0) break

            if (sb.isNotEmpty()) sb.append('.')
            pos++
            if (pos + labelLength > payload.size) return null

            for (i in 0 until labelLength) {
                sb.append(payload[pos + i].toInt().toChar())
            }
            pos += labelLength
        }

        return sb.toString().lowercase().ifBlank { null }
    }

    fun buildNxDomainResponse(query: ByteArray): ByteArray {
        val response = query.copyOf()
        response[2] = 0x81.toByte()
        response[3] = 0x83.toByte()
        response[6] = 0
        response[7] = 0
        response[8] = 0
        response[9] = 0
        response[10] = 0
        response[11] = 0
        return response
    }
}
