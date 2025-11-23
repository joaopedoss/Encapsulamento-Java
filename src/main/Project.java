package main;

import java.util.Scanner;
import washmachine.Info;

public class Project {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Info machine = new Info(20, 10, false, true);

        int option = -1;

        while (option != 0) {

            System.out.println("\n=== MENU ===");
            System.out.println("1- Dar banho no pet");
            System.out.println("2- Abastecer com água");
            System.out.println("3- Abastecer com shampoo");
            System.out.println("4- Verificar nivel de água");
            System.out.println("5- Verificar nivel de shampoo");
            System.out.println("6- Verificar se tem pet no banho");
            System.out.println("7- Colocar pet na maquina");
            System.out.println("8- Retirar pet da máquina");
            System.out.println("9- Limpar maquina");
            System.out.println("0- Sair");
            option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.println(machine.bath());
                    break;

                case 2:
                    machine.rewater();
                    System.out.println("Água adicionada.");
                    break;

                case 3:
                    machine.reshampoo();
                    System.out.println("Shampoo adicionado.");
                    break;

                case 4:
                    System.out.println(machine.quatwater());
                    break;

                case 5:
                    System.out.println(machine.quatshampoo());
                    break;

                case 6:
                    System.out.println(machine.busypet());
                    break;

                case 7:
                    System.out.println(machine.petonmachine());
                    break;

                case 8:
                    System.out.println(machine.removepet());
                    break;

                case 9:
                    System.out.println(machine.cleanmachine());
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}
