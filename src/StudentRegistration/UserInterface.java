package StudentRegistration;

import java.util.Scanner;
import java.util.jar.Attributes.Name;

public class UserInterface {
    private Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.print("Command: ");
            String command = scanner.nextLine();

            if (command.equals("register")) {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Surname: ");
                String surname = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Personal code: ");
                String PersonalCode = scanner.nextLine();
                System.out.print("Registration date and time: ");
                String RegistrationDateNTime = scanner.nextLine();
            }

            if (command.equals("show")) {
                System.out.println("+--------------------------------------+");
                System.out.println("| Name | Surname | Email | Personal code | Registration date and time |");
                System.out.println("+--------------------------------------+");
                System.out.println("| " + name + " | " + surname + " | " + email + " | " + PersonalCode + " | " + RegistrationDateNTime + " |");
                System.out.println("+--------------------------------------+");
            }

            if (command.equals("remove")) {
                System.out.println("Who do you want to remove?");
                System.out.print("Personal code: ");
                String PersonalCode = scanner.nextLine();
            }
        }
    } 
}