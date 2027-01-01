package br.com.algasensors.temperature.processing

import kotlin.test.Test

class UUIDv7Test {

    @Test
    fun shouldGenerateUUIDv7() {
        val uuid1 = IdGenerator.generateTimeBasedUUID()
        assert(uuid1.version() == 7)
        val uuid2 = IdGenerator.generateTimeBasedUUID()
        assert(uuid2.version() == 7)
        assert(uuid1 != uuid2)
    }

    @Test
    fun shouldGenerateUUIDv7WithDifferentTimestamps() {
        val uuid1 = IdGenerator.generateTimeBasedUUID()
        val uuid2 = IdGenerator.generateTimeBasedUUID()
        println("UUID1 timestamp: ${uuid1.timestampV7()}")
        println("UUID2 timestamp: ${uuid2.timestampV7()}")
        assert(uuid1.timestampV7().toEpochSecond() <= uuid2.timestampV7().toEpochSecond())
    }
}