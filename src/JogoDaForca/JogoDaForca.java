package JogoDaForca;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class JogoDaForca {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        ArrayList<String> palavras = new ArrayList<>();

        // ===== LEITURA DO ARQUIVO EM RESOURCES =====
        try {
            Scanner arquivo = new Scanner(
                    JogoDaForca.class
                            .getClassLoader()
                            .getResourceAsStream("palavras.txt")
            );

            while (arquivo.hasNextLine()) {
                palavras.add(arquivo.nextLine().toUpperCase());
            }

            arquivo.close();

        } catch (Exception e) {
            System.out.println("Erro ao carregar o arquivo palavras.txt");
            sc.close();
            return;
        }

        // ===== SORTEIO DA PALAVRA =====
        String palavraSecreta = palavras.get(random.nextInt(palavras.size()));
        char[] progresso = new char[palavraSecreta.length()];
        int tentativas = 6;
        boolean venceu = false;

        for (int i = 0; i < progresso.length; i++) {
            progresso[i] = '_';
        }

        // ===== LOOP DO JOGO =====
        while (tentativas > 0 && !venceu) {
            System.out.println("\nPalavra: " + String.valueOf(progresso));
            System.out.println("Tentativas restantes: " + tentativas);
            System.out.print("Digite uma letra ou a palavra inteira: ");

            String entrada = sc.next().toUpperCase();

            if (!entrada.matches("[A-Z]+")) {
                System.out.println("Digite apenas letras.");
                continue;
            }

            // CHUTE DA PALAVRA
            if (entrada.length() > 1) {
                if (entrada.equals(palavraSecreta)) {
                    venceu = true;
                    break;
                } else {
                    tentativas--;
                    System.out.println("Palavra errada!");
                    continue;
                }
            }

            // CHUTE DE LETRA
            char letra = entrada.charAt(0);
            boolean acertou = false;

            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra) {
                    progresso[i] = letra;
                    acertou = true;
                }
            }

            if (!acertou) {
                tentativas--;
                System.out.println("Letra errada!");
            }

            // VERIFICA VITÓRIA
            venceu = true;
            for (char c : progresso) {
                if (c == '_') {
                    venceu = false;
                    break;
                }
            }
        }

        // ===== RESULTADO FINAL =====
        if (venceu) {
            System.out.println("\nParabéns! Você venceu!");
            System.out.println("Palavra: " + palavraSecreta);
        } else {
            System.out.println("\nVocê perdeu!");
            System.out.println("Palavra correta: " + palavraSecreta);
        }

        sc.close();
    }
}
