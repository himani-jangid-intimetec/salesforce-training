public class SMSAlertService {
	@future
    public static void sendSMS(
    	List<Id> customerIds
    ) {
        List<Actual_Customer__c> customers = [
            SELECT Id,
            	   Name,
                   Phone__c,
                   Pending_Days__c
            FROM Actual_Customer__c
            WHERE Id IN :customerIds
        ];
        
        for(Actual_Customer__c customer : customers) {
            if(customer.Pending_Days__c > 10) {
                System.debug(
                	'SMS sent to: ' +
                    customer.Phone__c
                );
            }
        }
    }
}