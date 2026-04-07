public class Task6 {
    public static void main(String[] args) {

        Integer tea = 20;
        Integer candy = 6;

        Integer result;

        if (tea < 5 || candy < 5) {
            result = 0;
        } else if (tea >= 2 * candy || candy >= 2 * tea) {
            result = 2;
        } else {
            result = 1;
        }

        System.out.println(result);
    }
}
