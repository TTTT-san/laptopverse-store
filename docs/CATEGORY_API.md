# Documentazione API - Modulo Category

## 1. Panoramica
Il modulo `Category` gestisce la gerarchia delle categorie dei prodotti. Supporta operazioni CRUD base e ricerche per slug SEO-friendly.

---

## 2. DTOs

### CategoryDTO (Request & Response)
Struttura dati per le categorie.
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `id` | `UUID` | ID univoco della categoria (solo in Response). |
| `name` | `String` | Nome leggibile della categoria. |
| `slug` | `String` | Identificativo SEO (es. "laptop-gaming"). |
| `description` | `String` | Descrizione opzionale. |
| `parentId` | `UUID` | ID della categoria padre (per gerarchie). |

---

## 3. API Endpoints (`/api/v1/categories`)

| Metodo | Path | Descrizione | Autenticazione | Input | Output |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **POST** | `/` | Crea una nuova categoria | **ADMIN** | `CategoryDTO` | `ApiResponse<CategoryDTO>` |
| **GET** | `/alls` | Elenca tutte le categorie | Pubblico | - | `ApiResponse<List<CategoryDTO>>` |
| **GET** | `/slug/{slug}` | Recupera categoria per slug | Pubblico | `slug` (Path) | `ApiResponse<CategoryDTO>` |
| **DELETE**| `/{id}` | Elimina una categoria | **ADMIN** | `id` (Path) | `ApiResponse<Void>` |

---

## 4. Note di implementazione
*   **Slug Generation**: Se non fornito nel DTO di creazione, lo slug viene generato automaticamente dal nome (`name` -> `slug`).
*   **Gerarchia**: È possibile definire una struttura ad albero tramite il campo `parentId`.
*   **Validazione**: La cancellazione di una categoria è bloccata se sono presenti prodotti associati (gestito nel Service tramite eccezione `Conflict`).
*   **Risposte**: Ogni chiamata restituisce un oggetto standard `ApiResponse<T>`.
