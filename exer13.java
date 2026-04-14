package Lista3_Se;

import java.util.Scanner;

public class exer13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque um ano:");
        int ano = sc.nextInt();
        if (ano % 4 == 0 && ano % 100 != 0) {
            System.out.println("É ano bissexto");
        } else {
            System.out.println("é normal");
        }

    }
}
