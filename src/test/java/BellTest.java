import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BellTest {
    @Test
    void soundAlternatesDingAndDong() {
        ConsoleOutput output = new ConsoleOutput();
        Bell bell = new Bell();

        output.start();
        bell.sound();
        bell.sound();
        bell.sound();
        bell.sound();

        assertEquals("ding\ndong\nding\ndong", output.stop());
    }
}
