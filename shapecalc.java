import java.util.Scanner;
public class Main {
    public static void showMenu() {
        System.out.println("choose the shape: ");
        System.out.println("1. Rectangle ");
        System.out.println("2. Triangle: ");
        System.out.println("3. Circle: ");
        System.out.println("4. exit: ");
    }
    public static int getPositiveInt(Scanner scanner) {
        int numbers;
        while (true) {
            if (scanner.hasNextInt()) {
                numbers = scanner.nextInt();
                if (numbers > 0) ;
                return numbers;
            } else {
                scanner.next();
            }
            System.out.println("Enter positive integer: ");
        }
    }
public static double rectangleArea(double length, double width) {
    return length * width;
}
public static double rectanglePerimeter(double length,double width) {
        return (length + width) * 2;
}
public static double triangleArea(double height, double side) {
        return height + side / 2;
}
public static double trianglePerimeter(double a, double b, double c) {
    return a + b + c;
}
    public static double circleArea(double radius) {
        return Math.PI * radius;
    }
    public static double circlePerimeter(double radius) {
        return 2 * Math.PI * radius;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            System.out.print("Choose an option: ");
            choice = getPositiveInt(scanner);

            switch (choice) {
                case 1:  // Rectangle
                    System.out.println("Rectangle Selected.");
                    System.out.print("Find (1) Area or (2) Perimeter? ");
                    int rectChoice = getPositiveInt(scanner);

                    System.out.print("Enter length: ");
                    double length = getPositiveInt(scanner);

                    System.out.print("Enter width: ");
                    double width = getPositiveInt(scanner);

                    if (rectChoice == 1) {
                        System.out.println("Rectangle Area = " + rectangleArea(length, width));
                    } else {
                        System.out.println("Rectangle Perimeter = " + rectanglePerimeter(length, width));
                    }
                    break;

                case 2:  // Triangle
                    System.out.println("Triangle Selected.");
                    System.out.print("Find (1) Area or (2) Perimeter? ");
                    int triChoice = getPositiveInt(scanner);

                    if (triChoice == 1) {
                        System.out.print("Enter base: ");
                        double base = getPositiveInt(scanner);

                        System.out.print("Enter height: ");
                        double height = getPositiveInt(scanner);

                        System.out.println("Triangle Area = " + triangleArea(base, height));

                    } else {
                        System.out.print("Enter side a: ");
                        double a = getPositiveInt(scanner);
                        System.out.print("Enter side b: ");
                        double b = getPositiveInt(scanner);
                        System.out.print("Enter side c: ");
                        double c = getPositiveInt(scanner);

                        System.out.println("Triangle Perimeter = " + trianglePerimeter(a, b, c));
                    }
                    break;

                case 3:  // Circle
                    System.out.println("Circle Selected.");
                    System.out.print("Find (1) Area or (2) Circumference? ");
                    int circChoice = getPositiveInt(scanner);

                    System.out.print("Enter radius: ");
                    double radius = getPositiveInt(scanner);

                    if (circChoice == 1) {
                        System.out.println("Circle Area = " + circleArea(radius));
                    } else {
                        System.out.println("Circle Circumference = " + circlePerimeter(radius));
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

            System.out.println();

        } while (choice != 4);
    }



        }