package Comparacao;

import java.util.Scanner;

public class comparacao {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite dois números inteiros:");

        int primeiro = scanner.nextInt();
        int segundo = scanner.nextInt();

        if (primeiro > segundo) {
            System.out.println("O maior número é: " + primeiro);
        } else if (primeiro < segundo) {
            System.out.println("O maior número é: " + segundo);
        } else if (primeiro == segundo) {
            System.out.println("Os números são iguais!");
        } else {
            System.out.println("Digite dois valores válidos");
        }
    }
}
