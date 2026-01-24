import java.util.Scanner;
public class LeitorPositivoNegativo {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um número: ");

        while (true) {
            int NumeroDigitado = leitura.nextInt();
            if (NumeroDigitado < 0) {
                System.out.println("Numero Negativo");
            }else {
                System.out.println("Número positivo");
            }

        }



    }

}
