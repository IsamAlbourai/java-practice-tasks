public class Task7 {
    public static void main(String[] args) {

        Integer a = 3;
        Integer b = 1;
        Integer c = 2;

        Boolean result;

        if (a + b == c) {
            result = true;
        } else if (a + c == b) {
            result = true;
        } else if (b + c == a) {
            result = true;
        } else {
            result = false;
        }

        System.out.println(result);
    }
}
