# Documentazione API - Modulo User (Autenticazione)

## 1. Panoramica
Il modulo `User` gestisce la registrazione degli utenti, l'autenticazione tramite JWT (gestiti via Cookie) e le operazioni di logout/refresh.

---

## 2. DTOs

### UserRequestDTO (Input Registrazione)
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `firstName` | `String` | Nome utente. |
| `lastName` | `String` | Cognome utente. |
| `email` | `String` | Email univoca. |
| `password` | `String` | Password di accesso (min 8 car.). |
| `role` | `UserRole` | Ruolo (`CUSTOMER`, `ADMIN`). |

### UserResponseDTO (Output Registrazione/Dettaglio)
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `id` | `UUID` | ID univoco. |
| `firstName` | `String` | Nome. |
| `lastName` | `String` | Cognome. |
| `email` | `String` | Email. |
| `role` | `UserRole` | Ruolo assegnato. |

### LoginRequest (Input Login)
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `email` | `String` | Email utente. |
| `password` | `String` | Password. |

### LoginResponse (Output Login/Refresh)
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `id` | `UUID` | ID utente. |
| `firstName` | `String` | Nome. |
| `lastName` | `String` | Cognome. |
| `email` | `String` | Email dell'utente loggato. |
| `role` | `UserRole` | Ruolo dell'utente. |
| `accesTokenExpiresIn` | `Long` | Tempo di scadenza in ms. |

---

## 3. API Endpoints (`/api/v1/users`)

| Metodo | Path | Descrizione | Input | Output |
| :--- | :--- | :--- | :--- | :--- |
| **POST** | `/register` | Registra un nuovo utente | `UserRequestDTO` | `UserResponseDTO` |
| **POST** | `/login` | Esegue il login e setta i Cookie | `LoginRequest` | `LoginResponse` |
| **POST** | `/refresh` | Rinnova i token via Cookie | - | `LoginResponse` (parziale) |
| **POST** | `/logout` | Effettua il logout (cancella Cookie) | - | `LogoutResponse` |

---

## 4. Note di implementazione
*   **Gestione Token**: I token (Access e Refresh) sono gestiti tramite `HttpOnly` Cookie. Il backend si aspetta i cookie `accessToken` e `refreshToken`.
*   **Risposte**: Gli endpoint di questo modulo non sempre usano il wrapper `ApiResponse<T>`, alcuni restituiscono direttamente il DTO (es. `/register`, `/login`).
*   **Sicurezza**: La registrazione richiede l'esplicita indicazione del ruolo (da gestire con cautela in produzione). Il logout invalida il refresh token lato server.

