package br.com.algasensors.temperature.processing

import java.time.Instant
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.UUID

fun UUID.timestampV7(): OffsetDateTime {
    // UUIDv7 (RFC 9562) só tem essa garantia de layout se a versão for realmente 7.
    require(version() == 7) { "UUID informado não é da versão 7: $this" }

    // Layout dos 64 bits de mostSignificantBits num UUIDv7:
    // bits 63-16 (48 bits) = unix_ts_ms | bits 15-12 = version | bits 11-0 = rand_a
    // "ushr" (shift sem sinal) descarta os 16 bits baixos (version + rand_a)
    // e deixa só o timestamp nos 48 bits menos significativos do Long resultante.
    val timestampMs = mostSignificantBits ushr 16

    // O timestamp de um UUIDv7 é sempre epoch millis em UTC, por definição da RFC.
    return OffsetDateTime.ofInstant(Instant.ofEpochMilli(timestampMs), ZoneId.systemDefault())
}