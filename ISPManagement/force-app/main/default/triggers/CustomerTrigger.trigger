trigger CustomerTrigger on Actual_Customer__c (
    before insert,
    before update
) {

    Set<Id> planIds = new Set<Id>();

    for(Actual_Customer__c customer : Trigger.new) {

        if(customer.Plan_Detail__c != null) {
            planIds.add(customer.Plan_Detail__c);
        }
    }

    Map<Id, Plan_Detail__c> plans =
        new Map<Id, Plan_Detail__c>(
            [
                SELECT Id, Name
                FROM Plan_Detail__c
                WHERE Id IN :planIds
            ]
        );

    for(Actual_Customer__c customer : Trigger.new) {

        if(customer.Plan_Detail__c != null) {

            customer.Current_Active_Plan__c =
                plans.get(customer.Plan_Detail__c).Name;
        }
    }
}