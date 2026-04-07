import java.util.Scanner;

public class exercicios {
    //ex1 caucule a area do retângulo
    public static double calcularAR(double base, double altura ){
        return( base * altura);
    }
    //ex2 verificar se é par
    public static boolean ehpar(int num) {
        return (num % 2 == 0);//retorna true se par e false se impar
    }
    //ex3 conversor de temperatura
    public static float convtemp(float celcius){
        return (celcius *1.8f +32);
    }
    //ex4 sist.notas
    public static String avaliacoes(float media){
        if(media >=6){
            return "Aprovado";
        }
        else if(media >=4){
            return "Recuperação";
        }
        else return "Reprovado";
    }
    public static void main(String args[]) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Escolha qual programa deseja usar ");
        System.out.println("Digite 1 para calcular a área do retângulo e se sua base é par");
        System.out.println("Digite 2 para converter graus celcius em farenheit");
        System.out.println("Digite 3 para dizer se um aluno foi reprovado, aprovado ou esta de recuperação");
        String opcao = entrada.next();

        switch (opcao) {

            //ex1 e ex2
            case"1":
            System.out.println("Informe a base");
            double base = entrada.nextDouble();
            System.out.println("Informe a altura");
            double altura = entrada.nextDouble();
            if (base != altura) {
                System.out.println("A área do retângulo é = " + calcularAR(base, altura));

                System.out.println("Vamos verificar se a base do retangulo é par");
                if (ehpar((int) base)) {//tranforma o double de antes em int
                    System.out.println("A base é par");
                } else System.out.println("A base é impar");
            } else System.out.println("Valores inválidos, base e altura não podem ter valores iguais");
            break;

            //ex3
            case"2":
                System.out.println("Informe a temperatura em celsius");
                float celsius = entrada.nextFloat();
                System.out.println("Temperatura em Farenheit " +convtemp(celsius));
                break;

            //ex4
            case"3":
                System.out.println("Informe a media do aluno");
                float media= entrada.nextFloat();
                System.out.println("Situação do aluno "+avaliacoes(media));

        }
    }


}
