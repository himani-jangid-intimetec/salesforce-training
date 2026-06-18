import { LightningElement, api, wire } from 'lwc';

import getCustomerPlan
from '@salesforce/apex/CustomerPlanHistoryController.getCustomerPlan';

import { refreshApex }
from '@salesforce/apex';

export default class CustomerPlanHistory extends LightningElement {
    @api recordId;

    customer;

    wiredResult;

    @wire(getCustomerPlan, { recordId: '$recordId'})
    wiredCustomer(result) {
        this.wiredResult = result;

        if(result.data) {
            this.customer = result.data[0];
        }
    }

    refreshData() {
        refreshApex(
            this.wiredResult
        );
    }
}