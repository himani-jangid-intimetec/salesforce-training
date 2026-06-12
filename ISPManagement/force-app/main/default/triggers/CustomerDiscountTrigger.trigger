trigger CustomerDiscountTrigger on Actual_Customer__c (before insert, before update) {
	CustomerDiscountService.calculateDiscount(Trigger.new);
}