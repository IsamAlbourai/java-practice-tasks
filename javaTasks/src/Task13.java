public class Task13 {
    public static void main(String[] args) {

        Integer n = 11;
        Boolean outsideMode = true;

        Boolean result;

        if (outsideMode) {
            if (n <= 1 || n >= 10) {
                result = true;
            } else {
                result = false;
            }
        } else {
            if (n >= 1 && n <= 10) {
                result = true;
            } else {
                result = false;
            }
        }

        System.out.println(result);
    }
}
