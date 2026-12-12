
public class Ugly {

    static int calculateRepeatedValue(int number, int repetitions) {
        int result = 0;

        for (int i = 0; i < repetitions; i++) {
            if (number % 2 == 0) {
                result += number;
            } else {
                result -= number;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(calculateRepeatedValue(3, 4));
    }
}
