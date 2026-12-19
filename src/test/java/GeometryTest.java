import exceptions.IncorrectHeightException;
import exceptions.IncorrectRadiusException;
import exceptions.IncorrectSideException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import geometry3d.Cylinder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GeometryTest {
    private static final double EPS = 1e-9;

    @Test
    void circleAreaAndPerimeter() {
        Figure circle = new Circle(3);

        assertEquals(28.2743338823, circle.area(), 1e-6);
        assertEquals(18.8495559215, circle.perimeter(), 1e-6);
        assertEquals("Circle{radius=3.0}", circle.toString());
    }

    @Test
    void rectangleAreaAndPerimeter() {
        Figure rectangle = new Rectangle(2, 5);

        assertEquals(10, rectangle.area(), EPS);
        assertEquals(14, rectangle.perimeter(), EPS);
        assertEquals("Rectangle{width=2.0, height=5.0}", rectangle.toString());
    }

    @Test
    void cylinderVolumeUsesBaseArea() {
        Cylinder cylinder = new Cylinder(new Rectangle(2, 5), 3);

        assertEquals(30, cylinder.volume(), EPS);
        assertEquals(3, cylinder.getHeight(), EPS);
    }

    @Test
    void incorrectSizesThrowOwnExceptions() {
        IncorrectRadiusException radius = assertThrows(IncorrectRadiusException.class, () -> new Circle(0));
        IncorrectSideException side = assertThrows(IncorrectSideException.class, () -> new Rectangle(2, -1));
        IncorrectHeightException height = assertThrows(IncorrectHeightException.class,
                () -> new Cylinder(new Rectangle(2, 5), 0));

        assertEquals("Radius must be greater than 0", radius.getMessage());
        assertEquals("Width and height must be greater than 0", side.getMessage());
        assertEquals("Height must be greater than 0", height.getMessage());
    }

    @Test
    void ownExceptionsAreIllegalArgumentExceptions() {
        assertTrue(new IncorrectRadiusException() instanceof IllegalArgumentException);
        assertTrue(new IncorrectSideException() instanceof IllegalArgumentException);
        assertTrue(new IncorrectHeightException() instanceof IllegalArgumentException);
    }
}
