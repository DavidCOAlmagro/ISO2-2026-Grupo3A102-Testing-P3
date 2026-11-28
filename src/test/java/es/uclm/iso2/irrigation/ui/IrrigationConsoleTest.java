package es.uclm.iso2.irrigation.ui;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import es.uclm.iso2.irrigation.domain.Recommendation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Checks recommendations, input retries and end-of-input handling in the Step 3 test plan. */
class IrrigationConsoleTest {

    private static final String HEAVY_WATERING_OUTPUT = "Recommendation: Heavy Watering";
    private static final String DO_NOT_WATER_OUTPUT = "Recommendation: Do Not Water";
    private static final String END_OF_INPUT_OUTPUT = "No more input";

    @Test
    @DisplayName("EG-06 interprets y as a rain forecast and returns Do Not Water")
    void eg06() {
        ByteArrayInputStream input = new ByteArrayInputStream("30\n30\ny\n11:00\n"
                .getBytes(StandardCharsets.UTF_8));
        try (PrintStream output = new PrintStream(new ByteArrayOutputStream(), false, StandardCharsets.UTF_8)) {
            IrrigationConsole console = new IrrigationConsole(input, output);

            Recommendation recommendation = console.run();

            assertEquals(Recommendation.DO_NOT_WATER, recommendation);
        }
    }

    @Test
    @DisplayName("EG-07 interprets n as no rain forecast and returns Light Watering")
    void eg07() {
        ByteArrayInputStream input = new ByteArrayInputStream("30\n30\nn\n11:00\n"
                .getBytes(StandardCharsets.UTF_8));
        try (PrintStream output = new PrintStream(new ByteArrayOutputStream(), false, StandardCharsets.UTF_8)) {
            IrrigationConsole console = new IrrigationConsole(input, output);

            Recommendation recommendation = console.run();

            assertEquals(Recommendation.LIGHT_WATERING, recommendation);
        }
    }

    @Test
    @DisplayName("CON-01 prints and returns Heavy Watering for the example reading")
    void con01() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n30\nn\n9:30\n", output);

        assertEquals(Recommendation.HEAVY_WATERING, recommendation);
        assertOutputInOrder(output, HEAVY_WATERING_OUTPUT);
    }

    @Test
    @DisplayName("CON-02 reports a nonnumeric reading and retries")
    void con02() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("abc\n15\n30\nn\n9:30\n", output);

        assertEquals(Recommendation.HEAVY_WATERING, recommendation);
        assertOutputInOrder(output, "is not a number", HEAVY_WATERING_OUTPUT);
    }

    @Test
    @DisplayName("CON-03 reports an invalid rain forecast answer and retries")
    void con03() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n30\nmaybe\ny\n9:30\n", output);

        assertEquals(Recommendation.DO_NOT_WATER, recommendation);
        assertOutputInOrder(output, "Answer y or n.", DO_NOT_WATER_OUTPUT);
    }

    @Test
    @DisplayName("CON-04 reports 24:00 as an invalid time and retries")
    void con04() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n30\nn\n24:00\n9:30\n", output);

        assertEquals(Recommendation.HEAVY_WATERING, recommendation);
        assertOutputInOrder(output, "is not a time", HEAVY_WATERING_OUTPUT);
    }

    @Test
    @DisplayName("CON-05 reports out-of-range moisture and accepts a new reading")
    void con05() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("101\n30\nn\n9:30\n15\n30\nn\n9:30\n", output);

        assertEquals(Recommendation.HEAVY_WATERING, recommendation);
        assertOutputInOrder(output, "Invalid data:", "Please enter the data again.", HEAVY_WATERING_OUTPUT);
    }

    @Test
    @DisplayName("CON-06 reports the end of input before moisture")
    void con06() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("", output);

        assertNull(recommendation);
        assertOutputInOrder(output, END_OF_INPUT_OUTPUT);
    }

    @Test
    @DisplayName("CON-07 reports the end of input before temperature")
    void con07() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n", output);

        assertNull(recommendation);
        assertOutputInOrder(output, END_OF_INPUT_OUTPUT);
    }

    @Test
    @DisplayName("CON-08 reports the end of input before the rain forecast")
    void con08() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n30\n", output);

        assertNull(recommendation);
        assertOutputInOrder(output, END_OF_INPUT_OUTPUT);
    }

    @Test
    @DisplayName("CON-09 reports the end of input before the time")
    void con09() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n30\nn\n", output);

        assertNull(recommendation);
        assertOutputInOrder(output, END_OF_INPUT_OUTPUT);
    }

    @Test
    @DisplayName("CON-10 accepts all six rain forecast spellings")
    void con10() {
        assertAll(
                () -> assertRainAnswer("yes", Recommendation.DO_NOT_WATER, DO_NOT_WATER_OUTPUT),
                () -> assertRainAnswer("YES", Recommendation.DO_NOT_WATER, DO_NOT_WATER_OUTPUT),
                () -> assertRainAnswer("Y", Recommendation.DO_NOT_WATER, DO_NOT_WATER_OUTPUT),
                () -> assertRainAnswer("no", Recommendation.HEAVY_WATERING, HEAVY_WATERING_OUTPUT),
                () -> assertRainAnswer("NO", Recommendation.HEAVY_WATERING, HEAVY_WATERING_OUTPUT),
                () -> assertRainAnswer("N", Recommendation.HEAVY_WATERING, HEAVY_WATERING_OUTPUT));
    }

    private void assertRainAnswer(String answer, Recommendation expected, String expectedOutput) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        Recommendation recommendation = runConsole("15\n30\n" + answer + "\n9:30\n", output);

        String printed = output.toString(StandardCharsets.UTF_8);
        assertAll("Rain forecast answer '" + answer + "'",
                () -> assertEquals(expected, recommendation),
                () -> assertTrue(printed.contains(expectedOutput),
                        () -> "Expected '" + expectedOutput + "' in output:\n" + printed));
    }

    private Recommendation runConsole(String lines, ByteArrayOutputStream output) {
        ByteArrayInputStream input = new ByteArrayInputStream(lines.getBytes(StandardCharsets.UTF_8));
        try (PrintStream printer = new PrintStream(output, false, StandardCharsets.UTF_8)) {
            return new IrrigationConsole(input, printer).run();
        }
    }

    private void assertOutputInOrder(ByteArrayOutputStream output, String... fragments) {
        String printed = output.toString(StandardCharsets.UTF_8);
        int offset = 0;
        for (String fragment : fragments) {
            int position = printed.indexOf(fragment, offset);
            assertTrue(position >= 0, () -> "Missing or out-of-order fragment '" + fragment
                    + "' in output:\n" + printed);
            offset = position + fragment.length();
        }
    }
}
