package org.test.utils;

import java.util.Scanner;

public class ScannerSingleton {
    private final Scanner scanner;
    private static ScannerSingleton scannerSingleton;

    private ScannerSingleton() {
        scanner = new Scanner(System.in);
    }

    public static ScannerSingleton getInstance() {
        if(scannerSingleton == null) scannerSingleton = new ScannerSingleton();
        return scannerSingleton;
    }

    public Scanner getScanner() {
        return scanner;
    }
}
