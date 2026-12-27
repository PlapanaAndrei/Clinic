# Clinic API – proiect Programare Web

API REST pentru un cabinet medical (Spring Boot 4, Spring Data JPA, MySQL, Swagger, JUnit 5 + Mockito).

## Rulare
1. Instalează MySQL și pornește serverul (user `root`, parola din `application.properties`).
2. `mvn spring-boot:run` sau rulează `ClinicApplication` din IntelliJ. Baza `clinic_db` și tabelele se creează automat.
3. Swagger UI: http://localhost:8080/swagger-ui.html
4. Postman: importă `postman/Clinic_API.postman_collection.json` și rulează colecția (Runner).
5. Teste: `mvn test`

## Structură
```
model/       entități JPA (6)           repository/  interfețe Spring Data JPA (6)
dto/         request/response + validări service/     logică de business (5 servicii)
controller/  endpoint-uri REST (5)      utils/       excepții + GlobalExceptionHandler
validation/  constrângere proprie @ValidCnp
```
Documentul cu cerințe: `docs/Cerinte_Business.md`. Ghid de învățare: `docs/GHID_PAS_CU_PAS.md`.
