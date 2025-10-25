import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("========== output ==========");
        System.out.println("My name is " + name);
    }
}
