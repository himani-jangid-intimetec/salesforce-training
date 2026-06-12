public with sharing class InvoiceController {
    public Actual_Customer__c customer { get; set; }
    
    public InvoiceController() {
        Id customerId = ApexPages.currentPage()
            					 .getParameters()
            					 .get('id');
        
        customer = [
            SELECT Name,
            	   Current_Active_Plan__c,
            	   Monthly_Bill__c,
            	   Final_Amount_Payable__c
            FROM Actual_Customer__c
            WHERE Id = :customerId
        ];
    }
}