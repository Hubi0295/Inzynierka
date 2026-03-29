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

* 🔐 **Zarządzanie użytkownikami (RBAC)** – zaawansowany model kontroli dostępu z podziałem na role: Pracownik, Kierownik oraz Administrator.
* 🏗️ **Zarządzanie topologią magazynu** – pełna konfiguracja struktury hal, regałów oraz konkretnych miejsc składowych.
* 🏷️ **Integracja z technologią RFID** – szybka identyfikacja, wyszukiwanie oraz weryfikacja towarów przy użyciu unikalnych tagów.
* 🚚 **Obsługa procesów logistycznych** – rejestracja przyjęć (PZ), wydań (WZ) oraz korekt stanów magazynowych.
* 📊 **Raportowanie i Inwentaryzacja** – moduł generowania raportów stanowych i przeprowadzania kontroli zgodności (inwentaryzacja).
* 📜 **Pełna audytowalność** – szczegółowa historia operacji dla każdego produktu, umożliwiająca śledzenie cyklu życia towaru.

---

## 📄 Generowana dokumentacja
Aplikacja automatycznie generuje profesjonalne dokumenty magazynowe oraz raporty w formatach `.docx` oraz `.xlsx`.

### Przykładowy dokument przyjęcia (PZ)
*Analogiczne dokumenty są generowane dla wydań zewnętrznych (WZ) oraz korekt.*

<p align="center">
  <img width="615" alt="Dokument Przyjęcia Magazynowego" src="https://github.com/user-attachments/assets/4809fd2a-b598-451b-8930-89d26e2c0d5f" />
</p>

### Raport stanu magazynowego (Excel)
*Kompletne zestawienie danych gotowe do dalszej obróbki analitycznej.*

<p align="center">
  <img width="965" alt="Raport Stanu Magazynowego" src="https://github.com/user-attachments/assets/0bdf9441-634b-4430-a300-aeb57821d488" />
</p>

---

## 🖼️ Interfejs użytkownika
Poniżej przedstawiono widoki z działającej aplikacji frontendowej:

<p align="center">
  <strong>Wyszukiwanie informacji na temat produktu poprzez tag RFID</strong><br>
  <img width="1000" alt="Widok aplikacji 1" src="https://github.com/user-attachments/assets/9d9ec8ad-b70d-476d-a926-245359106fbc" />
</p>

<p align="center">
  <strong>Widok formularza dodawania towaru do systemu</strong><br>
  <img width="1000" alt="Widok aplikacji 2" src="https://github.com/user-attachments/assets/4e0f926d-34f6-4b3e-a66b-86a34d9a1911" />
</p>

<p align="center">
  <strong>Widok listy przyjęć magazynowych</strong><br>
  <img width="1000" alt="Widok aplikacji 3" src="https://github.com/user-attachments/assets/8a25823c-0cff-46c3-8a4f-f8fb0c61aa03" />
</p>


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
