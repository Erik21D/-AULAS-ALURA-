import java.util.Random;
import java.util.Scanner;

    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100);
        int palpite;

        System.out.println("Bem-vindo ao jogo de adivinhação!");
        System.out.println("Você tem APENAS 5 tentativas para acertar o número.");
        System.out.println("Boa sorte!\n");

        for (int tentativa = 1; tentativa <= 5; tentativa++) {

            System.out.println("Tentativa " + tentativa + ": Digite um número entre 0 e 100");
            palpite = leitura.nextInt();

            if (palpite == numeroSecreto) {
                System.out.println("Parabéns! Você acertou o número!");
                break;
            } else if (palpite > numeroSecreto) {
                System.out.println("O número digitado é MAIOR que o número secreto.");
            } else {
                System.out.println("O número digitado é MENOR que o número secreto.");
            }

            if (tentativa == 5) {
                System.out.println("Você perdeu! O número secreto era: " + numeroSecreto);
            }
        }
    }



