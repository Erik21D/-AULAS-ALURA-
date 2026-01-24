import java.util.Scanner;

public class ParOuImpar {
    static void main(String[] args) {
        Scanner EscritorNi = new Scanner(System.in);
        System.out.println("!Caso queira parar digite o algarismo 0");
        while (true) {
        System.out.print("Olá, por favor digite um número (INTEIRO): ");

        int NumeroInt = EscritorNi.nextInt();

            if (NumeroInt == 0) {break;} //encerra o loop...

            if (NumeroInt % 2 == 0) System.out.println("O número é Par!!!");
            else {
                System.out.println("O número é Impar rsrs");
            }
        }

    }
}
