import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ButtonTest {
    @Test
    void clickPrintsCount() {
        ConsoleOutput output = new ConsoleOutput();
        Button button = new Button();

        output.start();
        button.click();
        button.click();
        button.click();

        assertEquals("1\n2\n3", output.stop());
    }

    @Test
    void countStartsFromZero() {
        Button button = new Button();

        assertEquals(0, button.getClickCount());
    }
}
