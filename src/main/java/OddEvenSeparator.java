import java.util.ArrayList;
import java.util.List;

public class OddEvenSeparator {
    private final List<Integer> numbers = new ArrayList<>();

    public void addNumber(int number) {
        numbers.add(number);
    }

    public void even() {
        StringBuilder result = new StringBuilder();

        for (int number : numbers) {
            if (number % 2 == 0)
                append(result, number);
        }

        System.out.println(result);
    }

    public void odd() {
        StringBuilder result = new StringBuilder();

        for (int number : numbers) {
            if (number % 2 != 0)
                append(result, number);
        }

        System.out.println(result);
    }

    private void append(StringBuilder result, int number) {
        if (result.length() > 0)
            result.append(" ");

        result.append(number);
    }
}
