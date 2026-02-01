import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class BirthdayApp {

    static class Person {
        String name;
        LocalDate birthday;

        Person(String name, LocalDate birthday) {
            this.name = name;
            this.birthday = birthday;
        }
    }

    static ArrayList<Person> people = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static final String FILE_NAME = "birthdays.txt";

    public static void main(String[] args) {
        loadFromFile();
        showUpcomingBirthdays();

        while (true) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                addPerson();
            } else if (choice == 2) {
                showAll();
            } else if (choice == 3) {
                showUpcomingBirthdays();
            } else if (choice == 4) {
                saveToFile();
            } else if (choice == 5) {
                saveToFile();
                System.out.println("Выход.");
                break;
            } else {
                System.out.println("Неверный выбор.");
            }
        }
    }

    static void showMenu() {
        System.out.println("\nМеню:");
        System.out.println("1. Добавить день рождения");
        System.out.println("2. Показать все записи");
        System.out.println("3. Показать ближайшие дни рождения");
        System.out.println("4. Сохранить данные");
        System.out.println("5. Выход");
        System.out.print("Выбор: ");
    }

    static void addPerson() {
        System.out.print("Имя: ");
        String name = scanner.nextLine();

        System.out.print("Дата рождения (ГГГГ-ММ-ДД): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        people.add(new Person(name, date));
        System.out.println("Добавлено.");
    }

    static void showAll() {
        if (people.isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }

        for (Person p : people) {
            System.out.println(p.name + " — " + p.birthday);
        }
    }

    static void showUpcomingBirthdays() {
        System.out.println("Ближайшие дни рождения:");

        LocalDate today = LocalDate.now();

        for (Person p : people) {
            LocalDate nextBirthday = p.birthday.withYear(today.getYear());
            if (nextBirthday.isBefore(today)) {
                nextBirthday = nextBirthday.plusYears(1);
            }

            long daysLeft = ChronoUnit.DAYS.between(today, nextBirthday);

            if (daysLeft >= 0 && daysLeft <= 7) {
                System.out.println(p.name + " — через " + daysLeft + " дней");
            }
        }
    }

    static void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(FILE_NAME);

            for (Person p : people) {
                writer.println(p.name + ";" + p.birthday);
            }

            writer.close();
            System.out.println("Сохранено.");
        } catch (Exception e) {
            System.out.println("Ошибка сохранения.");
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                String name = parts[0];
                LocalDate date = LocalDate.parse(parts[1]);
                people.add(new Person(name, date));
            }
        } catch (IOException e) {
            System.out.println("Ошибка загрузки.");
        }
    }
}