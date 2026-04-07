public class Task15 {
    public static void main(String[] args) {

        Integer a = 10;
        Integer b = 13;

        Integer result;

        if ((a >= 13 && a <= 19) || (b >= 13 && b <= 19)) {
            result = 19;
        } else {
            result = a + b;
        }

        System.out.println(result);
    }
}
