package Pet;
import java.util.Scanner;

public class PetShop {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Pet meuPet = new Pet();

        
        System.out.println("===== CADASTRO DO PET =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        meuPet.setNome(nome);

        System.out.print("Espécie: ");
        String especie = scanner.nextLine();
        meuPet.setEspecie(especie);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        meuPet.setIdade(idade);

        System.out.print("Peso: ");
        double peso = scanner.nextDouble();
        meuPet.setPeso(peso);

        int opcao = 0;

        do {
            System.out.println(" ");
            System.out.println("========= PET SHOP =========");
            System.out.println("1 - Mostrar ficha");
            System.out.println("2 - Alimentar");
            System.out.println("3 - Brincar");
            System.out.println("4 - Dormir");
            System.out.println("5 - Verificar estado");
            System.out.println("6 - Calcular banho");
            System.out.println("7 - Verificar saúde");
            System.out.println("8 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao == 1) {
                meuPet.mostrarFicha();
            } else if (opcao == 2) {
                meuPet.alimentar();
            } else if (opcao == 3) {
                meuPet.brincar();
            } else if (opcao == 4) {
                meuPet.dormir();
            } else if (opcao == 5) {
                meuPet.verificarEstado();
            } else if (opcao == 6) {
                meuPet.calcularBanho();
            } else if (opcao == 7) {
                meuPet.verificarSaude();
            } else if (opcao == 8) {
                System.out.println("Saindo do sistema... Até logo!");
            } else {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 8);

        scanner.close();
    }
}