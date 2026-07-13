import java.util.Random;
import java.lang.System;
import java.util.Scanner;
7
public class Main {
    public static void main(String[] args) {

        // O usuario deve tentar só até 5 vezes
        // tenho que fazer a contagem de tentativas
        // colocar "game over" se quiser reiniciar o o jogo digite start, algo assim;
        // colocar condicionais pra ver se foi ate 5 vezes (for)
        // também comparar se o palpite é maior ou menor q o n aleatório e dizer
        // se acertar "you win" quer jogar novamente? e pedir o start tmb

        int tentativas = 0;
        boolean acerto = false;

        Random aleatorio = new Random();
        int numero = aleatorio.nextInt(100);

        while (tentativas < 5 && acerto == false)  {

            System.out.println("Dê um palpite de 0 a 100: ");
            Scanner sc = new Scanner(System.in);
            int palpite = sc.nextInt();

            if (numero != palpite ) {
                tentativas++;

                if (palpite > numero) {
                    System.out.println("O seu palpite é maior do que o número gerado!");
                } else if (palpite < numero) {
                    System.out.println("Seu palpite é menor que o número gerado!");
                }
            } else {
                acerto = true;
                System.out.println("You win!");
                while (true) {
                    System.out.println("Quer jogar novamente? (digite 1 para sim e 0 para não)!");
                    int resposta = sc.nextInt();
                    if (resposta == 1) {
                        acerto = false;
                        tentativas = 0;
                        break;
                    } else if (resposta == 0 ) {
                        break;
                    } else {
                        System.out.println("[ERRO[] Digite apenas 0 ou 1");
                    }


                }


            }

        }
        if (!acerto) {
            System.out.println("Game Over!!!");
        }



    }
}