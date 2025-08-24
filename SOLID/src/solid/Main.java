package solid;

import solid.SingleResponsibility.Invoice;
import solid.SingleResponsibility.InvoicePrinter;

public class Main {
    public static void main(String[] args) {
        // --- SRP Demo ---
        Invoice invoice = new Invoice("INV001", 5000);
        InvoicePrinter printer = new InvoicePrinter();
        printer.print(invoice);
    }
}