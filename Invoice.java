// Q2.) Create a class called invoice that hardware store might use to represent an 
// invoice for an item sold at the store. An invoice should include four pieces of 
// information as instance variable  
//  a part number(type string) 
//  a part description(type string) 
//  a quantity of the item being purchased(type int)  
//  a price per item(double) 
// Your class should have a constructor that initialization the four instance variable . 
// Provide a set and a get method for each instance variable . In addition provide 
// method named getInvoiceAmount that calculate the invoice amount(i.e.  multiplies 
// the quantity per item ), then return the amount as a double value.If the quantity is not 
// positive it should be set to 0. If the price per item is not positive it should be set to 
// 0.0. Write test application named invoice test that demonstration class invoice 
// capabilities

class Invoice{

    private String partNumber;
    private String partDescription; 
    private int quantity;
    private double pricePerItem;

    // Constructor
    public Invoice(String partNumber, String partDescription, int quantity, double pricePerItem){
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.quantity = (quantity >  0 ) ? quantity : 0; // Ensure non-negative quantity
        this.pricePerItem = (pricePerItem > 0.0) ? pricePerItem : 0.0;
    }

    //getters
    public String getPartNumber(){
        return partNumber;
    }

    public String getPartDescription(){
        return partDescription;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getPricePerItem(){
        return pricePerItem;
    }

    //setters
    public void setPartNumber(String partNumber){
        this.partNumber = partNumber;
    }

    public void setPartDescription(String partDescription){
        this.partDescription = partDescription;
    }

    public void setQuantity(int quantity){
        if(quantity > 0){
            this.quantity = quantity;
        } else {
            this.quantity = 0; // Ensure non-negative quantity
        }
    }

    public void setPricePerItem(double pricePerItem){
        if(pricePerItem > 0.0){
            this.pricePerItem = pricePerItem;
        } else {
            this.pricePerItem = 0.0; // Ensure non-negative price
        }
    }

    // Method to calculate invoice amount
    public double getInvoiceAmount(){
        return quantity * pricePerItem;
    }

}