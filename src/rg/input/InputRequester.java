package rg.input;

import java.util.Scanner;

public class InputRequester {

    Scanner scanner;

    public InputRequester() {
        scanner = new Scanner(System.in);
    }

    public String requestInput() {
        return scanner.nextLine();
    }

    public String requestInput(String message) {
        System.out.print(message);
        System.out.flush();
        return scanner.nextLine();
    }
}
