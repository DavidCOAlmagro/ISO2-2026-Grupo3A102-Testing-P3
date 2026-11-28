package es.uclm.iso2.irrigation.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import es.uclm.iso2.irrigation.domain.Recommendation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Checks how the irrigation console interprets the rain forecast answers in the Step 3 test plan. */
class IrrigationConsoleTest {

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
}
