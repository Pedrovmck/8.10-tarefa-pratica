import java.util.Scanner;

public class montadora {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Perguntar quantos carros serão cadastrados
        System.out.print("Quantos carros deseja cadastrar? (máximo 50): ");
        int qtd = sc.nextInt();
        sc.nextLine(); // consumir quebra de linha

        if (qtd > 50) {
            System.out.println("Número máximo é 50! Definindo 50 carros.");
            qtd = 50;
        }

        carro[] carros = new carro[qtd];

        // Cadastrar carros
        for (int i = 0; i < qtd; i++) {
            System.out.println("\n--- Cadastro do carro " + (i + 1) + " ---");

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Marca: ");
            String marca = sc.nextLine();

            System.out.print("Ano: ");
            int ano = sc.nextInt();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine(); // consumir quebra de linha

            carros[i] = new carro(nome, marca, ano, preco);

        }

        double somaPrecos = 0;
        System.out.println("\n===== RELATÓRIO =====");
        for (int i = 0; i < qtd; i++) {
            System.out.println("Carro " + (i + 1) + ": " + carros[i].nome);
            somaPrecos += carros[i].preco;
        }

        System.out.println("\nQuantidade de carros: " + qtd);
        System.out.println("Soma total dos preços: R$ " + somaPrecos);

        sc.close();

    }

}