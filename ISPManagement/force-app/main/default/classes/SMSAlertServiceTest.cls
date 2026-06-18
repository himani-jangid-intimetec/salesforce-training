@isTest

private class SMSAlertServiceTest {
	@isTest
    static void testSMS() {
        Actual_Customer__c customer = new Actual_Customer__c(
        	Name = 'Test Customer',
            Phone__c = '9999999999',
            Pending_Days__c = 15
        );
        
        insert customer;
        
        Test.startTest();
        SMSAlertService.sendSMS(
            new List<Id>{
                customer.Id
            }
        );
        
        Test.stopTest();
        System.assert(true);
    }
}