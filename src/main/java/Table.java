public class Table {
    private final int[][] values;

    public Table(int rows, int cols) {
        values = new int[rows][cols];
    }

    public int getValue(int row, int col) {
        return values[row][col];
    }

    public void setValue(int row, int col, int value) {
        values[row][col] = value;
    }

    public int rows() {
        return values.length;
    }

    public int cols() {
        return values[0].length;
    }

    public double average() {
        int sum = 0;

        for (int[] row : values) {
            for (int value : row)
                sum += value;
        }

        return (double) sum / (rows() * cols());
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (int row = 0; row < rows(); row++) {
            for (int col = 0; col < cols(); col++) {
                if (col > 0)
                    result.append(" ");

                result.append(values[row][col]);
            }

            if (row < rows() - 1)
                result.append("\n");
        }

        return result.toString();
    }
}
