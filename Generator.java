/*

Name: Javid Mammadli

Project: Assignment 1

Class: Object Oriented Analysis & Design

Date: 2026-02-09

*/

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

// Class Definition: Generator class that generates random numbers, finds statistics (count, mean, std deviation, min/max) and displays the results
public class Generator {
    // Class Attribute + Accessibility: private restricts access to this class only
    private Random r = new Random(); // Object Instantiation

    // Method Definition: generates an ArrayList of randomly generated number between [0, 1)
    public ArrayList<Double> populate(int n, int randNumGen) {
        ArrayList<Double> list = new ArrayList<>(); // Object Instantiation

        if (randNumGen < 1 || randNumGen > 3) {
            throw new IllegalArgumentException(
                "Random number generator variable must be 1 (java.util.Random), 2 (Math.random()) or 3 (java.util.concurrent.ThreadLocalRandom)"
            );
        }
        for (int i = 0; i < n; i++) {
            if (randNumGen == 1) {
                double res = r.nextDouble();
                list.add(res);
            }
            else if(randNumGen == 2) {
                double res = Math.random();
                list.add(res);
            }
            else if(randNumGen == 3) {
                double res = ThreadLocalRandom.current().nextDouble();
                list.add(res);
            }
        }
        
        return list;
    }
    
    // Method Definition: calculates the statistics based on the Array of randomly generated values
    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        // number of elements
        int n = randomValues.size();

        // mean
        double sum = 0;
        for(double x : randomValues) {
            sum += x;
        }
        double mean = sum / n;

        // standard deviation
        double sqSum = 0;
        for (double x : randomValues) {
            sqSum += Math.pow(x - mean, 2);
        }
        
        double stddev = Math.sqrt(sqSum / (n - 1));

        // min max
        double min = 1;
        double max = 0;
        for (double x : randomValues) {
            if(x < min) {
                min = x;
            }
            if(x > max) {
                max = x;
            }
        }
            ArrayList<Double> stats = new ArrayList<>();
            stats.add((double) n);
            stats.add(mean);
            stats.add(stddev);
            stats.add(min);
            stats.add(max);
            
            return stats;
    }

    // Method Definition: displays the statistics with a  properly aligned header (can be toggled on and off)
    void display(ArrayList<Double> results, boolean headerOn){
        if (headerOn) {
            System.out.printf("%-6s %-10s %-10s %-10s %-10s%n","N", "Mean", "StdDev", "Min", "Max");
            System.out.println("-----------------------------------------------");
        }

         System.out.printf("%-6.0f %-10.4f %-10.4f %-10.4f %-10.4f%n",results.get(0), results.get(1),results.get(2), results.get(3), results.get(4));
    }
    
    // Method Definition: runs all methods for 3 random arrays with all 3 possible randomization methods printing 9 results
    void execute(){
        int[] nValues = {10, 50, 100};

        for(int n : nValues) {
            for(int i = 1; i <= 3; i++) {
                ArrayList<Double> values = populate(n, i);
                ArrayList<Double> stats = statistics(values);

                display(stats, true);
                System.out.println();
                System.out.println();

            }
        }
    }

    // Method Definition: Main 
    public static void main(String[] args) {
        Generator g = new Generator();
        g.execute();
    }
}


