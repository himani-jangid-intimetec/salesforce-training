public class CustomerDiscountService {
    public static void calculateDiscount(
    	List<Actual_Customer__c> customers
    ) {
        Set<Id> planIds = new Set<Id>();
        
        for(Actual_Customer__c customer : customers) {
            if(customer.Plan_Detail__c != null) {
                planIds.add(customer.Plan_Detail__c);
            }
        } 
        
        Map<Id, Plan_Detail__c> planMap = new Map<Id, Plan_Detail__c>([
            SELECT Id,
            	Price__c,
            	Discount_Percentage__c
            FROM Plan_Detail__c
            WHERE Id IN :planIds
            	
        ]);
        
        for(Actual_Customer__c customer : customers) {
            if(customer.Plan_Detail__c != null) {
                Plan_Detail__c plan = planMap.get(customer.Plan_Detail__c);
                
                Decimal discountAmount = plan.Price__c * (plan.Discount_Percentage__c / 100);
                
                customer.Final_Amount_Payable__c = plan.Price__c - discountAmount;
            }
        }
    }
}