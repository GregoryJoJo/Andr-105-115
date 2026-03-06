public class Exercicios11 {

    public static void main(String[] args) {
        System.out.println("=== EXERCÍCIOS DE FIXAÇÃO ===\n");

        cumprimentarNinja("Sakura");
        cumprimentarNinja("Sasuke");
        cumprimentarNinja("Shikamaru");
        System.out.println();

        System.out.println("Soma de Chakra 1: " + somarChakra(150, 200));
        System.out.println("Soma de Chakra 2: " + somarChakra(500, 50));
        System.out.println("Soma de Chakra 3: " + somarChakra(1000, 3500));
        System.out.println();

        System.out.println("Naruto é Hokage? " + ehHokage("Naruto"));
        System.out.println("Kakashi é Hokage? " + ehHokage("Kakashi"));
        System.out.println("Tsunade é Hokage? " + ehHokage("Tsunade"));
        System.out.println();

        System.out.println(descricaoMissao("Escolta da Ponte", "C"));
        System.out.println(descricaoMissao("Resgate do Kazekage", "S"));
        System.out.println();

        mensagemMotivacional();
        System.out.println("\n==================================\n");

        System.out.println("=== DESAFIOS NINJA ===\n");

        System.out.println(multiplicarClones(0));
        System.out.println(multiplicarClones(5));
        System.out.println(multiplicarClones(100));
        System.out.println();

        int[] time7 = {1500, 1200, 1000}; 
        int[] time10 = {800, 750, 700};   
        
        System.out.println("Poder total do Time 7: " + somaPoderes(time7));
        System.out.println("Poder total do Time 10: " + somaPoderes(time10));
        System.out.println();

        System.out.println(jutsuPersonalizado("Rasengan", "Naruto", 9000));
        System.out.println(jutsuPersonalizado("Chidori", "Sasuke", 8500));
        System.out.println(jutsuPersonalizado("Possessão das Sombras", "Shikamaru", 3000));
    }

    public static void cumprimentarNinja(String nome) {
        System.out.println("Bem-vindo(a), " + nome + "! Pronto para a missão?");
    }

    public static int somarChakra(int a, int b) {
        return a + b;
    }

    public static boolean ehHokage(String nome) {
        return nome.equalsIgnoreCase("Naruto");
    }

    public static String descricaoMissao(String nome, String rank) {
        return "Missão " + nome + " de rank " + rank + " atribuída!";
    }

    public static void mensagemMotivacional() {
        System.out.println("Acredite no seu potencial ninja!");
    }

    // Desafio 1
    public static String multiplicarClones(int n) {
        return "Naruto criou " + n + " clones das sombras!";
    }

    // Desafio 2
    public static int somaPoderes(int[] poderes) {
        int somaTotal = 0;
        for (int poder : poderes) {
            somaTotal += poder;
        }
        return somaTotal;
    }

    // Desafio 3
    public static String jutsuPersonalizado(String jutsu, String ninja, int poder) {
        return ninja + " executou o jutsu " + jutsu + " com poder " + poder + "!";
    }
}