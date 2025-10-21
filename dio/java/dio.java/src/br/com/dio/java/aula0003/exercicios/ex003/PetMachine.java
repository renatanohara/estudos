package br.com.dio.java.aula0003.exercicios.ex003;

// refil water and shampoo can only add 2L per time
// water max capacity 30L
// shampoo max capacity 10 L


public class PetMachine {

    private boolean clean;
    private int water;
    private int shampoo;
    private Pet pet;

    PetMachine() {
        this.clean = true;
        this.water = 20;
        this.shampoo = 5;
        this.pet = null;
    }

    public boolean isClean() {
        return clean;
    }

    public void setClean(boolean clean) {
        this.clean = clean;
    }

    public int getWater() {
        return water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public void setShampoo(int shampoo) {
        this.shampoo = shampoo;
    }

    public Pet getPet() {
        return pet;
    }
    public void setPet(Pet pet) {
        this.pet = pet;
    }
    public void washPet() {
        if (!hasPet()) {
            System.out.println("No pet in the machine to wash.");
            return;
        } else {
            if (water >= 10 && shampoo >= 1) {
                water -= 10;
                shampoo -= 2;
                pet.setClean(true);
                System.out.println("Your pet " + pet.getName() + " is clean now!");
            } else {
                System.out.println("Not enough resources to wash your pet.");
            }
        }
    }

    public void checkResource() {
        System.out.println("Water: " + water + "L");
        System.out.println("Shampoo: " + shampoo + "L");
    }

    public void refillWater() {
        if (this.water <= 28) {
            water += 2;
            System.out.println("Refilled 2L of water. Current water: " + water + "L");
        } else {
            System.out.println("Water tank is full or cannot add more than 2L.");
        }
    }

    public void fullRefillWater(){
        while (water < 29) {
            refillWater();
        }
    }

    public void refillShampoo() {
        if (shampoo <= 8) {
            shampoo += 2;
            System.out.println("Refilled 2L of shampoo. Current shampoo: " + shampoo + "L");
        } else {
            System.out.println("Shampoo tank is full or cannot add more than 2L.");
        }
    }

    public void fullRefillShampoo(){
        while (shampoo < 9) {
            refillShampoo();
        }
    }

    public boolean isMachineClean() {
        return clean;
    }

    public void cleanMachine() {
        if(hasPet()){
            System.out.println("Cannot clean the machine while a pet is inside.");
            return;
        }
        water -= 3;
        shampoo -= 1;
        this.clean = true;
        System.out.println("The machine is now clean.");
    }

    public boolean hasPet() {
        return this.pet != null;
    }

    public void checkPetStatus() {
        if (!hasPet()) {
            System.out.println("No pet in the machine.");
        } else {
            String status = pet.isClean() ? "clean" : "dirty";
            System.out.println("Pet " + pet.getName() + " is in the machine and is " + status + ".");
        }

    }

    public void addPet(Pet pet) {
        if(hasPet()) {
            return;
        }
        if (!isMachineClean()){
            System.out.println("Machine is not clean. Please clean the machine before adding a pet.");
            return;
        }
        this.pet = pet;
        System.out.println("Pet " + pet.getName() + " added to the machine.");
    }

    public void removePet() {
        if(hasPet()){
            this.clean = this.pet.isClean();
            System.out.println("Removing pet " + pet.getName() + " from the machine.");
            this.pet = null;
        } else {
            System.out.println("No pet to remove from the machine.");
        }
    }
}
