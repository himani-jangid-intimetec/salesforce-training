public class PotentialCustomerService {
    public static void deactivateCustomers() {
        Date sixMonthsAgo = System.today().addMonths(-6);
        List<Potential_Customer__c> customers = [
            SELECT Id,
            	   Active_Status__c,
            	   LastModifiedDate
            FROM Potential_Customer__c
            WHERE LastModifiedDate < :sixMonthsAgo
        ];
        
        for(Potential_Customer__c customer : customers) {
            customer.Active_Status__c = 'Inactive';
        }
        
        update customers;
    }
}