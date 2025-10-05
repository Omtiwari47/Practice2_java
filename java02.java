import java.util.*;
import java.util.stream.*;
import java.util.Comparator;
import java.util.Optional;

// ---------- Employee class & sorting ----------
class Employee {
    String name;
    int age;
    double salary;
    public Employee(String name, int age, double salary) {
        this.name = name; this.age = age; this.salary = salary;
    }
    public String toString() {
        return name + " (age " + age + ", salary " + salary + ")";
    }
}

// ---------- Student class & streams ----------
class Student {
    String name;
    double marks;
    public Student(String name, double marks) {
        this.name = name; this.marks = marks;
    }
    public String toString() {
        return name + " (" + marks + ")";
    }
}

// ---------- Product class & dataset analytics ----------
class Product {
    String name, category;
    double price;
    public Product(String name, double price, String category) {
        this.name = name; this.price = price; this.category = category;
    }
    public String toString() {
        return name + " (" + category + ", " + price + ")";
    }
}

public class LambdaAndStreamsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Part a: Employee sorting using Lambda
        System.out.println("== Part a: Employee Sorting with Lambda ==");
        List<Employee> employees = Arrays.asList(
            new Employee("John", 28, 75000),
            new Employee("Alice", 24, 85000),
            new Employee("Bob", 31, 80000)
        );
        // Sort by name (alphabetical)
        employees.sort((e1,e2) -> e1.name.compareTo(e2.name));
        System.out.println("Sorted by name: " + employees);
        // Sort by age
        employees.sort(Comparator.comparingInt(e -> e.age));
        System.out.println("Sorted by age: " + employees);
        // Sort by salary (descending)
        employees.sort((e1,e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("Sorted by salary (desc): " + employees);

        // Part b: Filtering and Sorting Students Using Streams
        System.out.println("\n== Part b: Filtering and Sorting Students with Streams ==");
        List<Student> students = Arrays.asList(
            new Student("Sam", 82.5),
            new Student("Vera", 90.0),
            new Student("Ram", 65.2),
            new Student("Ava", 75.5),
            new Student("Dev", 84.6)
        );
        List<String> topStudents =
            students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name)
                .collect(Collectors.toList());
        System.out.println("Students above 75%, sorted by marks: " + topStudents);

        // Part c: Stream Operations on Product Dataset
        System.out.println("\n== Part c: Product Stream Operations ==");
        List<Product> products = Arrays.asList(
            new Product("Pen", 5, "Stationery"),
            new Product("Notebook", 20, "Stationery"),
            new Product("Laptop", 50000, "Electronics"),
            new Product("Mobile", 25000, "Electronics"),
            new Product("Apple", 30, "Grocery"),
            new Product("Banana", 10, "Grocery"),
            new Product("TV", 35000, "Electronics")
        );

        // Group by category
        Map<String, List<Product>> grouped = products.stream()
            .collect(Collectors.groupingBy(p -> p.category));
        System.out.println("Grouped by category:");
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list);
        });

        // Most expensive product in each category
        Map<String, Optional<Product>> maxByCategory = products.stream()
            .collect(Collectors.groupingBy(
                p -> p.category,
                Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
            ));
        System.out.println("Most expensive in each category:");
        maxByCategory.forEach((cat, prod) -> {
            prod.ifPresent(product -> System.out.println(cat + ": " + product));
        });

        // Average price of all products
        double avgPrice = products.stream()
            .collect(Collectors.averagingDouble(p -> p.price));
        System.out.printf("Average product price: %.2f\n", avgPrice);

        sc.close();
    }
}
