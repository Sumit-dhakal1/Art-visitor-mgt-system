/**
 * Subclass of ArtGalleryVisitor for representing the elite visitor.
 * StandardVisitor is capturing the properties of ArtGalleryVisitor by  extends used as inheritance 
 * 
 * @author Sumit Dhakal
 */

public class EliteVisitor extends ArtGalleryVisitor {

    // New attributes are added 
    private boolean assignedPersonalArtAdvisor;
    private boolean exclusiveEventAccess;

    // Constructor is created to accept the input from the User
    public EliteVisitor(int visitorId, String fullName, String gender, String contactNumber,
                        String registrationDate, double ticketCost, String ticketType) {
                            
        //super calls the constructor of parent class
        
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
    }

    /**
     * Accessor Method i.e. Getter method
     * Helps to access the value of private field
     */
    
    public boolean getAssignedPersonalArtAdvisor() {
        return assignedPersonalArtAdvisor;
    }

    public boolean getExclusiveEventAccess() {
        return exclusiveEventAccess;
    }

    /**
     * Selects a personal art advisor if reward points is above 5000.
     */
    
    public boolean assignPersonalArtAdvisor() {
        if (rewardPoints > 5000) {
            assignedPersonalArtAdvisor = true;
        }
        return assignedPersonalArtAdvisor;
    }

    /**
     * Only EventAcess is available if a visitor is assigned to PersonalArtAdvisor
     * Returns the current value of exclusiveEventAccess
     */
    public boolean grantExclusiveEventAccess() {
        if (assignedPersonalArtAdvisor) {
            exclusiveEventAccess = true;
        }
        return exclusiveEventAccess;
    }
    

    // Buy product (override from abstract class)
    /**
     * Method for Buying the product and override from abstract class
     * automated the purchase process 
     * Visitor must log a visit before buying the product
     * Check if the artwork hasn't  been purchased
     */
    
    @Override
    public String buyProduct(String artworkName, double artworkPrice) {
        if (!isActive) {
            return "Visitor must log a visit before making a purchase.";
        }
        if (this.artworkName == null || !this.artworkName.equals(artworkName)) {//artwork of prefered name should have been bought
            this.artworkName = artworkName;
            this.artworkPrice = artworkPrice;
            this.isBought = true;
            this.buyCount++;//increases buycount by 1
            return "Artwork '" + artworkName + "' purchased successfully!";
        } else {
            return "You have already purchased this artwork.";
        }
    }

    /**
     * Method for calculating discount
     * Calculates a discount of 40% after buying the artwork for elite visitor
     */
    
    @Override
    public double calculateDiscount() {
        if (!isBought) {
            return 0;
        }
        else{
        discountAmount = artworkPrice * 0.40;
        finalPrice = artworkPrice - discountAmount;
        return discountAmount;
    }
    }
    
    /** For calculating RewardPoint of EliteVisitor
     *  If anything is not bought,it returns 0 as reward point
     *  If something is bought,it calculates the reward point
     *  1 Rs= 10 reward points
     */
    
    @Override
    public double calculateRewardPoint() {
        if (!isBought) {
            return 0;
        }
        else{
        rewardPoints = rewardPoints + (finalPrice * 10);
        return rewardPoints;
    }
    }
    
    /**For cancelling the artwork bought
     * If cancellimit is reached, visitor account  will be deactivated
     * 5% fee is required to refund the amount
     * Reward point is deducted (10 points per Rupees)
     */
    
    @Override
    public String cancelProduct(String artworkName, String cancellationReason) {
        if (cancelCount >= cancelLimit) {
            terminateVisitor();
            return "Cancellation limit reached. Visitor account has been terminated.";
        }
        
        if (buyCount > 0 && this.artworkName != null && this.artworkName.equals(artworkName)) {
            this.artworkName = null;
            this.isBought = false;
            refundableAmount = artworkPrice - (artworkPrice * 0.05); // 5% cancellation fee
            rewardPoints = rewardPoints - (finalPrice * 10); // deduct reward points
            buyCount--;
            cancelCount++;
            this.cancellationReason = cancellationReason;
            return "Artwork cancelled. Refundable amount: Rs. " + refundableAmount;
        } else if (buyCount == 0) {
            return "No artwork to cancel.";
        } else {
            return "Artwork name incorrect. Cancellation failed.";
        }
    }

 
    /**
     * Bill generation for EliteVisitor
     * Purchase should be made 
     */
    
    @Override
    public void generateBill() {
        if (!isBought) {
            System.out.println("No purchase has been made to generate a bill.");
            return;
        }
        else{
        System.out.println(" Elite Visitor Bill ");
        System.out.println("Visitor ID: " + visitorId);
        System.out.println("Visitor Name: " + fullName);
        System.out.println("Artwork Name: " + artworkName);
        System.out.println("Artwork Price: Rs. " + artworkPrice);
        System.out.println("Discount Amount: Rs. " + discountAmount);
        System.out.println("Final Price: Rs. " + finalPrice);
    }
    }

    /**
     * terminateVisitor method decativates the visitor account
     * visitcount,cancelcount,resetpoints will be cleared
     * Account will be terminated if cancellation limit is reached to 3 times
     */
    
    private void terminateVisitor() {
        isActive = false;
        assignedPersonalArtAdvisor = false;
        exclusiveEventAccess = false;
        visitCount = 0;
        cancelCount = 0;
        rewardPoints = 0;
    }

    /**
     * Super.display calls the display() method of parent class i.e. artgalleryvisitor
     */
    
    @Override
    public void display() {
        super.display();
        System.out.println("Assigned Personal Art Advisor: " + assignedPersonalArtAdvisor);
        System.out.println("Exclusive Event Access: " + exclusiveEventAccess);
    }
}