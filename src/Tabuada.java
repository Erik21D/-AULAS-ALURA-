import java.util.Scanner;
public class Tabuada {
    static void main(String[] args) {
    Scanner seletor = new Scanner(System.in);
        System.out.println("Este programa monta a tabuada do seu número desejado");
        System.out.println("Basta digitar o número abaixo:");
        int ne = seletor.nextInt();
        // ne = Número Escolhido

        int valorInicial  = 0;
        for (int contador  = valorInicial; contador <= 10; contador++){
            System.out.println("O número: "+ne + " Mutiplicado por " +  contador + " é " + ne * contador);
        }

    }
}
