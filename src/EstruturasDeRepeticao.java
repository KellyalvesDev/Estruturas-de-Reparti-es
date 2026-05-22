import java.util.Scanner;

public class EstruturasDeRepeticao {

    // Método para exibir contagem crescente
    public static void exibirCrescente(int n) {
        System.out.println("\nContagem crescente:");
        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }
    }

    // Método para exibir contagem decrescente
    public static void exibirDecrescente(int n) {
        System.out.println("\nContagem decrescente:");
        for (int i = n; i >= 0; i--) {
            System.out.println(i);
        }
    }

    // Método para exibir o nome
    public static void exibirNome(String nome, int n) {
        System.out.println("\nExibindo nome:");
        if (nome.length() > 6) {
            for (int i = 0; i < n; i++) {
                System.out.println(nome);
            }
        } else {
            System.out.println(nome);
        }
    }

    // Método principal
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o seu nome:");
        String nome = scanner.nextLine();

        System.out.println("Digite um número positivo:");
        int n = scanner.nextInt();

        // Chama os métodos
        exibirCrescente(n);
        exibirDecrescente(n);
        exibirNome(nome, n);

        scanner.close();
    }
}