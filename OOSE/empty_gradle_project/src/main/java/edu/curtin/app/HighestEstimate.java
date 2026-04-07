package edu.curtin.app;

import java.util.*;
import java.io.*;


public class HighestEstimate implements Estimation {
    // Override the method in the Estimation interface and finding the highest estimate
    @Override
    public int estimateEffort(List<Integer> estimates) {
        // Use Collections.max method to find the highest estimate in the list
        return Collections.max(estimates);
    }
}
