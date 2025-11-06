import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu salario");
        double salario = input.nextDouble();
        
        if (salario <= 280) {
            System.out.println("Seu salario antigo é: " + salario);
            System.out.println("O percentual de aumento é 20%");
            System.out.println("O aumento em reais é: " + (salario * 0.20));
            System.out.println("O salario novo é: " + (salario * 1.20));
        } else if (salario > 280 && salario <= 700) {
            System.out.println("Seu salario antigo é: " + salario);
            System.out.println("O percentual do aumento é 15%");
            System.out.println("O aumento em reais é: " + (salario * 0.15));
            System.out.println("O salario novo é: " + (salario * 1.15));
        } else if (salario > 700 && salario <= 1500) {
            System.out.println("Seu salario antigo é: " + salario);
            System.out.println("O percentual do aumento é 10%");
            System.out.println("O aumento em reais é: " + (salario * 0.10));
            System.out.println("O salario novo é: " + (salario * 1.10));
        } else {
            System.out.println("Seu salario antigo é: " + salario);
            System.out.println("O percentual de aumento é 5%");
            System.out.println("O aumento em reais é: " + (salario * 0.05));
            System.out.println("O salario final é: " + (salario * 1.05));
        }
        
        input.close();
    }
}
    

