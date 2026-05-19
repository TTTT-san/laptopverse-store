# Documentazione API - Modulo Cart

## 1. Panoramica
Il modulo `Cart` gestisce il carrello degli acquisti. Supporta utenti autenticati (tramite JWT), utenti ospiti (tramite `X-Guest-Cart-Id`) e operazioni amministrative/interne tramite `userId`.

---

## 2. DTOs

### AddToCartRequest (Request Body)
Utilizzato per aggiungere prodotti.
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `productId` | `UUID` | ID univoco del prodotto. |
| `quantity` | `Integer` | Quantità da aggiungere. |

### CartResponseDTO (Response Body)
Risposta standard per le operazioni sul carrello.
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `id` | `UUID` | ID univoco del carrello. |
| `items` | `List<CartItemDTO>` | Lista degli articoli. |
| `total` | `BigDecimal` | Totale calcolato. |
| `user` | `UserResponseDTO` | Dati utente (null se ospite). |

### CartItemDTO (Dettaglio Articolo)
| Campo | Tipo | Descrizione |
| :--- | :--- | :--- |
| `productId` | `UUID` | ID del prodotto. |
| `productName` | `String` | Nome del prodotto. |
| `quantity` | `Integer` | Quantità nel carrello. |
| `priceSnapshot` | `BigDecimal` | Prezzo al momento dell'aggiunta. |

---

## 3. API Endpoints (`/api/v1/cart`)

| Metodo | Path | Autenticazione | Input | Output |
| :--- | : :--- | :--- | :--- | :--- |
| **GET** | `/` | JWT / Guest Header | - | `ApiResponse<CartResponseDTO>` |
| **GET** | `/guest` | - | - | `ApiResponse<CartResponseDTO>` |
| **POST**| `/items` | JWT / Guest Header | `AddToCartRequest` | `ApiResponse<CartResponseDTO>` |
| **DELETE**| `/item/{itemId}` | JWT / Guest Header | `itemId` (Path) | `ApiResponse<CartResponseDTO>` |
| **DELETE**| `/` | JWT / Guest Header | - | `ApiResponse<Void>` |
| **POST**| `/user/{userId}/items` | - | `userId` (Path), `AddToCartRequest` | `ApiResponse<CartResponseDTO>` |
| **GET** | `/userId/{userId}` | - | `userId` (Path) | `ApiResponse<CartResponseDTO>` |

---

## 4. Logica di Identificazione
Il sistema identifica il carrello secondo questa priorità negli endpoint standard:
1. **JWT**: Se presente, l'utente è autenticato.
2. **X-Guest-Cart-Id**: Se il JWT manca, viene cercato questo header per il carrello ospite.
3. **Internal**: Gli endpoint con `userId` nel path bypassano la logica automatica di identificazione (uso limitato).
4. **Errore**: Se nessuno è presente, viene restituito `BadRequestException`.
