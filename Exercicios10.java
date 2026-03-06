import java.util.Scanner;

public class Exercicios10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 1. Mensagem do Hokage ===");
        String mensagem = "Bem-vindo(a) à Vila da Folha, Shinobi!";
        System.out.println("Tamanho da mensagem: " + mensagem.length());
        System.out.println("Mensagem em maiúsculas: " + mensagem.toUpperCase());
        System.out.println("Mensagem alterada: " + mensagem.replace("Shinobi", "Naruto"));
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== 2. Senha Ninja ===");
        System.out.print("Digite sua senha ninja: ");
        String senha = scanner.nextLine();

        if (senha.toUpperCase().startsWith("N")) {
            System.out.println("Senha aprovada para ninjas!");
        } else {
            System.out.println("Senha recusada pelo Hokage.");
        }
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== 3. Nome Secreto ===");
        System.out.print("Digite o nome de um personagem: ");
        String nomePersonagem = scanner.nextLine();
        
        if (nomePersonagem.length() >= 3) {
            System.out.println("Três primeiras letras: " + nomePersonagem.substring(0, 3));
        } else {
            System.out.println("Três primeiras letras: " + nomePersonagem);
        }
        
        StringBuilder nomeInvertido = new StringBuilder(nomePersonagem);
        System.out.println("Nome ao contrário: " + nomeInvertido.reverse().toString());
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== 4. Detetive de Palavras ===");
        String fraseDetetive = "Naruto treinou muito para se tornar Hokage";
        int contadorA = 0;
        
        for (char letra : fraseDetetive.toCharArray()) {
            if (letra == 'a' || letra == 'A') {
                contadorA++;
            }
        }
        System.out.println("A letra 'a' aparece: " + contadorA + " vezes.");
        System.out.println("A palavra 'Hokage' está presente? " + fraseDetetive.contains("Hokage"));
        System.out.println("Frase alterada: " + fraseDetetive.replace("Naruto", "Sasuke"));
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== 5. Relatório de Missão ===");
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("Relatório de Missão\n")
                 .append("Ninja: Kakashi Hatake\n")
                 .append("Missão: Classe S\n")
                 .append("Status: Completa");
        System.out.println(relatorio.toString());
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== Desafio 1: Codificador Secreto ===");
        System.out.print("Digite uma frase secreta para codificar: ");
        String fraseSecreta = scanner.nextLine();

        String fraseCodificada = fraseSecreta.replaceAll("[AEIOUaeiou]", "*");
        System.out.println("Frase codificada: " + fraseCodificada);
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== Desafio 2: Separador de Palavras ===");
        System.out.print("Digite uma frase para separar: ");
        String fraseParaSeparar = scanner.nextLine();
        String[] palavras = fraseParaSeparar.split(" ");
        System.out.println("Palavras separadas:");
        for (String palavra : palavras) {
            System.out.println(palavra);
        }
        System.out.println("--------------------------------------------------\n");


        System.out.println("=== Desafio 3: Formatação de Cartas Ninja ===");
        System.out.print("Digite o nome do remetente: ");
        String remetente = scanner.nextLine();
        System.out.print("Digite o nome do destinatário: ");
        String destinatario = scanner.nextLine();
        
        StringBuilder cartaNinja = new StringBuilder();
        cartaNinja.append("Para: ").append(destinatario).append("\n")
                  .append("De: ").append(remetente).append("\n")
                  .append("Mensagem: Que sua missão seja um sucesso!");
                  
        System.out.println("\n" + cartaNinja.toString());
        System.out.println("--------------------------------------------------\n");

        scanner.close();
    }
}