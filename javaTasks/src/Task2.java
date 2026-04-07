public class Task2 {
    public static void main(String[] args) {

        Integer speed = 65;
        Boolean isBirthday = true;

        Integer noTicketLimit = 60;
        Integer smallTicketLimit = 80;

        if (isBirthday) {
            noTicketLimit += 5;
            smallTicketLimit += 5;
        }

        Integer result;

        if (speed <= noTicketLimit) {
            result = 0;
        } else if (speed <= smallTicketLimit) {
            result = 1;
        } else {
            result = 2;
        }

        System.out.println(result);
    }
}
