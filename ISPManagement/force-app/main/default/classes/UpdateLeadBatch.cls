global class UpdateLeadBatch implements Database.Batchable<sObject> {
    global Database.QueryLocator start(Database.BatchableContext bc) {
        return Database.getQueryLocator([Select AnnualRevenue from Lead]);
    }
    
    global void execute(Database.BatchableContext bc, List<Lead> lList) {
        for(Lead l : lList) {
            if(l.AnnualRevenue == null) {
                l.AnnualRevenue = 1000000;
            }
        }
        update lList;
    }
    
    global void finish(Database.BatchableContext bc) {
        Messaging.SingleEmailMessage mail = new Messaging.SingleEmailMessage();
        String[] toAddress = new String[]{'himani.jangid@intimetec.com'};
            
        mail.setToAddresses(toAddress);
        mail.setSubject('Batch Job is completed');
        mail.setPlainTextBody('Hey, the batch job that you started has been completed.');
        
        Messaging.sendEmail(new Messaging.SingleEmailMessage[]{mail});
    }
    
    global void execute(SchedulableContext sc) {
        UpdateLeadBatch ulb = new UpdateLeadBatch();
        Database.executeBatch(ulb);
    }
}