/**
 *  Subclass of Artgallery visitor for representing the standard visitor  
 *  StandardVisitor is capturing the properties of ArtGalleryVisitor by  extends used as inheritance  
 *
 * @author Sumit Dhakal
 */


public class StandardVisitor extends ArtGalleryVisitor {

    //  New attributes are added
    private boolean isEligibleForDiscountUpgrade;
    private final int visitLimit = 5; //Each Visitor can visit only 5 times
    private float discountPercent;

    // Constructor is created to accept the input from User
    public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber,
                           String registrationDate, double ticketCost, String ticketType) {
        //super calls the constructor of parent class 
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        
        this.isEligibleForDiscountUpgrade = false;
        this.discountPercent = 0.10f; 
    }

    /**Accessor Method i.e. Getter method
     *  it Helps to access the value of private field
     * it Helps to display in display() method of artgallery visitor
     */
    
    public boolean getIsEligibleForDiscountUpgrade() { 
        return isEligibleForDiscountUpgrade; 
    }
    public int getVisitLimit() { 
        return visitLimit; 
    }
    public float getDiscountPercent() { 
        return discountPercent; 
    }

   /**
    * Method to increase discount from 10%-15%
    * Visitor need to visit the gallery more than the limit assigned
    * If visitor is not eligible for 15% discount, he will get 10% discount
    */
    
    public boolean checkDiscountUpgrade() {
        if (visitCount >= visitLimit) {
            isEligibleForDiscountUpgrade = true;
            discountPercent = 0.15f; 
        }
        return isEligibleForDiscountUpgrade;
    }

  
    /** For purchasing Artwork
     * @override is implementing the abstract method from artgallery visitor
     * Must Login before purchasing the art
     */
    
    @Override
    public String buyProduct(String artworkName, double artworkPrice) {
        if (!isActive) {
            return "Visitor must log a visit before making a purchase.";
        }
        if (this.artworkName == null || !this.artworkName.equals(artworkName)) {// visitor hasn't bought any artwork yet , then purchase is allowed
            this.artworkName = artworkName;
            this.artworkPrice = artworkPrice;
            this.isBought = true;// declares visitor has bought something
            this.buyCount++;//increases the count by 1
            return "Artwork '" + artworkName + "' purchased successfully!";
        } else {
            return "You have already purchased this artwork.";
        }
    }

    
    /** For calculating Discount
     *  If an artwork is not bought, it doesnot calculate discount and returns 0 value
     *  If an artwork is bought, it calculate discount and after that it calculates finalPrice
     *  Calculations to find the discountamount and finalprice is given bellow
     */
    @Override
    public double calculateDiscount() {
        if (!isBought){ 
        return 0;
    }
        else{
        checkDiscountUpgrade();
        discountAmount = artworkPrice * discountPercent;
        finalPrice = artworkPrice - discountAmount;//final price is calculated if the artwork is bought
        return discountAmount;
    }
    }

    
    /** For calculating RewardPoint
     *  If anything is not bought,it returns 0 as reward point
     *  If something is bought,it calculates the reward point
     *  1 Rs.= 5 reward points
     */
    
    @Override
    public double calculateRewardPoint() {
        if (!isBought) {// if not bought
            return 0;
        }
        else{//if bought
            // Calculate discount first to ensure finalPrice is set
            calculateDiscount();
            rewardPoints = rewardPoints + (finalPrice * 5); 
            return rewardPoints;
        }
    }


    /**For cancelling the artwork bought
     * If cancellimit is reached, visitor account  will be decativated
     * to refund the amount 10% fee is required 
     * Reward point is deducted by (5 points per Rupees)
     * To cancel, you have to bought the art or artworkname should be match which you want to cancel
     */
    
    @Override
    public String cancelProduct(String artworkName, String cancellationReason) {
        if (cancelCount >= cancelLimit) {
            terminateVisitor();//visitor account will be deactivated
            return "Cancellation limit reached. Visitor account has been deactivated.";
        }

        if (buyCount > 0 && this.artworkName != null && this.artworkName.equals(artworkName)) {
            this.artworkName = null;
            this.isBought = false;
            refundableAmount = artworkPrice - (artworkPrice * 0.10); // 10% fee is not refundable
            rewardPoints = rewardPoints - (finalPrice * 5);//deducts the rewardpoints
            buyCount--;//decreases buy counting by 1
            cancelCount++;//increase cancellation counting by 1
            this.cancellationReason = cancellationReason;
            return "Artwork cancelled. Refundable amount: Rs. " + refundableAmount;
        } else if (buyCount == 0) { //if nothing is purchased
            return "No artwork to cancel.";
        } else { // if artwork name doesnot matches the criteria
            return "Artwork name incorrect. Cancellation failed.";
        }
    }

    /**
     * Bill is generated only if the artwork is purchased otherwise not
     * Generates.
     * Bill Method is created to generate the bill for the artwork purchased
     * 
     */
    
    @Override
    public void generateBill() {
        if (!isBought) { 
            System.out.println("No purchase has been made to generate a bill.");
            return;
        }
        System.out.println(" Bill Summary ");
        System.out.println("Visitor ID: " + visitorId);
        System.out.println("Visitor Name: " + fullName);
        System.out.println("Artwork Name: " + artworkName);
        System.out.println("Artwork Price: Rs. " + artworkPrice);
        System.out.println("Discount Amount: Rs. " + discountAmount);
        System.out.println("Final Price: Rs. " + finalPrice);
    }

   
    /**
     * terminateVisitor method decativates the visitor account
     * visitcount,cancelcount,resetpoints will be cleared
     * Account will be deactivated ,if cancellation limit is reached to 3
     */
    
    private void terminateVisitor() {
        isActive = false;
        isEligibleForDiscountUpgrade = false;
        visitCount = 0;
        cancelCount = 0;
        rewardPoints = 0;
    }

   
    /**
     * Super.display calls the display() method of parent class i.e. artgalleryvisitor
     * Visitor details are called below
     */
    
    @Override
    public void display() {
        super.display(); // Display base class info
        
        //standard visitor attributes
        System.out.println("Is Eligible For Discount Upgrade: " + isEligibleForDiscountUpgrade);
        System.out.println("Visit Limit: " + visitLimit);
        System.out.println("Discount Percent: " + discountPercent);
    }
}