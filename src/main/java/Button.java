public class Button {
    private int clickCount;

    public void click() {
        clickCount++;
        System.out.println(clickCount);
    }

    public int getClickCount() {
        return clickCount;
    }
}
