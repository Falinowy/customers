import {Component, OnInit} from '@angular/core';
import {CustomersService} from '../customers-service';
import {Customer} from '../customer';
import {NgForOf} from '@angular/common';

@Component({
  selector: 'customer-list',
  templateUrl: './customer-list.component.html',
  imports: [
    NgForOf
  ],
  styleUrls: ['./customer-list.component.scss']
})
export class CustomerListComponent implements OnInit {

  customers: Customer[] = [];

  constructor(private customerService: CustomersService) {
  }

  ngOnInit(): void {
    this.getCustomers();
  }

  private getCustomers() {
    this.customerService.getCustomers().subscribe({
      next: (data: Customer[]) => {
        this.customers = data;
      }, error: (error) => {
        console.log(error);
      }
    });
  }

  public deleteCustomer(customer: Customer): void {
    this.customerService.deleteCustomer(customer.id).subscribe({
      next: () => {
       this.getCustomers();
      }, error: (error) => {
        console.log(error);
      } });
  }
}
