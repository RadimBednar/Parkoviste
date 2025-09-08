# Parkoviště – Rezervační systém

## Funkce
- Správa uživatelů (jméno, SPZ auta).
- Správa rezervací parkovacích míst.
- Relační databáze (MySQL):
  - Tabulka `users` – uživatelé.
  - Tabulka `reservations` – rezervace (navázaná na uživatele).
- REST API (komunikace přes JSON).

  ## Spuštění aplikace
1. Naimportuj projekt do **IntelliJ IDEA** nebo jiného IDE.
2. Ujisti se, že běží **MySQL** a máš vytvořenou databázi (např. `parkoviste`).
3. V souboru `src/main/resources/application.properties` nastav připojení k databázi:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/parkoviste
   spring.datasource.username=parkoviste
   spring.datasource.password=parkoviste123


# 1) Výpis všech uživatelů 
curl http://localhost:8080/api/users

# 2) Přidání uživatele User
curl -Method POST http://localhost:8080/api/users `
  -ContentType application/json `
  -Body '{ "name": "Name", "plate": "4A2 5678" }'

# 3) Ověření, že User tam je
curl http://localhost:8080/api/users

# 4) Přidání rezervace pro User 
curl -Method POST http://localhost:8080/api/reservations `
  -ContentType application/json `
  -Body '{ 
    "userId": 1, 
    "spotCode": "A-12", 
    "startTime": "2025-09-08T08:00:00", 
    "endTime": "2025-09-08T10:00:00" 
  }'

# 5) Ověření všech rezervací
curl http://localhost:8080/api/reservations

