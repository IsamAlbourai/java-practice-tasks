public class Task9 {
    public static void main(String[] args) {

        Integer a = 6;
        Integer b = 2;

        Integer result;

        if (a == b) {
            result = 0;
        } else if (a % 5 == b % 5) {
            if (a < b) {
                result = a;
            } else {
                result = b;
            }
        } else {
            if (a > b) {
                result = a;
            } else {
                result = b;
            }
        }

        System.out.println(result);
    }
}