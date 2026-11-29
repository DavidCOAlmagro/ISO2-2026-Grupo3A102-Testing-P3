package es.uclm.iso2.irrigation.domain;

import static es.uclm.iso2.irrigation.domain.Recommendation.CRITICAL_WATERING;
import static es.uclm.iso2.irrigation.domain.Recommendation.DO_NOT_WATER;
import static es.uclm.iso2.irrigation.domain.Recommendation.EMERGENCY_DRAINAGE;
import static es.uclm.iso2.irrigation.domain.Recommendation.HEAVY_WATERING;
import static es.uclm.iso2.irrigation.domain.Recommendation.LIGHT_WATERING;
import static es.uclm.iso2.irrigation.domain.Recommendation.NO_ACTION;
import static es.uclm.iso2.irrigation.domain.Recommendation.POSTPONE_WATERING;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Checks greenhouse recommendations and invalid readings against the Step 3 test plan. */
class GreenhouseConditionsTest {

    @Test
    @DisplayName("TC-01 recommends Emergency Drainage at 80% moisture, 3 °C, 10:00, rain forecast")
    void tc01() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 3, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-02 recommends Emergency Drainage at 85% moisture, 2 °C, 10:00, rain forecast")
    void tc02() {
        GreenhouseConditions conditions = new GreenhouseConditions(85, 2, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-03 recommends Emergency Drainage at 70% moisture, 4 °C, 10:00, rain forecast")
    void tc03() {
        GreenhouseConditions conditions = new GreenhouseConditions(70, 4, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-04 recommends Emergency Drainage at 80% moisture, 3 °C, 10:00, no rain forecast")
    void tc04() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 3, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-05 recommends Emergency Drainage at 70% moisture, 3 °C, 10:00, no rain forecast")
    void tc05() {
        GreenhouseConditions conditions = new GreenhouseConditions(70, 3, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-06 recommends No Action at 80% moisture, 26 °C, 10:00, no rain forecast")
    void tc06() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-07 recommends Light Watering at 30% moisture, 30 °C, 10:00, no rain forecast")
    void tc07() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 30, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-08 recommends Heavy Watering at 15% moisture, 30 °C, 10:00, no rain forecast")
    void tc08() {
        GreenhouseConditions conditions = new GreenhouseConditions(15, 30, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(HEAVY_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-09 recommends Critical Watering at 5% moisture, 3 °C, 13:00, rain forecast")
    void tc09() {
        GreenhouseConditions conditions = new GreenhouseConditions(5, 3, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-10 recommends Critical Watering at 5% moisture, 3 °C, 13:00, no rain forecast")
    void tc10() {
        GreenhouseConditions conditions = new GreenhouseConditions(5, 3, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-11 recommends Do Not Water at 5% moisture, 3 °C, 10:00, rain forecast")
    void tc11() {
        GreenhouseConditions conditions = new GreenhouseConditions(5, 3, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("TC-12 recommends Do Not Water at 35% moisture, 30 °C, 13:00, rain forecast")
    void tc12() {
        GreenhouseConditions conditions = new GreenhouseConditions(35, 30, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("TC-13 recommends Postpone Watering at 35% moisture, 30 °C, 13:00, no rain forecast")
    void tc13() {
        GreenhouseConditions conditions = new GreenhouseConditions(35, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-14 recommends Postpone Watering at 25% moisture, 30 °C, 13:00, no rain forecast")
    void tc14() {
        GreenhouseConditions conditions = new GreenhouseConditions(25, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-15 recommends Postpone Watering at 20% moisture, 30 °C, 13:00, no rain forecast")
    void tc15() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-16 recommends Postpone Watering at 19% moisture, 30 °C, 13:00, no rain forecast")
    void tc16() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-17 recommends Do Not Water at 15% moisture, 30 °C, 13:00, rain forecast")
    void tc17() {
        GreenhouseConditions conditions = new GreenhouseConditions(15, 30, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("TC-18 recommends No Action at 80% moisture, 30 °C, 13:00, no rain forecast")
    void tc18() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-19 recommends No Action at 80% moisture, 30 °C, 13:00, rain forecast")
    void tc19() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 30, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-20 recommends Emergency Drainage at 95% moisture, 3 °C, 13:00, rain forecast")
    void tc20() {
        GreenhouseConditions conditions = new GreenhouseConditions(95, 3, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-21 recommends No Action at 95% moisture, 6 °C, 13:00, rain forecast")
    void tc21() {
        GreenhouseConditions conditions = new GreenhouseConditions(95, 6, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-22 recommends No Action at 95% moisture, 6 °C, 13:00, no rain forecast")
    void tc22() {
        GreenhouseConditions conditions = new GreenhouseConditions(95, 6, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-23 recommends No Action at 45% moisture, 30 °C, 13:00, rain forecast")
    void tc23() {
        GreenhouseConditions conditions = new GreenhouseConditions(45, 30, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-24 recommends No Action at 45% moisture, 30 °C, 13:00, no rain forecast")
    void tc24() {
        GreenhouseConditions conditions = new GreenhouseConditions(45, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-25 recommends Postpone Watering at 35% moisture, 30 °C, 13:30, no rain forecast")
    void tc25() {
        GreenhouseConditions conditions = new GreenhouseConditions(35, 30, false, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-26 recommends Postpone Watering at 25% moisture, 30 °C, 13:30, no rain forecast")
    void tc26() {
        GreenhouseConditions conditions = new GreenhouseConditions(25, 30, false, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-27 recommends Postpone Watering at 20% moisture, 30 °C, 13:30, no rain forecast")
    void tc27() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 30, false, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-28 recommends Postpone Watering at 19% moisture, 30 °C, 13:30, no rain forecast")
    void tc28() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 30, false, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-29 recommends Do Not Water at 30% moisture, 30 °C, 11:00, rain forecast")
    void tc29() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 30, true, LocalTime.of(11, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("TC-30 recommends Light Watering at 30% moisture, 30 °C, 11:00, no rain forecast")
    void tc30() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 30, false, LocalTime.of(11, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-31 recommends Critical Watering at 5% moisture, 3 °C, 13:00, rain forecast")
    void tc31() {
        GreenhouseConditions conditions = new GreenhouseConditions(5, 3, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-32 recommends No Action at 10% moisture, 3 °C, 13:00, no rain forecast")
    void tc32() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 3, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-33 recommends Critical Watering at 9% moisture, 3 °C, 13:00, no rain forecast")
    void tc33() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 3, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-34 recommends No Action at 9% moisture, 3 °C, 11:00, no rain forecast")
    void tc34() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 3, false, LocalTime.of(11, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-35 recommends Emergency Drainage at 95% moisture, 3 °C, 13:30, rain forecast")
    void tc35() {
        GreenhouseConditions conditions = new GreenhouseConditions(95, 3, true, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-36 recommends Emergency Drainage at 70% moisture, 3 °C, 13:30, rain forecast")
    void tc36() {
        GreenhouseConditions conditions = new GreenhouseConditions(70, 3, true, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("TC-37 recommends No Action at 70% moisture, 6 °C, 13:30, rain forecast")
    void tc37() {
        GreenhouseConditions conditions = new GreenhouseConditions(70, 6, true, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-38 recommends No Action at 70% moisture, 6 °C, 13:30, no rain forecast")
    void tc38() {
        GreenhouseConditions conditions = new GreenhouseConditions(70, 6, false, LocalTime.of(13, 30));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-39 recommends Do Not Water at 30% moisture, 30 °C, 11:00, rain forecast")
    void tc39() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 30, true, LocalTime.of(11, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("TC-40 recommends Light Watering at 30% moisture, 30 °C, 11:00, no rain forecast")
    void tc40() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 30, false, LocalTime.of(11, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-41 recommends Critical Watering at 5% moisture, 3 °C, 13:00, rain forecast")
    void tc41() {
        GreenhouseConditions conditions = new GreenhouseConditions(5, 3, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("TC-42 recommends No Action at 80% moisture, 30 °C, 13:00, no rain forecast")
    void tc42() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 30, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("TC-43 recommends No Action at 80% moisture, 30 °C, 13:00, rain forecast")
    void tc43() {
        GreenhouseConditions conditions = new GreenhouseConditions(80, 30, true, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-01A recommends Emergency Drainage at 61% moisture, 3 °C, 10:00, no rain forecast")
    void mcdc01a() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 3, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("MCDC-01B recommends No Action at 60% moisture, 3 °C, 10:00, no rain forecast")
    void mcdc01b() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 3, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-02A recommends Emergency Drainage at 61% moisture, 4 °C, 10:00, no rain forecast")
    void mcdc02a() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 4, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("MCDC-02B recommends No Action at 61% moisture, 5 °C, 10:00, no rain forecast")
    void mcdc02b() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 5, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-03A recommends Critical Watering at 9% moisture, 20 °C, 12:00, no rain forecast")
    void mcdc03a() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 20, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-03B recommends No Action at 9% moisture, 20 °C, 11:59, no rain forecast")
    void mcdc03b() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 20, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-04A recommends Critical Watering at 9% moisture, 20 °C, 13:00, no rain forecast")
    void mcdc04a() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 20, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-04B recommends No Action at 10% moisture, 20 °C, 13:00, no rain forecast")
    void mcdc04b() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 20, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-05A recommends Do Not Water at 39% moisture, 20 °C, 10:00, rain forecast")
    void mcdc05a() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 20, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("MCDC-05B recommends No Action at 39% moisture, 20 °C, 10:00, no rain forecast")
    void mcdc05b() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 20, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-06A recommends Do Not Water at 39% moisture, 20 °C, 10:00, rain forecast")
    void mcdc06a() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 20, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("MCDC-06B recommends No Action at 40% moisture, 20 °C, 10:00, rain forecast")
    void mcdc06b() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 20, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-07A recommends Light Watering at 40% moisture, 26 °C, 10:00, no rain forecast")
    void mcdc07a() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-07B recommends No Action at 40% moisture, 26 °C, 10:00, rain forecast")
    void mcdc07b() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 26, true, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-08A recommends Light Watering at 40% moisture, 26 °C, 10:00, no rain forecast")
    void mcdc08a() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-08B recommends No Action at 40% moisture, 25 °C, 10:00, no rain forecast")
    void mcdc08b() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 25, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-09A recommends Light Watering at 40% moisture, 26 °C, 10:00, no rain forecast")
    void mcdc09a() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-09B recommends No Action at 41% moisture, 26 °C, 10:00, no rain forecast")
    void mcdc09b() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("MCDC-10A recommends Postpone Watering at 30% moisture, 26 °C, 15:59, no rain forecast")
    void mcdc10a() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-10B recommends Light Watering at 30% moisture, 26 °C, 16:00, no rain forecast")
    void mcdc10b() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-11A recommends Heavy Watering at 19% moisture, 26 °C, 10:00, no rain forecast")
    void mcdc11a() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(HEAVY_WATERING, recommendation);
    }

    @Test
    @DisplayName("MCDC-11B recommends Light Watering at 20% moisture, 26 °C, 10:00, no rain forecast")
    void mcdc11b() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("EG-01 rejects negative moisture")
    void eg01() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(-5, 20, false, time));
    }

    @Test
    @DisplayName("EG-02 rejects moisture above 100%")
    void eg02() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(101, 20, false, time));
    }

    @Test
    @DisplayName("EG-03 rejects NaN moisture")
    void eg03() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(Double.NaN, 20, false, time));
    }

    @Test
    @DisplayName("EG-04 rejects infinite temperature")
    void eg04() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(30, Double.POSITIVE_INFINITY, false, time));
    }

    @Test
    @DisplayName("EG-05 rejects a missing time")
    void eg05() {
        LocalTime time = null;

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(30, 20, false, time));
    }

    @Test
    @DisplayName("EG-08 recommends Light Watering at 30% moisture, 26 °C, 00:00, no rain forecast")
    void eg08() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("EG-09 recommends Postpone Watering at 30% moisture, 26 °C, 12:00, no rain forecast")
    void eg09() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("EG-10 recommends Postpone Watering at 30% moisture, 26 °C, 15:59, no rain forecast")
    void eg10() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("EG-11 recommends Light Watering at 30% moisture, 26 °C, 16:00, no rain forecast")
    void eg11() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("EG-12 recommends Light Watering at 30% moisture, 26 °C, 23:59, no rain forecast")
    void eg12() {
        GreenhouseConditions conditions = new GreenhouseConditions(30, 26, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("BV-01 recommends Critical Watering at 0% moisture, 20 °C, 13:00, no rain forecast")
    void bv01() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 20, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("BV-02 rejects moisture one point below the valid minimum")
    void bv02() {
        LocalTime time = LocalTime.of(13, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(-1, 20, false, time));
    }

    @Test
    @DisplayName("BV-03 recommends Emergency Drainage at 100% moisture, 4 °C, 10:00, no rain forecast")
    void bv03() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 4, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("BV-04 recommends No Action at 11% moisture, 20 °C, 13:00, no rain forecast")
    void bv04() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 20, false, LocalTime.of(13, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("BV-05 recommends Light Watering at 21% moisture, 26 °C, 10:00, no rain forecast")
    void bv05() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 26, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("BV-06 recommends No Action at 59% moisture, 4 °C, 10:00, no rain forecast")
    void bv06() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 4, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("BV-07 recommends No Action at 40% moisture, 24 °C, 10:00, no rain forecast")
    void bv07() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 24, false, LocalTime.of(10, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-01 recommends Do Not Water at 0% moisture, 4 °C, 00:00, rain forecast")
    void EU_01() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 4, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("EU-02 recommends No Action at 9% moisture, 5 °C, 11:59, no rain forecast")
    void EU_02() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 5, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-03 recommends Do Not Water at 10% moisture, 6 °C, 12:00, rain forecast")
    void EU_03() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 6, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("EU-04 recommends No Action at 11% moisture, 24 °C, 15:59, no rain forecast")
    void EU_04() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 24, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-05 recommends Do Not Water at 19% moisture, 25 °C, 16:00, rain forecast")
    void EU_05() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 25, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("EU-06 recommends Light Watering at 20% moisture, 26 °C, 23:59, no rain forecast")
    void EU_06() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 26, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(LIGHT_WATERING, recommendation);
    }

    @Test
    @DisplayName("EU-07 recommends Do Not Water at 21% moisture, 4 °C, 00:00, rain forecast")
    void EU_07() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 4, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("EU-08 recommends No Action at 39% moisture, 5 °C, 11:59, no rain forecast")
    void EU_08() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 5, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-09 recommends No Action at 40% moisture, 6 °C, 12:00, rain forecast")
    void EU_09() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 6, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-10 recommends No Action at 41% moisture, 24 °C, 15:59, no rain forecast")
    void EU_10() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 24, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-11 recommends No Action at 59% moisture, 25 °C, 16:00, rain forecast")
    void EU_11() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 25, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-12 recommends No Action at 60% moisture, 26 °C, 23:59, no rain forecast")
    void EU_12() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 26, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("EU-13 recommends Emergency Drainage at 61% moisture, 4 °C, 00:00, rain forecast")
    void EU_13() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 4, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("EU-14 recommends No Action at 100% moisture, 5 °C, 11:59, no rain forecast")
    void EU_14() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 5, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("INV-01 rejects soil moisture at minus 5 percent")
    void INV_01() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(-5, 20, false, time));
    }

    @Test
    @DisplayName("INV-02 rejects soil moisture at minus 1 percent")
    void INV_02() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(-1, 20, false, time));
    }

    @Test
    @DisplayName("INV-03 rejects soil moisture at 101 percent")
    void INV_03() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(101, 20, false, time));
    }

    @Test
    @DisplayName("INV-04 rejects NaN soil moisture")
    void INV_04() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(Double.NaN, 20, false, time));
    }

    @Test
    @DisplayName("INV-05 rejects NaN temperature")
    void INV_05() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(30, Double.NaN, false, time));
    }

    @Test
    @DisplayName("INV-06 rejects positive infinite temperature")
    void INV_06() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(30, Double.POSITIVE_INFINITY, false, time));
    }

    @Test
    @DisplayName("INV-07 rejects negative infinite temperature")
    void INV_07() {
        LocalTime time = LocalTime.of(10, 0);

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(30, Double.NEGATIVE_INFINITY, false, time));
    }

    @Test
    @DisplayName("INV-08 rejects missing time")
    void INV_08() {
        LocalTime time = null;

        assertThrows(InvalidReadingException.class,
                () -> new GreenhouseConditions(30, 20, false, time));
    }

    @Test
    @DisplayName("PW-01 recommends No Action at 21% moisture, 5 °C, 16:00, no rain forecast")
    void PW_01() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 5, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-02 recommends Do Not Water at 39% moisture, 24 °C, 11:59, rain forecast")
    void PW_02() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 24, true, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-03 recommends No Action at 0% moisture, 6 °C, 11:59, no rain forecast")
    void PW_03() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 6, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-04 recommends Do Not Water at 0% moisture, 26 °C, 16:00, rain forecast")
    void PW_04() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 26, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-05 recommends No Action at 59% moisture, 24 °C, 23:59, no rain forecast")
    void PW_05() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 24, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-06 recommends No Action at 11% moisture, 4 °C, 15:59, no rain forecast")
    void PW_06() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 4, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-07 recommends No Action at 19% moisture, 25 °C, 00:00, no rain forecast")
    void PW_07() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 25, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-08 recommends No Action at 60% moisture, 6 °C, 12:00, rain forecast")
    void PW_08() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 6, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-09 recommends No Action at 61% moisture, 26 °C, 12:00, no rain forecast")
    void PW_09() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 26, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-10 recommends Critical Watering at 9% moisture, 5 °C, 15:59, rain forecast")
    void PW_10() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 5, true, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-11 recommends Do Not Water at 11% moisture, 25 °C, 23:59, rain forecast")
    void PW_11() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 25, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-12 recommends Do Not Water at 10% moisture, 4 °C, 00:00, rain forecast")
    void PW_12() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 4, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-13 recommends No Action at 60% moisture, 24 °C, 00:00, no rain forecast")
    void PW_13() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 24, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-14 recommends Emergency Drainage at 100% moisture, 4 °C, 16:00, rain forecast")
    void PW_14() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 4, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("PW-15 recommends No Action at 100% moisture, 25 °C, 11:59, no rain forecast")
    void PW_15() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 25, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-16 recommends Postpone Watering at 20% moisture, 26 °C, 15:59, no rain forecast")
    void PW_16() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 26, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-17 recommends Critical Watering at 9% moisture, 25 °C, 12:00, no rain forecast")
    void PW_17() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 25, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-18 recommends No Action at 40% moisture, 5 °C, 23:59, no rain forecast")
    void PW_18() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 5, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-19 recommends No Action at 41% moisture, 6 °C, 00:00, no rain forecast")
    void PW_19() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 6, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-20 recommends Do Not Water at 21% moisture, 4 °C, 11:59, rain forecast")
    void PW_20() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 4, true, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-21 recommends No Action at 39% moisture, 6 °C, 16:00, no rain forecast")
    void PW_21() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 6, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-22 recommends No Action at 40% moisture, 24 °C, 12:00, rain forecast")
    void PW_22() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 24, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-23 recommends No Action at 41% moisture, 26 °C, 23:59, rain forecast")
    void PW_23() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 26, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-24 recommends No Action at 61% moisture, 24 °C, 15:59, rain forecast")
    void PW_24() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 24, true, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-25 recommends No Action at 59% moisture, 5 °C, 00:00, rain forecast")
    void PW_25() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 5, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-26 recommends Do Not Water at 20% moisture, 25 °C, 16:00, rain forecast")
    void PW_26() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 25, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-27 recommends Do Not Water at 19% moisture, 26 °C, 11:59, rain forecast")
    void PW_27() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 26, true, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-28 recommends No Action at 10% moisture, 5 °C, 11:59, no rain forecast")
    void PW_28() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 5, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-29 recommends No Action at 41% moisture, 4 °C, 12:00, no rain forecast")
    void PW_29() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 4, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-30 recommends No Action at 59% moisture, 25 °C, 15:59, no rain forecast")
    void PW_30() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 25, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-31 recommends No Action at 9% moisture, 4 °C, 23:59, no rain forecast")
    void PW_31() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 4, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-32 recommends No Action at 61% moisture, 6 °C, 23:59, rain forecast")
    void PW_32() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 6, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-33 recommends No Action at 19% moisture, 5 °C, 12:00, no rain forecast")
    void PW_33() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 5, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-34 recommends No Action at 100% moisture, 26 °C, 00:00, no rain forecast")
    void PW_34() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 26, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-35 recommends No Action at 9% moisture, 24 °C, 16:00, no rain forecast")
    void PW_35() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 24, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-36 recommends Do Not Water at 19% moisture, 6 °C, 15:59, rain forecast")
    void PW_36() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 6, true, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-37 recommends Do Not Water at 19% moisture, 24 °C, 23:59, rain forecast")
    void PW_37() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 24, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-38 recommends Do Not Water at 39% moisture, 5 °C, 15:59, rain forecast")
    void PW_38() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 5, true, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-39 recommends No Action at 59% moisture, 6 °C, 12:00, rain forecast")
    void PW_39() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 6, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-40 recommends No Action at 20% moisture, 5 °C, 00:00, no rain forecast")
    void PW_40() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 5, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-41 recommends Critical Watering at 0% moisture, 4 °C, 15:59, no rain forecast")
    void PW_41() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 4, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-42 recommends No Action at 60% moisture, 26 °C, 15:59, no rain forecast")
    void PW_42() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 26, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-43 recommends No Action at 41% moisture, 5 °C, 16:00, no rain forecast")
    void PW_43() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 5, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-44 recommends Do Not Water at 11% moisture, 24 °C, 12:00, rain forecast")
    void PW_44() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 24, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-45 recommends No Action at 60% moisture, 25 °C, 11:59, no rain forecast")
    void PW_45() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 25, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-46 recommends No Action at 40% moisture, 6 °C, 00:00, no rain forecast")
    void PW_46() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 6, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-47 recommends Do Not Water at 10% moisture, 25 °C, 16:00, rain forecast")
    void PW_47() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 25, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-48 recommends No Action at 21% moisture, 24 °C, 00:00, no rain forecast")
    void PW_48() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 24, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-49 recommends Do Not Water at 21% moisture, 26 °C, 23:59, rain forecast")
    void PW_49() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 26, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-50 recommends Emergency Drainage at 61% moisture, 4 °C, 16:00, no rain forecast")
    void PW_50() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 4, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(EMERGENCY_DRAINAGE, recommendation);
    }

    @Test
    @DisplayName("PW-51 recommends No Action at 40% moisture, 25 °C, 11:59, rain forecast")
    void PW_51() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 25, true, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-52 recommends No Action at 59% moisture, 26 °C, 16:00, rain forecast")
    void PW_52() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 26, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-53 recommends No Action at 61% moisture, 25 °C, 11:59, rain forecast")
    void PW_53() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 25, true, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-54 recommends Do Not Water at 20% moisture, 24 °C, 23:59, rain forecast")
    void PW_54() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 24, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-55 recommends No Action at 100% moisture, 24 °C, 23:59, no rain forecast")
    void PW_55() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 24, false, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-56 recommends Do Not Water at 0% moisture, 25 °C, 23:59, rain forecast")
    void PW_56() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 25, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-57 recommends Do Not Water at 39% moisture, 4 °C, 12:00, rain forecast")
    void PW_57() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 4, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-58 recommends No Action at 11% moisture, 6 °C, 00:00, no rain forecast")
    void PW_58() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 6, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-59 recommends Postpone Watering at 10% moisture, 26 °C, 15:59, no rain forecast")
    void PW_59() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 26, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(POSTPONE_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-60 recommends No Action at 60% moisture, 4 °C, 23:59, rain forecast")
    void PW_60() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 4, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-61 recommends No Action at 100% moisture, 5 °C, 12:00, rain forecast")
    void PW_61() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 5, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-62 recommends Do Not Water at 9% moisture, 6 °C, 00:00, rain forecast")
    void PW_62() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 6, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-63 recommends Do Not Water at 11% moisture, 26 °C, 11:59, rain forecast")
    void PW_63() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 26, true, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-64 recommends Critical Watering at 0% moisture, 24 °C, 12:00, no rain forecast")
    void PW_64() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 24, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(CRITICAL_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-65 recommends No Action at 41% moisture, 25 °C, 11:59, no rain forecast")
    void PW_65() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 25, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-66 recommends No Action at 11% moisture, 5 °C, 16:00, no rain forecast")
    void PW_66() {
        GreenhouseConditions conditions = new GreenhouseConditions(11, 5, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-67 recommends No Action at 39% moisture, 25 °C, 00:00, no rain forecast")
    void PW_67() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 25, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-68 recommends Do Not Water at 10% moisture, 6 °C, 12:00, rain forecast")
    void PW_68() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 6, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-69 recommends Do Not Water at 21% moisture, 6 °C, 15:59, rain forecast")
    void PW_69() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 6, true, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-70 recommends No Action at 40% moisture, 4 °C, 16:00, rain forecast")
    void PW_70() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 4, true, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-71 recommends No Action at 20% moisture, 4 °C, 11:59, no rain forecast")
    void PW_71() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 4, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-72 recommends Heavy Watering at 9% moisture, 26 °C, 11:59, no rain forecast")
    void PW_72() {
        GreenhouseConditions conditions = new GreenhouseConditions(9, 26, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(HEAVY_WATERING, recommendation);
    }

    @Test
    @DisplayName("PW-73 recommends No Action at 100% moisture, 6 °C, 15:59, no rain forecast")
    void PW_73() {
        GreenhouseConditions conditions = new GreenhouseConditions(100, 6, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-74 recommends No Action at 0% moisture, 5 °C, 00:00, no rain forecast")
    void PW_74() {
        GreenhouseConditions conditions = new GreenhouseConditions(0, 5, false, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-75 recommends No Action at 60% moisture, 5 °C, 16:00, no rain forecast")
    void PW_75() {
        GreenhouseConditions conditions = new GreenhouseConditions(60, 5, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-76 recommends No Action at 61% moisture, 5 °C, 00:00, rain forecast")
    void PW_76() {
        GreenhouseConditions conditions = new GreenhouseConditions(61, 5, true, LocalTime.of(0, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-77 recommends No Action at 21% moisture, 25 °C, 12:00, no rain forecast")
    void PW_77() {
        GreenhouseConditions conditions = new GreenhouseConditions(21, 25, false, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-78 recommends No Action at 40% moisture, 26 °C, 15:59, rain forecast")
    void PW_78() {
        GreenhouseConditions conditions = new GreenhouseConditions(40, 26, true, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-79 recommends Do Not Water at 39% moisture, 26 °C, 23:59, rain forecast")
    void PW_79() {
        GreenhouseConditions conditions = new GreenhouseConditions(39, 26, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-80 recommends Do Not Water at 20% moisture, 6 °C, 12:00, rain forecast")
    void PW_80() {
        GreenhouseConditions conditions = new GreenhouseConditions(20, 6, true, LocalTime.of(12, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-81 recommends No Action at 19% moisture, 4 °C, 16:00, no rain forecast")
    void PW_81() {
        GreenhouseConditions conditions = new GreenhouseConditions(19, 4, false, LocalTime.of(16, 0));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-82 recommends Do Not Water at 10% moisture, 24 °C, 23:59, rain forecast")
    void PW_82() {
        GreenhouseConditions conditions = new GreenhouseConditions(10, 24, true, LocalTime.of(23, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(DO_NOT_WATER, recommendation);
    }

    @Test
    @DisplayName("PW-83 recommends No Action at 59% moisture, 4 °C, 11:59, no rain forecast")
    void PW_83() {
        GreenhouseConditions conditions = new GreenhouseConditions(59, 4, false, LocalTime.of(11, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }

    @Test
    @DisplayName("PW-84 recommends No Action at 41% moisture, 24 °C, 15:59, no rain forecast")
    void PW_84() {
        GreenhouseConditions conditions = new GreenhouseConditions(41, 24, false, LocalTime.of(15, 59));

        Recommendation recommendation = conditions.recommend();

        assertEquals(NO_ACTION, recommendation);
    }
}
