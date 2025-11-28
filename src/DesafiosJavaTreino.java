public class DesafiosJavaTreino {
    public static void main (String[] args){
        //MEDIA DOS ALUNOS;
        double nota1 = 6.4;
        int nota2 = 9;

        double resultado = (nota1 + nota2 / 5);

        System.out.println(resultado);


        // AGORA USAREMOS O (CHAR) & (STRING);

        // Completando...
        char letra = 'E';
        String nome = "rik";
        System.out.println(letra + nome);

        //AGORA USAREMOS NOVAMENTE DOUBLE E INT, SÓ QUE PREÇOS DOS PRODUTOS;

        double preçoProduto = 13.00;
        int quantidade = 10;
        double total = (preçoProduto * quantidade);
        String Mensagem = "o valor total da compra é R$:" + total;

        System.out.println(Mensagem);

        // AGORA USAREMOS CONVERSOS DE DOLARES E REAL;

        double valoresEmDolares = 20;
        double valorEmReais = valoresEmDolares * 5.36;
        System.out.printf("O valor em reis ficará: R$ %.2f%n", valorEmReais);

        //AGORA USAREMOS METÓDOS PARA APLICAÇÃO DE DESCONTO;

        double precoOriginal = 150.0;

        double percentualDesconto = 10.0;
        double valorDesconto = (percentualDesconto / 100.0) * precoOriginal;
        double novoPreco = precoOriginal - valorDesconto;

        System.out.println("Preço original: R$" + precoOriginal);
        System.out.println("Desconto: R$" + valorDesconto);
        System.out.println("Novo preço com desconto: R$" + novoPreco);

  }
}
