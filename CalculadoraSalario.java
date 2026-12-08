import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class CalculadoraSalario {
    private static final BigDecimal HORAS_MENSAIS = new BigDecimal("220");
    private static final BigDecimal ADICIONAL_HORA_EXTRA = new BigDecimal("1.5");
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Calculadora de Salários ===");
            int quantidade = lerQuantidade(scanner);

            for (int i = 1; i <= quantidade; i++) {
                System.out.println("\nFuncionário " + i);
                String nome = lerNome(scanner);
                BigDecimal salarioBase = lerValor(scanner, "Salário-base (R$): ", false);
                BigDecimal horasExtras = lerValor(scanner, "Horas extras: ", true);
                BigDecimal bonus = lerValor(scanner, "Bônus (R$): ", true);
                BigDecimal descontos = lerValor(scanner, "Descontos informados (R$): ", true);

                BigDecimal valorHora = salarioBase.divide(HORAS_MENSAIS, 10, RoundingMode.HALF_UP);
                BigDecimal totalHorasExtras = valorHora.multiply(ADICIONAL_HORA_EXTRA)
                        .multiply(horasExtras).setScale(2, RoundingMode.HALF_UP);
                BigDecimal bruto = salarioBase.add(totalHorasExtras).add(bonus);
                BigDecimal liquido = bruto.subtract(descontos);

                System.out.println("\n--- Resumo de " + nome + " ---");
                System.out.println("Salário-base: " + MOEDA.format(salarioBase));
                System.out.println("Horas extras: " + MOEDA.format(totalHorasExtras));
                System.out.println("Bônus: " + MOEDA.format(bonus));
                System.out.println("Salário bruto: " + MOEDA.format(bruto));
                System.out.println("Descontos: " + MOEDA.format(descontos));
                System.out.println("Total após descontos: " + MOEDA.format(liquido));
                if (liquido.signum() < 0) {
                    System.out.println("Atenção: os descontos ultrapassam o valor bruto.");
                }
            }
        }
    }

    private static int lerQuantidade(Scanner scanner) {
        while (true) {
            System.out.print("Quantidade de funcionários: ");
            try {
                int quantidade = Integer.parseInt(scanner.nextLine().trim());
                if (quantidade > 0 && quantidade <= 100) return quantidade;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Informe um número inteiro entre 1 e 100.");
        }
    }

    private static String lerNome(Scanner scanner) {
        while (true) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            if (!nome.isBlank()) return nome;
            System.out.println("O nome não pode ficar vazio.");
        }
    }

    private static BigDecimal lerValor(Scanner scanner, String mensagem, boolean aceitaZero) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                BigDecimal valor = new BigDecimal(entrada).setScale(2, RoundingMode.UNNECESSARY);
                if (valor.signum() > 0 || (aceitaZero && valor.signum() == 0)) return valor;
            } catch (NumberFormatException | ArithmeticException ignored) {
            }
            System.out.println("Informe um valor válido com até duas casas decimais.");
        }
    }
}
