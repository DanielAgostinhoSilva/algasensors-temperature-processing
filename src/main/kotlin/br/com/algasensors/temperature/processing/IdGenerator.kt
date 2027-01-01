package br.com.algasensors.temperature.processing

import com.fasterxml.uuid.Generators
import java.util.UUID

class IdGenerator private constructor() {
    companion object{
        fun generateTimeBasedUUID(): UUID = Generators.timeBasedEpochGenerator().generate()
    }
}