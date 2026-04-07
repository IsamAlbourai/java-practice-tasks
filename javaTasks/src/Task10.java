public class Task10 {
    public static void main(String[] args) {

        Integer a = 6;
        Integer b = 1;
        Integer c = 4;

        Integer ab = a + b;
        Integer bc = b + c;
        Integer ac = a + c;

        Integer result;

        if (ab == 10 || bc == 10 || ac == 10) {
            result = 10;
        } else if (ab == bc + 10 || ab == ac + 10) {
            result = 5;
        } else {
            result = 0;
        }

        System.out.println(result);
    }
}
