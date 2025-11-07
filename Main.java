import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Animal animal = null;

        System.out.println("=== TAMAGOTCHI ===");
        System.out.println("Escolha seu animal:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        System.out.println("3 - Papagaio");
        System.out.print("Opção: ");

        int escolha = scanner.nextInt();
        switch (escolha) {
            case 1: animal = new Cachorro(); break;
            case 2: animal = new Gato(); break;
            case 3: animal = new Papagaio(); break;
            default: 
                System.out.println("Opção inválida!");
                return;
        }

        System.out.println("\nVocê escolheu: " + animal.getTipo());
        
        while (animal.isVivo()) {
            animal.mostrarStatus();
            
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Brincar");
            System.out.println("2 - Dormir");
            System.out.println("3 - Dar banho");
            System.out.println("4 - Alimentar");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma ação: ");

            int acao = scanner.nextInt();
            
            switch (acao) {
                case 1:
                    animal.brincar();
                    System.out.println(animal.getTipo() + " brincou!");
                    break;
                case 2:
                    animal.dormir();
                    System.out.println(animal.getTipo() + " dormiu!");
                    break;
                case 3:
                    animal.banho();
                    System.out.println(animal.getTipo() + " tomou banho!");
                    break;
                case 4:
                    animal.comer();
                    System.out.println(animal.getTipo() + " comeu!");
                    break;
                case 5:
                    System.out.println("Tchau!");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
            
            if (!animal.isVivo()) {
                animal.morrer();
            }
        }
        
        scanner.close();
    }
}