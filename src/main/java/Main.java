import exceptions.IncorrectHeightException;
import exceptions.IncorrectRadiusException;
import exceptions.IncorrectSideException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry3d.Cylinder;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1. Кнопка");
        Button button = new Button();
        button.click();
        button.click();
        button.click();

        System.out.println();
        System.out.println("Задание 2. Весы");
        Balance balance = new Balance();
        balance.addLeft(3);
        balance.addRight(3);
        balance.result();
        balance.addRight(2);
        balance.result();
        balance.addLeft(5);
        balance.result();

        System.out.println();
        System.out.println("Задание 3. Звонок");
        Bell bell = new Bell();
        bell.sound();
        bell.sound();
        bell.sound();
        bell.sound();

        System.out.println();
        System.out.println("Задание 4. Чётные и нечётные числа");
        OddEvenSeparator separator = new OddEvenSeparator();
        separator.addNumber(3);
        separator.addNumber(8);
        separator.addNumber(1);
        separator.addNumber(4);
        separator.addNumber(7);
        separator.even();
        separator.odd();

        System.out.println();
        System.out.println("Задание 5. Таблица");
        Table table = new Table(3, 3);
        int value = 1;

        for (int row = 0; row < table.rows(); row++) {
            for (int col = 0; col < table.cols(); col++) {
                table.setValue(row, col, value);
                value++;
            }
        }

        System.out.println(table);
        System.out.println("average = " + table.average());

        System.out.println();
        System.out.println("Задание 6. Геометрия");
        Figure circle = new Circle(3);
        System.out.println(circle);
        System.out.println("area = " + circle.area());
        System.out.println("perimeter = " + circle.perimeter());

        Figure rectangle = new Rectangle(2, 5);
        System.out.println(rectangle);
        System.out.println("area = " + rectangle.area());
        System.out.println("perimeter = " + rectangle.perimeter());

        Cylinder cylinder = new Cylinder(circle, 10);
        System.out.println(cylinder);
        System.out.println("volume = " + cylinder.volume());

        try {
            new Circle(0);
        } catch (IncorrectRadiusException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Rectangle(-1, 4);
        } catch (IncorrectSideException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Cylinder(rectangle, 0);
        } catch (IncorrectHeightException e) {
            System.out.println(e.getMessage());
        }
    }
}
