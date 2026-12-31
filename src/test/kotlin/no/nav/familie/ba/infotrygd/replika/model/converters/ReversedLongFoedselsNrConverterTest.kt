package no.nav.familie.ba.infotrygd.replika.model.converters

import no.nav.commons.foedselsnummer.FoedselsNr
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ReversedLongFoedselsNrConverterTest {
    private val converter = ReversedLongFoedselNrConverter()

    @Test
    fun convertToDatabaseColumn() {
        assertThat(converter.convertToDatabaseColumn(null)).isEqualTo(0)
        assertThat(converter.convertToDatabaseColumn(FoedselsNr("01415472168"))).isEqualTo(54410172168L)
    }

    @Test
    fun convertToEntityAttribute() {
        val full = 54410172168L
        val short = 410125953L

        println()

        assertThat(converter.convertToEntityAttribute(full)).isEqualTo(FoedselsNr("01415472168"))
        assertThat(converter.convertToEntityAttribute(short)).isEqualTo(FoedselsNr("01410025953"))
        assertThat(converter.convertToEntityAttribute(0)).isNull()
    }
}
