package utils;

import java.util.Scanner;

public class ScannerUtils {

    private static final Scanner sc = new Scanner(System.in);

    public static String ask(String message) {
        System.out.println(message);
        var answer = sc.nextLine();
        return answer;
    }
    
}
