package edu.curtin.app;

import java.util.*;
import java.io.*;


public class Revise implements Estimation {
    // Override the method in the Estimation interface to revise it
    @Override
    public int estimateEffort(List<Integer> estimates) {
        System.out.println("Estimates differ: " + estimates);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a revised estimate: ");
        int revisedEstimate = scanner.nextInt();
        return revisedEstimate;
    }
}
