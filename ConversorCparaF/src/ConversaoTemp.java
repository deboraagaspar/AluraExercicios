import java.util.Scanner;

public class ConversaoTemp {

    public static void main(String [] args) {
        System.out.println("CONVERSOR DE TEMPERATURA");
        System.out.println("Digite a temperatura da sua preferência em graus Celsius:");

        int temperaturaC;
        Scanner sc = new Scanner(System.in);
        temperaturaC = sc.nextInt();

        double tempFahrenheit = (temperaturaC * 1.8) + 32;

        System.out.println("O resultado da corvenção de C para F é " + tempFahrenheit);


    }

}
