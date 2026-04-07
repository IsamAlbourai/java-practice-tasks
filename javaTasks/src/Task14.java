public class Task14 {
    public static void main(String[] args) {

        Integer n = 15;

        Boolean divisibleBy3 = n % 3 == 0;
        Boolean divisibleBy5 = n % 5 == 0;

        Boolean result;

        if ((divisibleBy3 && !divisibleBy5) || (!divisibleBy3 && divisibleBy5)) {
            result = true;
        } else {
            result = false;
        }

        System.out.println(result);
    }
}