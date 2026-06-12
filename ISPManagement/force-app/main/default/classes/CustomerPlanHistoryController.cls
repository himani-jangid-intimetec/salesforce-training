public with sharing class CustomerPlanHistoryController {
	@AuraEnabled(cacheable=true)
    public static List<Actual_Customer__c> getCustomerPlan(Id recordId) {
        return [
            SELECT Id,
            	   Name,
            	   Current_Active_Plan__c,
            	   Plan_Detail__r.Name,
            	   Plan_Detail__r.Price__c,
            	   Plan_Detail__r.Discount_Percentage__c
            FROM Actual_Customer__c
            WHERE Id = :recordId
        ];
    }
}