import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Conversão para Fahrenheit e Kelvin
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        double kelvin = celsius + 273.15;

        // Exibição dos resultados
        System.out.println("\n--- Conversão de Temperatura ---");
        System.out.printf("Celsius:     %.2f °C%n", celsius);
        System.out.printf("Fahrenheit:  %.2f °F%n", fahrenheit);
        System.out.printf("Kelvin:      %.2f K%n", kelvin);

        scanner.close();
    }
}