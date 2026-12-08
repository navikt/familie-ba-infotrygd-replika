package no.nav.familie.ba.infotrygd.replika.repository

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.context.ActiveProfiles

@JdbcTest(properties = ["spring.datasource.url=jdbc:tc:postgresql:18.6://localhost/saksoppslag-indeks"])
@ActiveProfiles("test")
class SaksoppslagIndeksTest {
    @Autowired
    private lateinit var jdbcTemplate: JdbcTemplate

    @BeforeEach
    fun setUp() {
        jdbcTemplate.execute("SET LOCAL enable_seqscan = off")
    }

    @Test
    fun `statushistorikken til en sak hentes med indeks`() {
        val plan =
            plan(
                "SELECT * FROM sa_status_15 WHERE s01_personkey = ? AND s05_saksblokk = ? AND s10_saksnr = ? AND region = ?",
                1L,
                "A",
                "01",
                "2",
            )

        assertThat(plan).contains("Index Cond")
    }

    @Test
    fun `barnetrygdsakene til en person hentes med indeks på fødselsnummer`() {
        val plan =
            plan(
                "SELECT * FROM sa_sak_10 WHERE f_nr = ? AND s10_kapittelnr = 'BA' AND s10_type IN ('S', 'R', 'FL', 'AS', 'FS')",
                "00000000001",
            )

        assertThat(plan).contains("Index Cond")
    }

    @Test
    fun `mottakernummeret til en person hentes med indeks`() {
        val plan = plan("SELECT b01_mottaker_nr FROM ba_person_01 WHERE b01_personkey = ?", 1L)

        assertThat(plan).contains("Index Cond")
    }

    private fun plan(
        sql: String,
        vararg parametre: Any,
    ): String = jdbcTemplate.queryForList("EXPLAIN $sql", String::class.java, *parametre).joinToString("\n")
}
