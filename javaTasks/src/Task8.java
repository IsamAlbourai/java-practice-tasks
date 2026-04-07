public class Task8 {
    public static void main(String[] args) {

        Integer a = 23;
        Integer b = 19;
        Integer c = 13;

        Boolean result;

        if (a % 10 == b % 10) {
            result = true;
        } else if (a % 10 == c % 10) {
            result = true;
        } else if (b % 10 == c % 10) {
            result = true;
        } else {
            result = false;
        }

        System.out.println(result);
    }
}
