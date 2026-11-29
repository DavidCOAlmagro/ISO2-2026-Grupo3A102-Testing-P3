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
}
