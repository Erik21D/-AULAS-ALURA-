import java.util.Scanner;
import java.math.BigInteger;

public class CalculoFactorial {
    public static void main(String[] args) {

        Scanner numeroPCalculo = new Scanner(System.in);

        System.out.println("Olá user, esse programa realiza o cálculo do valor fatorial.");
        System.out.print("Digite o número desejado: ");

        int Algarismo = numeroPCalculo.nextInt();

        BigInteger calculo = BigInteger.ONE;

        for (int i = Algarismo; i >= 1; i--) {
            calculo = calculo.multiply(BigInteger.valueOf(i));
        }

        System.out.println("O fatorial de " + Algarismo + " é:");
        System.out.println(calculo);
    }
}
