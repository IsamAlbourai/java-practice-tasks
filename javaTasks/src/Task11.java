public class Task11 {
    public static void main(String[] args) {

        Integer you = 5;
        Integer date = 10;

        Integer result;

        if (you <= 2 || date <= 2) {
            result = 0;
        } else if (you >= 8 || date >= 8) {
            result = 2;
        } else {
            result = 1;
        }

        System.out.println(result);
    }
}
