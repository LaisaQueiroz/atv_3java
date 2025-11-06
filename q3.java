
import java.util.Scanner;
import java.text.DecimalFormat;

public class q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        final double PRECO_ALCOOL = 1.90;
        final double PRECO_GASOLINA = 2.50;
        
        System.out.print("Digite o tipo de combustível (A-Álcool, G-Gasolina): ");
        char tipo = input.next().toUpperCase().charAt(0);
        
        System.out.print("Digite a quantidade de litros: ");
        double litros = input.nextDouble();
        
        if (tipo != 'A' && tipo != 'G') {
            System.out.println("Erro: Tipo de combustível inválido!");
            System.out.println("Use 'A' para Álcool ou 'G' para Gasolina");
            input.close();
            return;
        }
        
        
        double precoLitro = 0;
        double percentualDesconto = 0;
        
        if (tipo == 'A') { // Álcool
            precoLitro = PRECO_ALCOOL;
            if (litros <= 25) {
                percentualDesconto = 3.5;
            } else {
                percentualDesconto = 5.3;
            }
        } else { // Gasolina
            precoLitro = PRECO_GASOLINA;
            if (litros <= 35) {
                percentualDesconto = 4.0;
            } else {
                percentualDesconto = 6.0;
            }
        }
        
        double valorBruto = litros * precoLitro;
        double desconto = valorBruto * (percentualDesconto / 100);
        double valorFinal = valorBruto - desconto;
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("          POSTO DE COMBUSTÍVEL");
        System.out.println("=".repeat(40));
        System.out.println("Combustível: " + (tipo == 'A' ? "ÁLCOOL" : "GASOLINA"));
        System.out.println("Quantidade: " + litros + " litros");
        System.out.println("Preço por litro: R$ " + df.format(precoLitro));
        System.out.println("Valor bruto: R$ " + df.format(valorBruto));
        System.out.println("Desconto (" + percentualDesconto + "%): R$ " + df.format(desconto));
        System.out.println("-".repeat(40));
        System.out.println("VALOR A PAGAR: R$ " + df.format(valorFinal));
        System.out.println("=".repeat(40));
        
        input.close();
    }
}
