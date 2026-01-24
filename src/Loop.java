import java.util.Scanner;
public class Loop {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double médiaAvaliação = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
        System.out.println("Diga sua avaliação para o filme ");
        nota = leitura.nextDouble();
        médiaAvaliação += nota;
        }

        System.out.printf("Media de avaliações ficaram: %.1f estrelas", + médiaAvaliação/3);


    }
}