package edu.curtin.app;
import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

public class EstimationService {
    private static final Logger logger = Logger.getLogger(EstimationService.class.getName());
    protected int numberOfEstimators;
    protected Estimation estimation;
    protected final Scanner scanner;

    // Constructors
    public EstimationService() {
        numberOfEstimators = 3; // Default number of estimators
        estimation = new Revise(); // Default estimation method 
        scanner = new Scanner(System.in);
    }


    // Method to estimate effort for a task

    public void estimateEffort(Task task) {

        // Prompt estimators to provide their estimates

        List<Integer> estimates = new ArrayList<>();
        for (int i = 0; i < numberOfEstimators; i++) {
            System.out.print("Estimate from estimator " + (i + 1) + ": ");
            int estimate = checkInteger();  // Validate input as integer
            estimates.add(estimate);
        }

        // If Estimates are different it will will reconcile the estimate
        
        if (haveDifferentEstimates(estimates)) {
            System.out.println("Estimates are different. Reconciling them.");
            
        } else {
            // If same it will set the estimate which is same
            task.setEffortEstimate(estimates.get(0));
            System.out.println("Set Effort Estimate: " + estimates.get(0) );
            return;
        }

        int reconciledEstimate = estimation.estimateEffort(estimates);
        System.out.println("Reconciled Estimate: " + reconciledEstimate);
        task.setEffortEstimate(reconciledEstimate);
    }
    // Method to check if there are different estimates among estimators
    private boolean haveDifferentEstimates(List<Integer> estimates) {

        int firstEstimate = estimates.get(0);

        for (int i = 1; i < estimates.size(); i++) {
            if (estimates.get(i) != firstEstimate) {
                return true;  // Different estimates
            }
        }
        return false;  // All estimates are the same
    }

    // Configure the estimation service
    public void configure() {
        // Change the number of estimators
        System.out.println("Enter the number of estimators:");

        numberOfEstimators = checkInteger();
        // Show options for reconciliation approach
        System.out.println("Choose a new reconciliation approach:");
        System.out.println("1. Take the highest estimate");
        System.out.println("2. Take the median estimate");
        System.out.println("3. Ask the estimators to discuss and revise");

        int choice = checkInteger();
        switch (choice) {
            case 1:
                estimation = new HighestEstimate(); // Change to highest estimate method
                break;
            case 2:
                estimation = new MedianEstimate();  // Change to median estimate method
                break;
            case 3:
                estimation = new Revise(); // Change to revise estimate method
                break;
            default:
                System.out.println("Invalid choice. Choose between 1 - 3.");
                break;
        }
    }
    // Method to validate input as integer
    private int checkInteger() {
        int input;
        while (true) {
            try {
                input = Integer.parseInt(scanner.next());
                break; 
            } catch (NumberFormatException e) {
                
                logger.log(Level.WARNING, "Invalid input. Input not an integer.",e);
                System.err.println("Please enter a integer: " + e.getMessage());
            }
        }
        return input;
    }
    
}
