package Lista3_Se;

import java.util.Scanner;

public class exer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque sua idade:");
        int idade = sc.nextInt();
        if (idade < 18) {
            System.out.println("menor de idade");
        } else {
            System.out.println("maior de idade");
        }

    }
}
