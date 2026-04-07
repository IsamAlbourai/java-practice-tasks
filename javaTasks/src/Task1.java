public class Task1 {
    public static void main(String[] args) {

        int cigars = 50;
        boolean isWeekend = false;

        boolean result;

        if (isWeekend) {
            result = cigars >= 40;
        } else {
            result = cigars >= 40 && cigars <= 60;
        }

        System.out.println(result);
    }
}
