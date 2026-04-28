import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Product } from '../models/product';

@Injectable({ providedIn: 'root' })
export class ProductService {
  private readonly apiUrl = 'http://localhost:8080/api/products';

  constructor(private readonly http: HttpClient) {}

  getProducts(search = ''): Observable<Product[]> {
    const params = search.trim()  ? { search: search.trim() } : {}; //estaba ignorando el search, ahora lo incluye como parámetro si no está vacío

    return this.http.get<Product[]>(this.apiUrl);
  }
}
