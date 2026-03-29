# System magazynowy z wykorzystaniem technologii RFID

> **Projekt dyplomowy (Praca inżynierska)** > **Autor:** Hubert Szelepusta  
> **Uczelnia:** Politechnika Lubelska  
> **Rok akademicki:** 2025/2026

---

## 📝 Opis projektu
Niniejsze repozytorium zawiera logikę serwerową (Backend) kompleksowego systemu zarządzania magazynem. Aplikacja została zaprojektowana z myślą o małych i średnich przedsiębiorstwach, które wymagają precyzyjnego nadzoru nad procesami przyjmowania, składowania oraz wydawania towarów.

Kluczowym aspektem projektu jest wykorzystanie **technologii RFID** do identyfikacji produktów oraz zapewnienie pełnej **audytowalności** historii zmian stanów magazynowych.

### Architektura systemu
System został zbudowany w oparciu o wzorzec **mikroserwisów** (z zachowaniem wspólnej bazy danych dla spójności relacyjnej w celach analitycznych). 
- **Komunikacja:** Standard RESTful API.
- **Bezpieczeństwo:** Uwierzytelnianie i autoryzacja oparte na tokenach **JWT** (JSON Web Token), przesyłanych w bezpiecznych ciasteczkach (HttpOnly).
- **Service Discovery:** Wykorzystanie ekosystemu Spring Cloud (Eureka, Gateway).

---

## 🏗️ Schemat logiczny systemu
Poniższa grafika przedstawia podział logiczny komponentów, przepływ danych oraz integrację poszczególnych modułów:

<p align="center">
  <img width="479" height="666" alt="Schemat Logiczny" src="https://github.com/user-attachments/assets/c57468a3-e23b-4de8-a9d0-e016444ecca7" />
</p>

---

## ✨ Kluczowe funkcjonalności

* 🔐 **Zarządzanie użytkownikami** – Zaawansowany model RBAC (Role-Based Access Control) z podziałem na Pracownika, Kierownika i Administratora.
* 📦 **Gospodarka magazynowa** – Zarządzanie strukturą hal, regałów i konkretnych miejsc składowych.
* 🏷️ **Obsługa RFID** – Szybkie wyszukiwanie i identyfikacja towarów za pomocą unikalnych tagów.
* 📥 **Logistyka (Przyjęcia/Wydania)** – Rejestracja ruchu towarowego wraz z automatycznym generowaniem dokumentacji w formatach `.docx` oraz `.xlsx`.
* 📉 **Inwentaryzacja** – Moduł kontroli stanów faktycznych z generowaniem raportów rozbieżności.
* 🕵️ **Audyt i Historia** – Pełne śledzenie cyklu życia produktu od momentu przyjęcia do wydania.

---

## 🛠️ Stos technologiczny i zależności

### Backend & Frameworks
* **Język:** Java 21 (lub Twoja wersja)
* **Framework:** Spring Boot 3.x
* **Infrastruktura:** * *Spring Cloud Gateway* (API Gateway)
    * *Netflix Eureka* (Service Discovery & Client)
    * *Spring Cloud LoadBalancer*
* **Bezpieczeństwo:** Spring Security + JJWT (API, Impl, Jackson)
* **Persystencja:** Spring Data JPA + Hibernate + PostgreSQL
* **Migracja bazy:** Flyway

### Narzędzia pomocnicze
* **Konteneryzacja:** Docker & Docker Compose
* **Raportowanie:** Apache POI (do generowania plików Office)
* **Monitorowanie:** Spring Boot Actuator

---

## 🚀 Szybkie uruchomienie

Dzięki konteneryzacji całego środowiska i opublikowaniu obrazów w serwisie **Docker Hub**, uruchomienie systemu w środowisku lokalnym sprowadza się do kilku kroków:

1.  Upewnij się, że masz zainstalowany **Docker** oraz **Docker Compose**.
2.  Pobierz plik `docker-compose.yml` z tego repozytorium.
3.  W terminalu, wewnątrz folderu z plikiem, wykonaj komendę:
    ```bash
    docker compose up -d
    ```
System automatycznie pobierze niezbędne obrazy i skonfiguruje bazę danych PostgreSQL wraz z wymaganymi mikroserwisami.

---

## 📋 Szczegółowe wymagania funkcjonalne

### 👷 Rola: Pracownik
* **Towary:** Dodawanie, edycja, wyszukiwanie po RFID, podgląd szczegółów i historii.
* **Logistyka:** Tworzenie i edycja dokumentów przyjęć (PZ) oraz wydań (WZ).
* **Magazyn:** Podgląd stopnia zapełnienia poszczególnych hal.
* **System:** Logowanie oraz wysyłanie zgłoszeń do administracji.

### 👨‍💼 Rola: Kierownik (rozszerza uprawnienia Pracownika)
* **Zarządzanie:** Usuwanie towarów i dokumentów ruchu, zarządzanie kategoriami produktów.
* **Struktura:** Dodawanie, edycja i usuwanie hal, regałów oraz miejsc magazynowych.
* **Kontrahenci:** Pełne zarządzanie bazą dostawców i odbiorców.
* **Operacje:** Przeprowadzanie inwentaryzacji oraz realizacja przesunięć międzymagazynowych.
* **Analityka:** Generowanie zbiorczych raportów stanu magazynowego.

### ⚡ Rola: Administrator
* **Zarządzanie kontami:** Rejestracja, edycja i usuwanie pracowników.
* **Uprawnienia:** Zmiana ról i poziomów dostępu w systemie.
* **Wsparcie:** Przeglądanie i obsługa zgłoszeń wysyłanych przez użytkowników.

---
© 2026 Hubert Szelepusta. Projekt realizowany w celach naukowych.
