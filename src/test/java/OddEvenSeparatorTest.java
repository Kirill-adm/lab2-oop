import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OddEvenSeparatorTest {
    @Test
    void evenAndOddKeepInsertionOrder() {
        ConsoleOutput output = new ConsoleOutput();
        OddEvenSeparator separator = new OddEvenSeparator();
        separator.addNumber(3);
        separator.addNumber(8);
        separator.addNumber(1);
        separator.addNumber(4);
        separator.addNumber(7);

        output.start();
        separator.even();
        assertEquals("8 4", output.stop());

        output.start();
        separator.odd();
        assertEquals("3 1 7", output.stop());
    }

    @Test
    void emptySeparatorPrintsEmptyLines() {
        ConsoleOutput output = new ConsoleOutput();
        OddEvenSeparator separator = new OddEvenSeparator();

        output.start();
        separator.even();
        separator.odd();

        assertEquals("", output.stop());
    }
}
