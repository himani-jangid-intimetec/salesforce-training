import { LightningElement, wire } from 'lwc';

import getCustomers
from '@salesforce/apex/ManagerDashboardController.getCustomers';

export default class CustomerList extends LightningElement {
    customers = [];

    @wire(getCustomers)

    wiredCustomers({data, error}) {
        if(data) {
            this.customers = data;
        }
    }

    selectCustomer(event) {

    const customerId = event.target.value;

    console.log('Clicked Customer Id:', customerId);

    const customer = this.customers.find(
        c => c.Id === customerId
    );

    console.log('Customer Object:', JSON.stringify(customer));

    this.dispatchEvent(
        new CustomEvent(
            'customerselect',
            {
                detail: customer
            }
        )
    );
}
}