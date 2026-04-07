public class Task4 {
    public static void main(String[] args) {

        Integer n = 21;

        Boolean result;

        if (n % 20 == 1 || n % 20 == 2) {
            result = true;
        } else {
            result = false;
        }

        System.out.println(result);
    }
}
