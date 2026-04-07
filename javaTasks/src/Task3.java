public class Task3 {
    public static void main(String[] args) {

        Integer a = 1;
        Integer b = 5;

        Boolean result;

        if (a == 6) {
            result = true;
        } else if (b == 6) {
            result = true;
        } else if (a + b == 6) {
            result = true;
        } else if (a - b == 6 || b - a == 6) {
            result = true;
        } else {
            result = false;
        }

        System.out.println(result);
    }
}
