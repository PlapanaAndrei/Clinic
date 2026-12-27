# Clinic API – Document de cerințe (Partea I)

**Domeniu ales:** Cabinet medical (pacienți, medici, programări, rețete, medicamente)

## 1. Cele 10 cerințe de business

| # | Cerință |
|---|---------|
| BR1 | Cabinetul trebuie să țină evidența pacienților (nume, CNP, email, telefon, data nașterii). |
| BR2 | CNP-ul și emailul unui pacient sunt unice; CNP-ul trebuie să fie valid (13 cifre + cifră de control). |
| BR3 | Cabinetul trebuie să țină evidența medicilor, fiecare având exact o specialitate. |
| BR4 | Specialitățile se creează automat la înregistrarea unui medic, dacă nu există deja. |
| BR5 | Recepția poate programa un pacient la un medic într-o dată viitoare. |
| BR6 | Un medic nu poate avea două programări active (SCHEDULED) la aceeași dată și oră. |
| BR7 | O programare poate fi anulată sau finalizată doar cât timp este în starea SCHEDULED. |
| BR8 | Cabinetul păstrează un catalog de medicamente (nume unic, substanță activă). |
| BR9 | Medicul poate emite o rețetă doar pentru o programare finalizată (COMPLETED), maximum una per programare. |
| BR10 | O rețetă conține unul sau mai multe medicamente din catalog și poate fi consultată de recepție pe pacient. |

## 2. Cele 5 funcționalități MVP

| # | Funcționalitate | Cerințe acoperite | Descriere |
|---|-----------------|-------------------|-----------|
| F1 | **Gestiunea pacienților** | BR1, BR2 | Înregistrare, listare, vizualizare, modificare și ștergere pacienți. Validare CNP (constrângere proprie `@ValidCnp`), email, telefon, dată naștere în trecut. |
| F2 | **Gestiunea medicilor și specialităților** | BR3, BR4 | Înregistrare medic (cu specialitate creată automat), listare cu filtru după specialitate, vizualizare după id. |
| F3 | **Programări** | BR5, BR6, BR7 | Creare programare cu verificarea disponibilității medicului, vizualizare, istoric pe pacient, anulare, finalizare. |
| F4 | **Catalog de medicamente** | BR8 | Adăugare medicament (nume unic) și listare catalog. |
| F5 | **Rețete** | BR9, BR10 | Emitere rețetă pentru o programare finalizată, vizualizare rețetă, listare rețete pe pacient. |

## 3. Modelul de date

6 entități: `Specialty`, `Doctor`, `Patient`, `Appointment`, `Prescription`, `Medication`.

| Relație | Tip |
|---------|-----|
| Doctor → Specialty | Many-to-One |
| Appointment → Patient | Many-to-One |
| Appointment → Doctor | Many-to-One |
| Prescription → Appointment | One-to-One |
| Prescription ↔ Medication | Many-to-Many (tabel `prescription_medications`) |

## 4. Endpoint-uri REST (18)

| Metodă | URL | Funcționalitate |
|--------|-----|-----------------|
| POST | /api/patients | F1 |
| GET | /api/patients | F1 |
| GET | /api/patients/{id} | F1 |
| PUT | /api/patients/{id} | F1 |
| DELETE | /api/patients/{id} | F1 |
| POST | /api/doctors | F2 |
| GET | /api/doctors?specialty= | F2 |
| GET | /api/doctors/{id} | F2 |
| POST | /api/appointments | F3 |
| GET | /api/appointments/{id} | F3 |
| GET | /api/appointments?patientId= | F3 |
| PATCH | /api/appointments/{id}/cancel | F3 |
| PATCH | /api/appointments/{id}/complete | F3 |
| POST | /api/medications | F4 |
| GET | /api/medications | F4 |
| POST | /api/prescriptions | F5 |
| GET | /api/prescriptions/{id} | F5 |
| GET | /api/prescriptions?patientId= | F5 |

Endpoint-uri totale: minim cerut 5, implementate 18.
