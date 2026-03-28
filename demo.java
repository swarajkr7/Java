import java.util.Scanner;
class demo{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name;
        name = scanner.nextLine();
        System.out.println("Good Morning:"+ name);
    }
}