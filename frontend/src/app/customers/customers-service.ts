import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

@Injectable({'providedIn': 'root'})
export class CustomersService {

  private readonly URL: string = '/api/customers';

  constructor(private http: HttpClient) {}

  getCustomers(): Observable<any> {
    return this.http.get(this.URL);
  }

  deleteCustomer(customerId: number): Observable<any> {
    return this.http.delete(`${this.URL}/${customerId}`);
  }
}
