import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BalanceTest {
    @Test
    void resultShowsHeavierSide() {
        ConsoleOutput output = new ConsoleOutput();
        Balance balance = new Balance();
        balance.addLeft(3);
        balance.addRight(3);

        output.start();
        balance.result();
        balance.addRight(2);
        balance.result();
        balance.addLeft(5);
        balance.result();

        assertEquals("=\nR\nL", output.stop());
    }

    @Test
    void weightsAreSummed() {
        Balance balance = new Balance();
        balance.addLeft(2);
        balance.addLeft(3);
        balance.addRight(4);

        assertEquals(5, balance.getLeftWeight());
        assertEquals(4, balance.getRightWeight());
    }
}
