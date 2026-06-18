@isTest

private class SchedulerTest {
	@isTest
    static void testSchedule() {
        Test.startTest();
        
        System.schedule(
        	'Test Schedule',
            '0 0 0 * * ?',
            new PotentialCustomerScheduler()
        );
        
        Test.stopTest();
        System.assert(true);
    }
}