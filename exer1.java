package Lista3_Se;

import java.util.Scanner;

public class exer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int salario;
        System.out.println("digite seu salario");
        salario = sc.nextInt();
        if (salario > 2000) {
            System.out.println("salario alto");
        } else {System.out.println("salario baixo");
    }
}
}