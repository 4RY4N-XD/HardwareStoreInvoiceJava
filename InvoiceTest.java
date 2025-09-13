public class InvoiceTest {
    public static void main(String[] args) {
        // Create an Invoice object
        Invoice invoice = new Invoice("1234", "Laptop", 2, 750.00);

        // Display initial values
        System.out.println("Part Number: " + invoice.getPartNumber());
        System.out.println("Part Description: " + invoice.getPartDescription());
        System.out.println("Quantity: " + invoice.getQuantity());
        System.out.println("Price per Item: ₹" + invoice.getPricePerItem());

        // Modify values using setters
        invoice.setQuantity(3);
        invoice.setPricePerItem(700.00);

        // Display updated values
        System.out.println("\nUpdated Quantity: " + invoice.getQuantity());
        System.out.println("Updated Price per Item: ₹" + invoice.getPricePerItem());

        // Calculate and display invoice amount
        double invoiceAmount = invoice.getInvoiceAmount();
        System.out.println("\nTotal Invoice Amount: ₹" + invoiceAmount);
    }
}