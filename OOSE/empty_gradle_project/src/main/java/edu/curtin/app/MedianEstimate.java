package edu.curtin.app;

import java.util.*;
import java.io.*;


public class MedianEstimate implements Estimation {
    // Override the method in the Estimation interface and finding the median
    @Override
    public int estimateEffort(List<Integer> estimates) {
        // Sorting the estimates and returning the midNumber
        Collections.sort(estimates);
        int midNumber = estimates.size() / 2;
        return estimates.get(midNumber);
    }
}
