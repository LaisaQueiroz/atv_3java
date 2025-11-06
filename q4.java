
import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("=== INVESTIGAÇÃO CRIMINAL ===");
        System.out.println("Responda as perguntas com S (Sim) ou N (Não)\n");
        
        int respostasPositivas = 0;
        
        System.out.print("1. Telefonou para a vítima? ");
        String resposta1 = entrada.next().toUpperCase();
        if (resposta1.equals("S")) respostasPositivas++;
    
        System.out.print("2. Esteve no local do crime? ");
        String resposta2 = entrada.next().toUpperCase();
        if (resposta2.equals("S")) respostasPositivas++;
        
        System.out.print("3. Mora perto da vítima? ");
        String resposta3 = entrada.next().toUpperCase();
        if (resposta3.equals("S")) respostasPositivas++;
    
        System.out.print("4. Devia para a vítima? ");
        String resposta4 = entrada.next().toUpperCase();
        if (resposta4.equals("S")) respostasPositivas++;
    
        System.out.print("5. Já trabalhou com a vítima? ");
        String resposta5 = entrada.next().toUpperCase();
        if (resposta5.equals("S")) respostasPositivas++;
        
        System.out.print("6. Foi vista nas proximidades no dia do crime? ");
        String resposta6 = entrada.next().toUpperCase();
        if (resposta6.equals("S")) respostasPositivas++;
        
        System.out.print("7. Possui algum objeto da vítima? ");
        String resposta7 = entrada.next().toUpperCase();
        if (resposta7.equals("S")) respostasPositivas++;
        
        System.out.print("8. Tentou fugir após o crime? ");
        String resposta8 = entrada.next().toUpperCase();
        if (resposta8.equals("S")) respostasPositivas++;
        
        String classificacao;
        
        if (respostasPositivas == 2) {
            classificacao = "SUSPEITA";
        } else if (respostasPositivas >= 3 && respostasPositivas <= 4) {
            classificacao = "CÚMPLICE";
        } else if (respostasPositivas >= 5) {
            classificacao = "ASSASSINO";
        } else {
            classificacao = "INOCENTE";
        }
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("RESULTADO DA INVESTIGAÇÃO");
        System.out.println("=".repeat(40));
        System.out.println("Respostas positivas: " + respostasPositivas + " de 8");
        System.out.println("Classificação: " + classificacao);
        System.out.println("=".repeat(40));
        
        entrada.close();
    }
}