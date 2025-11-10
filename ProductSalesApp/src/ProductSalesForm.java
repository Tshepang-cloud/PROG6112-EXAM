// ======= paste inside the ProductSalesForm class =======

private static final double SALES_LIMIT = 500.0;

private java.util.List<double[]> salesData = new java.util.ArrayList<>();

// Call this when you want to refresh the UI after loading/updating salesData
private void processSalesData() {
    StringBuilder sb = new StringBuilder();
    sb.append("PRODUCT SALES DATA:\n--------------------------------\n");

    double totalSales = 0;
    int saleCount = 0;
    int overLimit = 0;
    int underLimit = 0;

    for (int y = 0; y < salesData.size(); y++) {
        sb.append("Year ").append(y + 1).append(": ");
        for (double s : salesData.get(y)) {
            sb.append(String.format("%.2f ", s));
            totalSales += s;
            saleCount++;
            if (s >= SALES_LIMIT) overLimit++;
            else underLimit++;
        }
        sb.append("\n");
    }

    double average = (saleCount > 0) ? totalSales / saleCount : 0.0;

    sb.append("--------------------------------\n");
    sb.append(String.format("Total Sales: %.2f\n", totalSales));
    sb.append(String.format("Average Sales: %.2f\n", average));

    // Update UI components (use the variable names you set in GUI builder)
    taSales.setText(sb.toString());
    lblTotal.setText(String.format("Total Sales: %.2f", totalSales));
    lblAverage.setText(String.format("Average Sales: %.2f", average));
    lblOver.setText("Sales Over Limit: " + overLimit);
    lblUnder.setText("Sales Under Limit: " + underLimit);
    lblYears.setText("Years Processed: " + salesData.size());
}

private void loadSalesFromFile(java.io.File file) {
    salesData.clear();
    try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(file))) {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            String[] tokens = line.split(",");
            double[] year = new double[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                year[i] = Double.parseDouble(tokens[i].trim());
            }
            salesData.add(year);
        }
        processSalesData();
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Error loading data: " + ex.getMessage(),
            "Load Error",
            javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}

private void saveSalesToFile(java.io.File file) {
    try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(file))) {
        for (double[] year : salesData) {
            for (int i = 0; i < year.length; i++) {
                bw.write(String.valueOf(year[i]));
                if (i < year.length - 1) bw.write(",");
            }
            bw.newLine();
        }
        javax.swing.JOptionPane.showMessageDialog(this, "Data saved!");
    } catch (Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Error saving data: " + ex.getMessage(),
            "Save Error",
            javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}
