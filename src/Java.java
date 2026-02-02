import java.time.LocalDate;
public class Java {
    static void main(String[] args) {
        int number = 10;
        double height = 1.93;
        float weight = 3.14f;
        char letter = 'A';
        boolean Start = true;
        String text = "Hello";

        int number1 = 10;
        int number2 = -7;
        System.out.println((number+number2)%3);
        System.out.println(number1*number2/number1);

        Start = (number1==number2);
        System.out.println(Start);

        Start = (number1- number2 > number1 || number2 - number1 <number2);
        System.out.println(Start);

        short BD = 2005;
        int ThisYear = LocalDate.now().getYear();
        System.out.println("chemi dabadebis welia " +BD + "  CHEMI ASAKIA " + (ThisYear - BD));


    }
}

























