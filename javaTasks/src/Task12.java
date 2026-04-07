public class Task12 {
    public static void main(String[] args) {

        Integer a = 9;
        Integer b = 4;

        Integer sum = a + b;
        Integer result;

        if (sum >= 10 && sum <= 19) {
            result = 20;
        } else {
            result = sum;
        }

        System.out.println(result);
    }
}