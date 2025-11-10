package productsalesreport;

import java.util.*;

public class ProductSalesReport {

    public static void main(String[] args) {
        // Example product sales data (in dollars)
        // Rows = Years, Columns = Quarters
        double[][] sales = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        // Compute the stats
        double totalSales = 0;
        double maxSales = sales[0][0];
        double minSales = sales[0][0];
        int count = 0;

        // Use nested loops to process the 2D array
        for (int year = 0; year < sales.length; year++) {
            for (int quarter = 0; quarter < sales[year].length; quarter++) {
                double value = sales[year][quarter];
                totalSales += value;
                count++;

                if (value > maxSales) maxSales = value;
                if (value < minSales) minSales = value;
            }
        }

        double averageSales = totalSales / count;

        // Display per-year totals and averages (1D processing)
        double[] yearlyTotals = new double[sales.length];
        for (int year = 0; year < sales.length; year++) {
            double sum = 0;
            for (int quarter = 0; quarter < sales[year].length; quarter++) {
                sum += sales[year][quarter];
            }
            yearlyTotals[year] = sum;
        }

        // Generate report
        System.out.println("==========================================");
        System.out.println("      PRODUCT SALES REPORT - 2025 ");
        System.out.println("==========================================");
        

        
        System.out.println("------------------------------------------");
        System.out.printf("Total Sales: $%.2f%n", totalSales);
        System.out.printf("Average Sales: $%.2f%n", averageSales);
        System.out.printf("Maximum Sale: $%.2f%n", maxSales);
        System.out.printf("Minimum Sale: $%.2f%n", minSales);
        System.out.println("==========================================");
    }
}

