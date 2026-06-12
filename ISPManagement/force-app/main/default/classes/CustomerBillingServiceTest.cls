@isTest

private class CustomerBillingServiceTest {
	@isTest
    static void testCalculateAnnualBill() {
        Actual_Customer__c customer = new Actual_Customer__c(
        	Name = 'Test Customer',
            GST_Number__c = 'GST123456789012',
            Phone__c = '0987654321',
            Monthly_Bill__c = 500
        );

        insert customer;
        
        Test.startTest();
        CustomerBillingService.calculateAnnualBill();
        Test.stopTest();
        
        System.assertEquals(
        	500,
            [
                SELECT Monthly_Bill__c
                FROM Actual_Customer__c
                WHERE Id = :customer.Id
            ]
            .Monthly_Bill__c
        );
    }
}