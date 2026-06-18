global class PotentialCustomerScheduler implements Schedulable {
    global void execute(SchedulableContext sc) {
        PotentialCustomerService.deactivateCustomers();
    }
}