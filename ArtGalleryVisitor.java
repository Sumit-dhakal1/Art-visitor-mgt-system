/** Root class for Art Gallery Visiting System
 * This class contains  attributes and methods for all Visitor
 * @author  Sumit Dhakal
 */



 public abstract class ArtGalleryVisitor {
    
    // declaring a instance variable and use of protected class

    protected int visitorId;
    protected int visitCount;
    protected int cancelCount;
    protected int buyCount;
    
    protected String fullName,gender,contactNumber,registrationDate,ticketType,cancellationReason,artworkName;
    
    protected double ticketCost;
    protected double rewardPoints;
    protected double refundableAmount;
    protected double finalPrice;
    protected double discountAmount;
    protected double  artworkPrice;
     
    protected final int cancelLimit = 3;   //cancellation is allowed only 3 times
    protected boolean isActive;
    protected boolean isBought;
    
     /**
     *  
     * @param visitorId includes the id of Visitor
     * @param fullName includes the name of visitor
     * @param registrationDate includes the ticket bought date of Visitor
     * @param contactNumber includes the phone number of Visitor
     * @param ticketType includes the type of ticket bought by Visitor
     * @param gender includes the gender of Visitor
     * @param ticketCost includes the cost of ticket of Visitor
     * @param finalPrice includes the totalcost of the Visitor
     */
    


    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber,
                             String registrationDate, double ticketCost, String ticketType) {
                                 
        // Constructor and  use of this keyword to refer a instance variable    
          
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.registrationDate = registrationDate;
        this.ticketCost = ticketCost;
        this.ticketType = ticketType;

        this.visitCount = 0;
        this.rewardPoints = 0;
        this.cancelCount = 0;
        this.buyCount = 0;
        this.discountAmount = 0;
        this.finalPrice = 0;
        this.refundableAmount = 0;
        this.isActive = false;
        this.isBought = false;
        this.cancellationReason = "";
        this.artworkName = "";
        this.artworkPrice = 0;
    }
    

    /**
     *  Declaring Acessor method i.e. Getter method
     *  Helps to access the value of protected data
     */
    
    
    public int getVisitorId() {
        return visitorId; 
    }
    
    public String getFullName() {
        return fullName; 
    }
    
    public String getGender() {
        return gender;
    }
    public String getContactNumber(){
        return contactNumber; 
    }
    public String getRegistrationDate() {
        return registrationDate; 
    }
    public double getTicketCost() { 
        return ticketCost; 
    }
    public String getTicketType() { 
        return ticketType;
    }
    public int getVisitCount() {
        return visitCount;
    }
    public double getRewardPoints() { 
        return rewardPoints; 
    }
    public int getCancelLimit() { 
        return cancelLimit; 
    }
    public int getCancelCount() {
        return cancelCount; 
    }
    public String getCancellationReason() {
        return cancellationReason; 
    }
    public double getRefundableAmount() {
        return refundableAmount;
    }
    public boolean getIsActive() { 
        return isActive; 
    }
    public boolean getIsBought() {
        return isBought; 
    }
    public int getBuyCount() {
        return buyCount; 
    }
    public double getFinalPrice() { 
        return finalPrice; 
    }
    public double getDiscountAmount() { 
        return discountAmount; 
    }
    public String getArtworkName() { 
        return artworkName; 
    }
    public double getArtworkPrice() {
        return artworkPrice; 
    }

    /**
     *  Declaring Mutator method i.e. Setter method
     *  Helps to edit the value or update for protected variable
     */
    
    
    public void setFullName(String fullName) {
        this.fullName = fullName; 
    }
    public void setGender(String gender) {
        this.gender = gender; 
    }
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    
    /** setter method
     *  Records the visitor visit in artgallery and increases the visit count by 1
     *  Sets isActive attributes to True
     */
    
    
    public void logVisit() {
        visitCount++;
        isActive = true;
    }

    
    //Abstract Methods for implementing in subclasses
     
    public abstract String buyProduct(String artworkName, double artworkPrice);
    public abstract double calculateDiscount();
    public abstract double calculateRewardPoint();
    public abstract String cancelProduct(String artworkName, String cancellationReason);
    public abstract void generateBill();
    

    //using Display method to show the details information of visitor
    public void display() {
        System.out.println("Visitor ID: " + visitorId);
        System.out.println("Full Name: " + fullName);
        System.out.println("Gender: " + gender);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Registration Date: " + registrationDate);
        System.out.println("Ticket Cost: " + ticketCost);
        System.out.println("Ticket Type: " + ticketType);
        System.out.println("Visit Count: " + visitCount);
        System.out.println("Reward Points: " + rewardPoints);
        System.out.println("Cancel Limit: " + cancelLimit);
        System.out.println("Cancel Count: " + cancelCount);
        System.out.println("Cancellation Reason: " + cancellationReason);
        System.out.println("Refundable Amount: " + refundableAmount);
        System.out.println("Is Active: " + isActive);
        System.out.println("Is Bought: " + isBought);
        System.out.println("Buy Count: " + buyCount);
        System.out.println("Final Price: " + finalPrice);
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Artwork Name: " + artworkName);
        System.out.println("Artwork Price: " + artworkPrice);
    }
}