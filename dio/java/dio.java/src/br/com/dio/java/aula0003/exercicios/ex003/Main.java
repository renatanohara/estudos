package br.com.dio.java.aula0003.exercicios.ex003;

import java.util.Scanner;

public class Main {

    static PetMachine petMachine = new PetMachine();
    static Pet pet = new Pet("Sudo");

    static Scanner scanner = new Scanner(System.in);
    static int option = -1;

    static void main() {

        do {
            System.out.println("####################################");
            System.out.println("Welcome to the Pet Washing Machine!");
            System.out.println("Choose an option:");
            System.out.println("1. - Wash Pet");
            System.out.println("2. - Chek pet status");
            System.out.println("3. - Refill Water");
            System.out.println("4. - Refill Shampoo");
            System.out.println("5. - Full refill water and shampoo");
            System.out.println("6. - chek machine resources");
            System.out.println("7. - add pet");
            System.out.println("8. - remove pet");
            System.out.println("9. - clean machine");
            System.out.println("0. - Exit");

            option = scanner.nextInt();
            switch (option) {
                case 1 -> {
                    petMachine.washPet();
                }
                case 2 -> {
                    petMachine.checkPetStatus();
                }
                case 3 -> {
                    petMachine.refillWater();
                }
                case 4 -> {
                    petMachine.refillShampoo();
                }
                case 5 -> {
                    petMachine.fullRefillWater();
                    petMachine.fullRefillShampoo();
                }
                case 6 -> {
                    petMachine.checkResource();
                }
                case 7 -> {
                    petMachine.addPet(pet);
                }
                case 8 -> {
                    petMachine.removePet();
                }
                case 9 -> {
                    petMachine.cleanMachine();
                }

            }


        } while (option != 0);

    }

}
