import java.util.Locale;
import java.util.Scanner;

public class ExercicioCompraParcelada {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String produto = sc.nextLine();
        double preco = sc.nextDouble();
        int quantidadeParcelas = sc.nextInt();
        double jurosAoMes = sc.nextDouble();
        double taxaReal = jurosAoMes / 100;
        double jurosSimples = preco * taxaReal * quantidadeParcelas;
        double valorTotal = preco + jurosSimples;
        double valorParcela = valorTotal / quantidadeParcelas;

        System.out.println("Produto: " + produto);
        System.out.printf("Valor: %.2f%n", preco);
        System.out.println("Quantidade de parcelas: " + quantidadeParcelas);
        System.out.printf("Juros: R$ %.2f%n", jurosSimples);
        System.out.printf("Quantidade de juros: %.2f%%%n" + jurosAoMes);
        System.out.printf("Valor Total com Juros: %.2f%n", valorTotal);
        System.out.printf("Valor Parcelado: %.2f%n", valorParcela);

        sc.close();
    }
}
