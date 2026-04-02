import java.util.Scanner;

class Contador {

    public static void main(String[] args) {

        Scanner terminal = new Scanner(System.in);

        System.out.println("Digite o primeiro parâmetro");
        int parametroUm = terminal.nextInt();

        System.out.println("Digite o segundo parâmetro");
        int parametroDois = terminal.nextInt();

        if (parametroUm > parametroDois) {
            System.out.println("O segundo parâmetro deve ser maior que o primeiro");
        } else {
            int resultado = contar(parametroUm, parametroDois);

            System.out.println(parametroUm + " - " + parametroDois + " é igual a: " + resultado);
        }
    }

    //
    static int contar(int parametroUm, int parametroDois) {
        return parametroDois - parametroUm;
    }
}