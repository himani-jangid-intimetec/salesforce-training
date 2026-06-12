@isTest

private class CustomerBulkInsertServiceTest {
	@isTest
    static void testBulkInsert() {
        Test.startTest();
        CustomerBulkInsertService.createCustomers();
        Test.stopTest();
        
        Integer totalCustomers = [
            SELECT Count()
            FROM Actual_Customer__c
        ];
        
        System.assertEquals(200, totalCustomers);
    }
}