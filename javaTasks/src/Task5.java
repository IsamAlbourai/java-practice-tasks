public class Task5 {
    public static void main(String[] args) {

        Integer num = 19;

        Boolean result;

        Integer remainder = num % 10;

        if (remainder == 0 || remainder == 1 || remainder == 2 || remainder == 8 || remainder == 9) {
            result = true;
        } else {
            result = false;
        }

        System.out.println(result);
    }
}