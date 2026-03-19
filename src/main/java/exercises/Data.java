package exercises;

import java.util.Collections;
import java.util.List;

public class Data {
    public interface Person { String firstName(); String lastName(); int age(); String zipCode(); }
    public record Adult(String firstName, String lastName, int age, String zipCode, List<Child> children) implements Person {}
    public record Child(String firstName, String lastName, int age, String zipCode) implements Person {}

    public static final List<Adult> DATASET = List.of(
            new Adult("John", "Doe", 30, "12345", List.of(
                    new Child("Alice", "Doe", 5, "12345"),
                    new Child("Liam", "Doe", 7, "12345"))),
            new Adult("Jane", "Smith", 28, "23456", List.of(
                    new Child("Bob", "Smith", 3, "23456"),
                    new Child("Charlie", "Smith", 6, "23456"),
                    new Child("Daisy", "Smith", 8, "23456"))),
            new Adult("Michael", "Johnson", 35, "34567", List.of(
                    new Child("Daniel", "Johnson", 7, "34567"),
                    new Child("Sophia", "Johnson", 4, "34567"))),
            new Adult("Emily", "Davis", 32, "45678", List.of(
                    new Child("Emma", "Davis", 2, "45678"))),
            new Adult("David", "Wilson", 29, "56789", List.of(
                    new Child("Nora", "Wilson", 5, "56789"),
                    new Child("Evan", "Wilson", 10, "56789"))),
            new Adult("Sarah", "Martinez", 24, "67890", List.of(
                    new Child("Mia", "Martinez", 3, "67890"))),
            new Adult("Daniel", "Anderson", 31, "78901", List.of(
                    new Child("Olivia", "Anderson", 6, "78901"))),
            new Adult("Laura", "Taylor", 27, "89012", Collections.emptyList()),
            new Adult("James", "Thomas", 45, "90123", List.of(
                    new Child("Isaac", "Thomas", 9, "90123"),
                    new Child("Zoe", "Thomas", 13, "90123"),
                    new Child("Nora", "Thomas", 11, "90123"))),
            new Adult("Susan", "Jackson", 26, "01234", Collections.emptyList()),
            new Adult("Robert", "White", 50, "12345", List.of(
                    new Child("Tyler", "White", 14, "12345"))),
            new Adult("Linda", "Harris", 48, "23456", List.of(
                    new Child("Grace", "Harris", 8, "23456"))),
            new Adult("William", "Clark", 51, "34567", Collections.emptyList()),
            new Adult("Barbara", "Lewis", 34, "45678", List.of(
                    new Child("Jasper", "Lewis", 6, "45678"),
                    new Child("Lucy", "Lewis", 10, "45678"))),
            new Adult("Richard", "Robinson", 58, "56789", Collections.emptyList()),
            new Adult("Mary", "Walker", 60, "67890", List.of(
                    new Child("Ella", "Walker", 5, "67890"),
                    new Child("Ruby", "Walker", 7, "67890"))),
            new Adult("Joseph", "Perez", 29, "78901", Collections.emptyList()),
            new Adult("Karen", "Hall", 43, "89012", List.of(
                    new Child("Gavin", "Hall", 13, "89012"))),
            new Adult("Paul", "Young", 22, "90123", Collections.emptyList()),
            new Adult("Lisa", "Allen", 37, "01234", List.of(
                    new Child("Harper", "Allen", 9, "01234"))),
            new Adult("Kevin", "King", 33, "12345", Collections.emptyList()),
            new Adult("Nancy", "Wright", 29, "23456", List.of(
                    new Child("Mason", "Wright", 4, "23456"))),
            new Adult("George", "Scott", 40, "34567", Collections.emptyList()),
            new Adult("Betty", "Green", 30, "45678", Collections.emptyList()),
            new Adult("Steven", "Adams", 36, "56789", Collections.emptyList()),
            new Adult("Olivia", "Adams", 41, "13579", List.of(
                    new Child("Noah", "Adams", 12, "13579"),
                    new Child("Nina", "Adams", 12, "13579"))),
            new Adult("Ethan", "Moore", 38, "24680", List.of(
                    new Child("Mila", "Moore", 4, "24680"))),
            new Adult("Emma", "Baker", 33, "13579", Collections.emptyList()),
            new Adult("Lucas", "Carter", 47, "97531", List.of(
                    new Child("Sam", "Carter", 8, "97531"),
                    new Child("Iris", "Carter", 15, "97531"))),
            new Adult("Ava", "Turner", 27, "86420", List.of(
                    new Child("Leo", "Turner", 1, "86420"))),
            new Adult("Noah", "Phillips", 52, "24680", Collections.emptyList()),
            new Adult("Mia", "Campbell", 31, "97531", List.of(
                    new Child("Liam", "Campbell", 6, "97531"),
                    new Child("Lena", "Campbell", 6, "97531"))),
            new Adult("Liam", "Parker", 44, "11111", List.of(
                    new Child("Sam", "Parker", 7, "11111"),
                    new Child("Luca", "Parker", 9, "11111"),
                    new Child("Emma", "Parker", 11, "11111"))),
            new Adult("Chloe", "Evans", 23, "22222", Collections.emptyList()),
            new Adult("Mason", "Parker", 39, "33333", List.of(
                    new Child("Aya", "Parker", 13, "33333"))),
            new Adult("Ella", "Collins", 55, "44444", List.of(
                    new Child("Finn", "Collins", 17, "44444"))),
            new Adult("Aria", "Stewart", 36, "55555", List.of(
                    new Child("Sam", "Stewart", 5, "55555"),
                    new Child("Ivy", "Stewart", 8, "55555"))),
            new Adult("Finn", "Sanchez", 28, "66666", Collections.emptyList()),
            new Adult("Nora", "Morris", 42, "77777", List.of(
                    new Child("Mia", "Morris", 7, "77777"),
                    new Child("Max", "Morris", 14, "77777"))),
            new Adult("Owen", "Rogers", 34, "88888", List.of(
                    new Child("Lia", "Rogers", 3, "88888")))
    );
}