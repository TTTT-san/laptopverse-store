# Documentazione API - Modulo Product

## 1. Panoramica
Il modulo `Product` gestisce il catalogo dei prodotti (laptop). Supporta la creazione, l'aggiornamento, la cancellazione logica (soft delete) e la ricerca avanzata.

---

## 2. DTOs

### ProductRequestDTO (Input)
Utilizzato per creare o aggiornare un prodotto.
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `name` | `String` | Nome del prodotto. |
| `sku` | `String` | Codice univoco SKU. |
| `price` | `BigDecimal` | Prezzo unitario. |
| `stockQuantity`| `Integer` | Disponibilità a magazzino. |
| `specs` | `String` | Specifiche tecniche (JSON/Stringa). |
| `categoryId` | `UUID` | ID della categoria di appartenenza. |

### ProductResponseDTO (Output)
Risposta standard per le operazioni sui prodotti.
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `id` | `UUID` | ID univoco del prodotto. |
| `name` | `String` | Nome del prodotto. |
| `sku` | `String` | Codice univoco SKU. |
| `slug` | `String` | Slug SEO-friendly. |
| `price` | `BigDecimal` | Prezzo unitario. |
| `stockQuantity`| `Integer` | Disponibilità. |
| `specs` | `String` | Specifiche tecniche. |
| `categoryName` | `String` | Nome della categoria collegata. |
| `categoryId` | `UUID` | ID della categoria collegata. |

---

## 3. API Endpoints (`/api/v1/products`)

| Metodo | Path | Descrizione | Autenticazione | Input | Output |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **POST** | `/` | Crea un nuovo prodotto | **ADMIN** | `ProductRequestDTO` | `ApiResponse<ProductResponseDTO>` |
| **PUT** | `/{id}` | Aggiorna un prodotto esistente | **ADMIN** | `ProductRequestDTO` | `ApiResponse<ProductResponseDTO>` |
| **DELETE**| `/{id}` | Soft Delete | **ADMIN** | - | `Void` (HTTP 204) |
| **GET** | `/{slug}` | Recupera prodotto per slug | Pubblico | - | `ApiResponse<ProductResponseDTO>` |
| **GET** | `/` | Elenco prodotti attivi (paginato) | Pubblico | `Pageable` | `Page<ProductResponseDTO>` |
| **GET** | `/search` | Ricerca prodotti (nome/SKU) | Pubblico | `keyword`, `Pageable` | `Page<ProductResponseDTO>` |
| **GET** | `/category/{categoryId}`| Prodotti per categoria | Pubblico | `categoryId`, `Pageable` | `Page<ProductResponseDTO>` |

---

## 4. Note di implementazione
*   **Slug**: Generato automaticamente al momento della creazione dal nome del prodotto.
*   **Soft Delete**: La cancellazione non rimuove il dato dal database, ma imposta `isActive = false` per preservare lo storico.
*   **Indici**: Le tabelle sono indicizzate su `sku` e `slug` per garantire prestazioni ottimali in ricerca.
*   **Risposte**: Gli endpoint singoli restituiscono `ApiResponse<T>`, mentre quelli di ricerca/elenco restituiscono direttamente il tipo `Page<T>` di Spring Data.
