package br.com.dio.java.interfaces;

import javax.swing.*;
import java.util.List;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<User>  users = List.of(new User ("Ana", 25),
                new User("Bruno", 30),
                new User("Carla", 28));

        printStringValues(User::name, users);
        printStringValues(Record::toString, users);

    }
    private static void printStringValues (Function<User, String> callback, List<User> users) {
        users.forEach(u -> System.out.println(callback.apply(u)));
    }
}
