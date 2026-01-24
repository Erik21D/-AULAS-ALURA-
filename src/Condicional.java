public class Condicional {
    static void main(String[] args) {
        int anoDeLançamento = 1990;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoDoPlano = "plus";

        if (anoDeLançamento >= 2022) {
            System.out.println("Lançamentos que o público está aprovando!");


        } else {
            System.out.println("Filme retrô que vale apena assistir!");
        }
        if (incluidoNoPlano == true && tipoDoPlano.equals("plus")) {
            System.out.println("O filme está disponivel.");

        } else {
            System.out.println("Este filme necessita da assinatura.");
        }
    }

}
