@isTest

private class CustomerTriggerTest {
	@isTest
    static void testPlanAndDiscountCalculation() {
        Plan_Detail__c plan = new Plan_Detail__c(
        	Name = 'Premium Plan',
            Price__c = 1000,
            Discount_Percentage__c = 20
        );
        
        insert plan;
        
        Actual_Customer__c customer = new Actual_Customer__c(
        	Name = 'Rahul',
            GST_Number__c = 'GST123456789012',
            Phone__c = '0987654321',
            Plan_Detail__c = plan.Id
        );
        
        insert customer;
        
        customer = [
            SELECT Current_Active_Plan__c,
            	   Final_Amount_Payable__c
            FROM Actual_Customer__c
            WHERE Id = :customer.Id
        ];
        
        System.assertEquals(
        	'Premium Plan',
            customer.Current_Active_Plan__c
        );
        
        System.assertEquals(
        	800,
            customer.Final_Amount_Payable__c
        );
    }
}