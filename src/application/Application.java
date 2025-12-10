package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Champion;

public class Application {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre com os dados do primeiro campeão: ");
        System.out.print("Nome: ");
        String name = sc.nextLine();
        System.out.print("Vida inicial: ");
        int life = sc.nextInt();
        System.out.print("Ataque: ");
        int attack = sc.nextInt();
        System.out.print("Armadura: ");
        int armor = sc.nextInt();

        Champion champion1 = new Champion(name, life, attack, armor);

        System.out.println();
        System.out.println("Entre com os dados do segundo campeão: ");
        System.out.print("Nome: ");
        sc.nextLine();
        name = sc.nextLine();
        System.out.print("Vida inicial: ");
        life = sc.nextInt();
        System.out.print("Ataque: ");
        attack = sc.nextInt();
        System.out.print("Armadura: ");
        armor = sc.nextInt();

        Champion champion2 = new Champion(name, life, attack, armor);

        System.out.println();
        System.out.print("Quantos turnos você quer jogar? ");
        int rounds = sc.nextInt();

        for (int i = 1; i <= rounds; i++) {
            if(champion1.getLife() > 0 && champion2.getLife() > 0) {
                champion1.takeDamage(champion2);
                champion2.takeDamage(champion1);
                System.out.println();
                System.out.printf("Resultado do turno %d:%n", i);
                System.out.print(champion1.status());
                System.out.print(champion2.status());
            }
        }

        System.out.println();
        System.out.println("FIM DO COMBATE");

        sc.close();
    }
}