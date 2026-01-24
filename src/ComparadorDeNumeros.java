import java.util.Scanner;
public class ComparadorDeNumeros {
    public static void main(String[] args) {
        Scanner Comp = new Scanner(System.in);
        System.out.println("Digite dois números inteiros: ");

        int NumeroInteiro1 = Comp.nextInt();
        int NumeroInteiro2 = Comp.nextInt();

        if (NumeroInteiro1 == NumeroInteiro2) {
            System.out.println("Os números são iguais!!!");
        }else {
            System.out.println("Os números são diferentes");
        }
        if (NumeroInteiro1 < NumeroInteiro2) {
            System.out.println("O primeiro número é menor que o segundo...");
        } else if (NumeroInteiro1 > NumeroInteiro2) {
            System.out.println("O primeiro número é maior que o segundo...");
        } else {
            System.out.println("Os números são equivalentes...");
        }

        Comp.close();


    }


}


