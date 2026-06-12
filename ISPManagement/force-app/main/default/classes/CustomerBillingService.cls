public class CustomerBillingService {

    public static void calculateAnnualBill() {

        List<Actual_Customer__c> customers =
            [SELECT Id,
                    Name,
                    Monthly_Bill__c
             FROM Actual_Customer__c];

        for(Actual_Customer__c c : customers) {

            Decimal annualBill = c.Monthly_Bill__c * 12;

            System.debug('Customer: ' + c.Name);
            System.debug('Annual Bill: ' + annualBill);
        }
    }
}