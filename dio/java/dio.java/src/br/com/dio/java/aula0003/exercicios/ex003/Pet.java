package br.com.dio.java.aula0003.exercicios.ex003;

public class Pet {

    public final String name;
    public boolean clean;

    public Pet (String name){
        this.name = name;
        this.clean = false;
    }

    public String getName() {
        return name;
    }

    public boolean isClean() {
        return clean;
    }

    public void setClean(boolean clean) {
        this.clean = clean;
    }
}