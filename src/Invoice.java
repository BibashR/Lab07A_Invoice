import java.util.ArrayList;

public class Invoice {
    private ArrayList<LineItem> items = new ArrayList<>();

    public void addItem(LineItem item) {
        items.add(item);
    }

    public double getTotalAmount() {
        double total = 0;
        for (LineItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("                     INVOICE\n");
        sb.append("            Joe's Merchandise, 120 Pipin Rd, OH 42383\n");
        sb.append("==========================================================\n");
        sb.append(String.format("%-20s %5s %10s %10s\n", "Item", "Qty", "Price", "Total"));
        sb.append("----------------------------------------------------------\n");
        for (LineItem item : items) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("----------------------------------------------------------\n");
        sb.append(String.format("%-20s %5s %10s %10.2f\n", "", "", "Total Due:", getTotalAmount()));
        return sb.toString();
    }
}
