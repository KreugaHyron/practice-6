import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;
import java.util.Locale;

record Firm(String name, String profile, String directorFirstName, String directorLastName, String city, int employees, LocalDate founded) {
}

public class Main {
    public static void main(String[] args) {
        //Завдання 1: Робота з колекцією випадкових чисел
        Scanner scanner = new Scanner(System.in);
        int targetInt;
        String targetCity;
        char targetLetter;
        if (args.length >= 3) {
            try {
                targetInt = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("First argument must be an integer. Falling back to interactive input.");
                targetInt = promptInt(scanner, "Enter an integer to count equals:");
            }
            targetCity = args[1];
            targetLetter = args[2].charAt(0);
            System.out.println("Running in non-interactive mode with: targetInt=" + targetInt + ", targetCity='" + targetCity + "', letter='" + targetLetter + "'\n");
        } else {
            System.out.println("Interactive mode. You will be prompted for inputs.\n");
            targetInt = promptInt(scanner, "Enter an integer to count equals:");
            System.out.print("Enter a city name to search for: ");
            targetCity = scanner.nextLine().trim();
            System.out.print("Enter a letter to count cities starting with it: ");
            String s = scanner.nextLine().trim();
            targetLetter = s.isEmpty() ? '\0' : s.charAt(0);
        }
        final int tInt = targetInt;
        final String tCity = targetCity;
        final char tLetter = targetLetter;
        Random rnd = new Random();
        int size = 20;
        int min = -20;
        int max = 20;
        List<Integer> numbers = rnd.ints(size, min, max + 1)
                .boxed()
                .toList();
        System.out.println("Numbers: " + numbers);
        long evenCount = numbers.stream()
                .filter(n -> n % 2 == 0)
                .count();
        long oddCount = numbers.stream()
                .filter(n -> n % 2 != 0)
                .count();
        long equalToTarget = numbers.stream()
                .filter(n -> n == tInt)
                .count();
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
        System.out.println("Numbers equal to " + tInt + ": " + equalToTarget);
        //Завдання 2: Робота з колекцією міст України
        List<String> cities = Arrays.asList(
                "Kyiv", "Lviv", "Odesa", "Dnipro", "Kharkiv", "Vinnytsia",
                "Lviv", "Cherkasy", "Poltava", "Zaporizhzhia", "Rivne", "Odesa",
                "Kherson", "Chernivtsi", "Ivano-Frankivsk", "Sumy", "Lutsk", "Uzhorod"
        );
        System.out.println("\nAll cities:");
        cities.forEach(System.out::println);
        System.out.println("\nCities with length > 6:");
        cities.stream()
                .filter(c -> c.length() > 6)
                .forEach(System.out::println);
        long cityMatches = cities.stream()
                .filter(c -> c.equalsIgnoreCase(tCity))
                .count();
        long startsWithLetter = 0;
        if (tLetter != '\0') {
            char lc = Character.toLowerCase(tLetter);
            startsWithLetter = cities.stream()
                    .filter(c -> !c.isEmpty())
                    .filter(c -> Character.toLowerCase(c.charAt(0)) == lc)
                    .count();
        }
        System.out.println("\nCity '" + tCity + "' occurs: " + cityMatches + " time(s)");
        if (tLetter != '\0') {
            System.out.println("Cities starting with '" + tLetter + "': " + startsWithLetter);
        } else {
            System.out.println("No letter provided to count cities by starting letter.");
        }
        //Завдання 3
        List<Firm> firms = List.of(
                new Firm("Green Food Ltd", "Food", "Anna", "Blaire", "London", 12, LocalDate.of(2020, 1, 10)),
                new Firm("Sunrise Marketing", "Marketing", "Walter", "White", "Manchester", 8, LocalDate.of(2024, 1, 1)),
                new Firm("BlackTech", "IT", "Lebron", "Black", "London", 55, LocalDate.of(2010, 6, 15)),
                new Firm("Foodies Co", "Retail", "Eva", "Nevirova", "Bristol", 3, LocalDate.of(2025, 11, 1)),
                new Firm("IT Solutions", "IT", "Jassy", "Dagus", "Leeds", 25, LocalDate.of(2023, 8, 1)),
                new Firm("Small Marketing", "Marketing", "Jacob", "Firesmith", "London", 2, LocalDate.of(2024, 11, 1)),
                new Firm("Generic Corp", "Manufacturing", "George", "Washington", "Oxford", 150, LocalDate.of(2000, 5, 20)),
                new Firm("FreshFood London", "Food & Retail", "Xi", "Guam", "London", 20, LocalDate.of(2025, 8, 1))
        );
        System.out.println("\nAll firms:");
        firms.forEach(System.out::println);
        System.out.println("\nFirms with name containing 'Food':");
        firms.stream()
                .filter(f -> f.name() != null && f.name().toLowerCase(Locale.ROOT).contains("food"))
                .forEach(System.out::println);
        System.out.println("\nFirms in profile Marketing:");
        firms.stream()
                .filter(f -> f.profile() != null && f.profile().equalsIgnoreCase("Marketing"))
                .forEach(System.out::println);
        System.out.println("\nFirms in profile Marketing OR IT:");
        firms.stream()
                .filter(f -> f.profile() != null && (f.profile().equalsIgnoreCase("Marketing") || f.profile().equalsIgnoreCase("IT")))
                .forEach(System.out::println);
        System.out.println("\nFirms with employees > 100:");
        firms.stream()
                .filter(f -> f.employees() > 100)
                .forEach(System.out::println);
        System.out.println("\nFirms with employees between 100 and 300:");
        firms.stream()
                .filter(f -> f.employees() >= 100 && f.employees() <= 300)
                .forEach(System.out::println);
        System.out.println("\nFirms located in London:");
        firms.stream()
                .filter(f -> f.city() != null && f.city().equalsIgnoreCase("London"))
                .forEach(System.out::println);
        System.out.println("\nFirms with director last name 'White':");
        firms.stream()
                .filter(f -> f.directorLastName() != null && f.directorLastName().equalsIgnoreCase("White"))
                .forEach(System.out::println);
        System.out.println("\nFirms founded more than 2 years ago:");
        LocalDate twoYearsAgo = LocalDate.now().minusYears(2);
        firms.stream()
                .filter(f -> f.founded() != null && f.founded().isBefore(twoYearsAgo))
                .forEach(System.out::println);
        System.out.println("\nFirms founded more than 150 days ago:");
        LocalDate olderThan150 = LocalDate.now().minusDays(150);
        firms.stream()
                .filter(f -> f.founded() != null && f.founded().isBefore(olderThan150))
                .forEach(System.out::println);
        System.out.println("\nFirms with director last name 'Black' AND name contains 'White':");
        firms.stream()
                .filter(f -> f.directorLastName() != null && f.directorLastName().equalsIgnoreCase("Black"))
                .filter(f -> f.name() != null && f.name().toLowerCase(Locale.ROOT).contains("white"))
                .forEach(System.out::println);
        scanner.close();
    }
    private static int promptInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
