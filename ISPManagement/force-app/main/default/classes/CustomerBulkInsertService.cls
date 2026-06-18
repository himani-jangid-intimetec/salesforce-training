public class CustomerBulkInsertService {
    public static void createCustomers() {
        List<Actual_Customer__c> customerList = new List<Actual_Customer__c>();
        
        for(Integer index = 1; index <= 200; index++) {
            Actual_Customer__c customer = new Actual_Customer__c();
            customer.Name = 'Customer ' + index;
            customer.GST_Number__c = 'GST123456789012';
            customer.Phone__c = '0987654321';
            customerList.add(customer);
        }
        
        insert customerList;
        System.debug(
        	'Inserted Records: ' +
            customerList.size()
        );
    }
}