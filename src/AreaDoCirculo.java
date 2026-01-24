import java.util.Scanner;

public class AreaDoCirculo {
    public static void main(String[] args) {

        Scanner opc = new Scanner(System.in);

        boolean quadradoFeito = false;
        boolean circuloFeito = false;

        System.out.println("Olá usuário!");
        System.out.println("Você deve calcular a área do quadrado e do círculo (1 vez cada).");

        while (!quadradoFeito || !circuloFeito) {

            System.out.println("\nEscolha uma opção disponível:");

            if (!quadradoFeito) {
                System.out.println("1 - Calcular área do quadrado");
            }

            if (!circuloFeito) {
                System.out.println("2 - Calcular área do círculo");
            }

            int escolha = opc.nextInt();

            if (escolha == 1 && !quadradoFeito) {

                System.out.print("Digite o lado do quadrado: ");
                double lado = opc.nextDouble();

                double areaQuadrado = lado * lado;
                System.out.println("Área do quadrado: " + areaQuadrado);

                quadradoFeito = true;
                System.out.println("Cálculo do quadrado concluído.");

            } else if (escolha == 2 && !circuloFeito) {

                System.out.print("Digite o raio do círculo: ");
                double raio = opc.nextDouble();

                double areaCirculo = Math.PI * raio * raio;
                System.out.println("Área do círculo: " + areaCirculo);

                circuloFeito = true;
                System.out.println("Cálculo do círculo concluído.");

            } else {
                System.out.println("Opção inválida ou cálculo já realizado.");
            }
        }

        System.out.println("\nTodos os cálculos foram realizados. Programa encerrado.");
        opc.close();
    }
}