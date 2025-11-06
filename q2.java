import java.util.Scanner;
import java.text.DecimalFormat;

public class q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        System.out.print("Digite o valor da sua hora (R$): ");
        double valorHora = input.nextDouble();
        
        System.out.print("Digite a quantidade de horas trabalhadas no mês: ");
        double horasTrabalhadas = input.nextDouble();
        
        double salarioBruto = valorHora * horasTrabalhadas;
        double descontoINSS = salarioBruto * 0.10;
        double fgts = salarioBruto * 0.11;
        
        double descontoIR = 0;
        double aliquotaIR = 0;
        
        if (salarioBruto <= 1518) {
            descontoIR = 0;
            aliquotaIR = 0;
        } else if (salarioBruto <= 2700) {
            descontoIR = salarioBruto * 0.05;
            aliquotaIR = 5;
        } else if (salarioBruto <= 3400) {
            descontoIR = salarioBruto * 0.10;
            aliquotaIR = 10;
        } else {
            descontoIR = salarioBruto * 0.20;
            aliquotaIR = 20;
        }
        
        double totalDescontos = descontoINSS + descontoIR;
        
        double salarioLiquido = salarioBruto - totalDescontos;
        
        System.out.println("\n========== FOLHA DE PAGAMENTO ==========");
        System.out.println("Salário Bruto: (" + valorHora + " * " + horasTrabalhadas + ") \t: R$ " + df.format(salarioBruto));
        System.out.println("(-) IR (" + aliquotaIR + "%) \t\t\t: R$ " + df.format(descontoIR));
        System.out.println("(-) INSS (10%) \t\t\t: R$ " + df.format(descontoINSS));
        System.out.println("FGTS (11%) \t\t\t: R$ " + df.format(fgts));
        System.out.println("Total de descontos \t\t: R$ " + df.format(totalDescontos));
        System.out.println("Salário Líquido \t\t: R$ " + df.format(salarioLiquido));
        System.out.println("========================================");
        
        input.close();
    }
}
    

