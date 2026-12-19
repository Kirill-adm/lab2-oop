import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class TableTest {
    @Test
    void tableIsFilledWithZeros() {
        Table table = new Table(2, 3);

        assertEquals(2, table.rows());
        assertEquals(3, table.cols());
        assertEquals(0, table.getValue(1, 2));
        assertEquals("0 0 0\n0 0 0", table.toString());
    }

    @Test
    void valueCanBeReadAfterWrite() {
        Table table = new Table(2, 2);
        table.setValue(0, 1, 7);
        table.setValue(1, 0, 9);

        assertEquals(7, table.getValue(0, 1));
        assertEquals(9, table.getValue(1, 0));
    }

    @Test
    void averageCountsAllCells() {
        Table table = new Table(2, 3);
        table.setValue(0, 0, 1);
        table.setValue(0, 1, 2);
        table.setValue(0, 2, 3);
        table.setValue(1, 0, 4);
        table.setValue(1, 1, 5);
        table.setValue(1, 2, 6);

        assertEquals(3.5, table.average());
        assertEquals("1 2 3\n4 5 6", table.toString());
        assertNotEquals("1 2 3 4 5 6", table.toString());
    }
}
