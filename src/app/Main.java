package app;

public class Main {
    public static void main(String[] args) {
        Person[] persons = new Person[3];
        persons[0] = new Person("John", 30, "Інженер");
        persons[1] = new Person("Mary", 25, "Вчитель");
        persons[2] = new Person("Bob", 35, "Лікар");

        System.out.println("Список осіб:");
        for (Person person: persons) {
            person.printInfoPerson();
        }

        System.out.println();
        Person dinamicPerson = new Person("Alice", 28, "Архітектор");
        dinamicPerson.printInfoPerson();
        dinamicPerson.setProfession("Дизайнер");
        System.out.print("(Після оновлення професії): ");
        dinamicPerson.printInfoPerson();
    }
}