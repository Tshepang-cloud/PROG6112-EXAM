package productsalesreport;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductSalesTest {

    // Sample 2D sales data for testing
    private final int[][] productSales = {
        {15000, 18000, 17500, 20000}, // Year 1
        {22000, 19500, 21000, 23000}  // Year 2
    };

    private final ProductSales ps = new ProductSales();

    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int expected = 15000 + 18000 + 17500 + 20000 + 22000 + 19500 + 21000 + 23000;
        int actual = ps.TotalSales(productSales);

        assertEquals(expected, actual,
                "TotalSales() should correctly sum all quarterly sales values.");
    }

    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        int total = 15000 + 18000 + 17500 + 20000 + 22000 + 19500 + 21000 + 23000;
        double expected = (double) total / 8; // 8 quarters total
        double actual = ps.AverageSales(productSales);

        assertEquals(expected, actual, 0.001,
                "AverageSales() should correctly compute the mean across all quarters.");
    }

    private static class ProductSales {

        public ProductSales() {
        }

        private double AverageSales(int[][] productSales) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private int TotalSales(int[][] productSales) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}
