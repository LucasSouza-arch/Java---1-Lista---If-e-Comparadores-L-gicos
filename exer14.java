package Lista3_Se;

import java.util.Scanner;

public class exer14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite sua nota");
        int nota = sc.nextInt();
        if (nota >= 7) {
            System.out.println("aluno aprovado");
        } else if (nota < 7) {
            System.out.println("aluno reprovado");
        }

    }
}
