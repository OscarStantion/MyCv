import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map, catchError, of } from 'rxjs';
import { API_BASE } from '../config/api.config';
import type { CvResponse, CvRequest, CvFull } from '../models/cv.model';

@Injectable({ providedIn: 'root' })
export class CvService {
  private base = `${API_BASE}/cv`;

  constructor(private http: HttpClient) {}

  getCvSummary(): Observable<CvResponse> {
    return this.http.get<CvResponse>(`${this.base}`);
  }

  createCv(payload: CvRequest): Observable<CvResponse> {
    return this.http.post<CvResponse>(`${this.base}`, payload);
  }

  updateCv(id: number, payload: CvRequest): Observable<CvResponse> {
    return this.http.put<CvResponse>(`${this.base}/${id}`, payload);
  }

  getCvComplete(cvId: number): Observable<CvFull> {
    // Solicitar como texto para manejar JSON malformado del backend
    return this.http.get(`${this.base}/${cvId}/completo`, { responseType: 'text' }).pipe(
      map(text => {
        try {
          // Intentar parsear directamente
          return JSON.parse(text);
        } catch (e) {
          // Si falla, limpiar corchetes extras
          console.warn('JSON malformado del backend, intentando limpiar...');
          const cleaned = this.cleanMalformedJson(text);
          return JSON.parse(cleaned);
        }
      }),
      catchError(err => {
        console.error('Error fatal al cargar CV:', err);
        throw err;
      })
    );
  }

  private cleanMalformedJson(text: string): string {
    // Remover corchetes y llaves extras al final
    let cleaned = text.trim();
    
    // Contar llaves y corchetes
    let braceCount = 0;
    let bracketCount = 0;
    let validEnd = cleaned.length;
    
    for (let i = 0; i < cleaned.length; i++) {
      if (cleaned[i] === '{') braceCount++;
      if (cleaned[i] === '}') braceCount--;
      if (cleaned[i] === '[') bracketCount++;
      if (cleaned[i] === ']') bracketCount--;
      
      // Cuando ambos llegan a 0, ese es el final válido
      if (braceCount === 0 && bracketCount === 0) {
        validEnd = i + 1;
        break;
      }
    }
    
    return cleaned.substring(0, validEnd);
  }
}
