import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    @Test
    void mainDemonstratesEveryTask() {
        ConsoleOutput output = new ConsoleOutput();

        output.start();
        Main.main(new String[0]);
        String text = output.stop();

        assertTrue(text.contains("Задание 1. Кнопка"));
        assertTrue(text.contains("Задание 2. Весы"));
        assertTrue(text.contains("Задание 3. Звонок"));
        assertTrue(text.contains("Задание 4. Чётные и нечётные числа"));
        assertTrue(text.contains("Задание 5. Таблица"));
        assertTrue(text.contains("Задание 6. Геометрия"));
        assertTrue(text.contains("average = 5.0"));
        assertTrue(text.contains("volume = "));
        assertTrue(text.contains("Radius must be greater than 0"));
        assertTrue(text.contains("Width and height must be greater than 0"));
        assertTrue(text.contains("Height must be greater than 0"));
    }
}
