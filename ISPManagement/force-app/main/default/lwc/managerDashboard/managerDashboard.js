import { LightningElement } from 'lwc';

export default class ManagerDashboard extends LightningElement {

    selectedCustomer;

    handleCustomer(event) {

        console.log(
            'Received:',
            JSON.stringify(event.detail)
        );

        this.selectedCustomer = event.detail;
    }
}