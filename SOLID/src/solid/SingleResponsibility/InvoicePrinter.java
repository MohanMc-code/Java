package solid.SingleResponsibility;

public class InvoicePrinter {
    public void print(Invoice invoice) {
        System.out.println("Invoice ID: " + invoice.getId() +
                ", Amount: " + invoice.getAmount());
    }
}
