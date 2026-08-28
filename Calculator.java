public class Calculator {

    public String classifyNumbers(int[] numbers) {

        int positive = 0;
        int negative = 0;

        // Vòng lặp
        for (int i = 0; i < numbers.length; i++) {

            // Lệnh rẽ nhánh
            if (numbers[i] > 0) {
                positive++;
            } else if (numbers[i] < 0) {
                negative++;
            }
        }

        // Lệnh rẽ nhánh
        if (positive > negative) {
            return "More positive";
        } else if (negative > positive) {
            return "More negative";
        } else {
            return "Equal";
        }
    }
}