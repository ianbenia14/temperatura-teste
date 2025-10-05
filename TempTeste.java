import java.util.Scanner;

public class TempTeste {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("==== Conversor de Temperatura ====");
            System.out.println("Digite a unidade de origem (1=Celsius, 2=Fahrenheit, 3=Kelvin):");
            String unidade1 = input.nextLine();

            System.out.println("Digite a temperatura atual:");
            double temperatura = 0;
            try {
                temperatura = Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Tente novamente.");
                continue;
            }

            System.out.println("Digite a unidade desejada (1=Celsius, 2=Fahrenheit, 3=Kelvin):");
            String unidade2 = input.nextLine();

            Temp temp = new Temp(unidade1, temperatura, unidade2);

            if (Double.isNaN(temp.temperaturafinal)) {
                System.out.println("Unidade inválida! Conversão não realizada.");
            } else {
                System.out.println("Temperatura final: " + temp.temperaturafinal + " " + temp.unidade2);
            }

            System.out.println("\nDeseja fazer outra conversão? (s/n):");
            String resposta = input.nextLine().toLowerCase();
            if (!resposta.equals("s")) {
                continuar = false;
            }
        }

        System.out.println("Programa encerrado.");
        input.close();
    }
}
__