public class DesafioTemperatura {
    public static void main(String[] args) {
        double temperaturaEmGrausCelsius = 30.4;
        double  temperaturaEmFahrenheit = (temperaturaEmGrausCelsius * 1.8) + 32;

        String Mensagem = String.format("A temperatura de %f Celsius é equivalente a %f Fahrenheit");
        System.out.println(Mensagem);
        int temperaturaEmFahrenhaitInteira = (int) temperaturaEmFahrenheit;
        System.out.println("A temperatura em Fahrenhait inteira é: " + temperaturaEmFahrenhaitInteira);

    }
}
