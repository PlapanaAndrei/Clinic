# Clinic API

API REST pentru gestiunea unui cabinet medical (pacienți, medici, programări, medicamente, rețete).
Proiect pentru materia **Programare Web** – Plapana Andrei, grupa 405 BDTS.

## Tehnologii
- Java 17, Spring Boot 4 (Spring Web MVC, Spring Data JPA)
- MySQL 8.0
- Bean Validation (inclusiv constrângere proprie `@ValidCnp`)
- Swagger / OpenAPI (springdoc)
- JUnit 5, Mockito, MockMvc
- Maven, Lombok

## Funcționalități (MVP)
1. **Pacienți** – înregistrare, listare, vizualizare, modificare, ștergere
2. **Medici și specialități** – înregistrare medic, listare cu filtru după specialitate
3. **Programări** – creare (fără suprapuneri pentru același medic), anulare, finalizare, istoric pe pacient
4. **Medicamente** – catalog de medicamente
5. **Rețete** – emitere pentru o programare finalizată, vizualizare

## Model de date
6 entități: `Patient`, `Doctor`, `Specialty`, `Appointment`, `Prescription`, `Medication`.

| Relație | Tip |
|---|---|
| Doctor → Specialty | Many-to-One |
| Appointment → Patient | Many-to-One |
| Appointment → Doctor | Many-to-One |
| Prescription → Appointment | One-to-One |
| Prescription ↔ Medication | Many-to-Many |

## Rulare

**Cerințe:** JDK 17+, Maven, MySQL 8.0 pornit pe portul 3306.

1. Clonează repository-ul.
2. Setează parola MySQL (implicit se folosește `root`):
   - Windows PowerShell: `$env:DB_PASSWORD="parola_ta"`
3. Pornește aplicația: `mvn spring-boot:run` (sau rulează `ClinicApplication` din IntelliJ).
   Baza `clinic_db` și tabelele se creează automat.
4. Aplicația rulează pe `http://localhost:8080`.

## Documentația API (Swagger)
`http://localhost:8080/swagger-ui.html`

## Endpoint-uri

| Metodă | URL | Descriere |
|---|---|---|
| POST | /api/patients | Înregistrează un pacient |
| GET | /api/patients | Listează pacienții |
| GET | /api/patients/{id} | Un pacient după id |
| PUT | /api/patients/{id} | Modifică un pacient |
| DELETE | /api/patients/{id} | Șterge un pacient |
| POST | /api/doctors | Înregistrează un medic |
| GET | /api/doctors?specialty= | Listează medicii (filtru opțional) |
| GET | /api/doctors/{id} | Un medic după id |
| POST | /api/appointments | Creează o programare |
| GET | /api/appointments/{id} | O programare după id |
| GET | /api/appointments?patientId= | Programările unui pacient |
| PATCH | /api/appointments/{id}/cancel | Anulează o programare |
| PATCH | /api/appointments/{id}/complete | Finalizează o programare |
| POST | /api/medications | Adaugă un medicament |
| GET | /api/medications | Listează medicamentele |
| POST | /api/prescriptions | Emite o rețetă |
| GET | /api/prescriptions/{id} | O rețetă după id |
| GET | /api/prescriptions?patientId= | Rețetele unui pacient |

## Coduri de răspuns
- `400` – date invalide (validare)
- `404` – resursa nu există
- `409` – conflict (duplicat, medic ocupat, stare interzisă)

## Teste
`mvn test` – teste unitare pentru servicii, controllere și validatorul de CNP (nu necesită bază de date).

## Structură
```
src/main/java/org/example/clinic/
├── model/        entități JPA
├── repository/   acces la date (Spring Data JPA)
├── dto/          obiecte de intrare/ieșire
├── validation/   constrângere proprie @ValidCnp
├── service/      logica de business
├── controller/   endpoint-uri REST
└── utils/        excepții și tratarea globală a erorilor
```

## Documente
- [Cerințe de business](docs/Cerinte_Business.md)
