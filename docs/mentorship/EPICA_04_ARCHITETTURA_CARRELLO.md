# 🎓 Mentorship: L'Architettura del Carrello e la Logica Articoli

Questo documento riassume i concetti fondamentali appresi durante l'**Epica 04**. Rappresenta lo standard professionale per la gestione di carrelli persistenti e dinamici.

---

## 🧭 1. La Bussola del Carrello: Persistenza e Identità
Un Junior deve capire che il carrello non è solo una lista, è un'estensione dell'utente nel database.

*   **Relazione 1-a-1 (User ↔ Cart)**: Il carrello appartiene a un solo utente. Questa è la tua "ancora" di sicurezza.
*   **Identità Automatica**: Non chiediamo mai l'ID carrello al frontend. Il Backend dice: *"Dimmi chi sei (Token JWT) e io troverò il TUO carrello"*. Questo impedisce a chiunque di sbirciare o modificare la spesa degli altri.
*   **Ciclo di Vita**: Il carrello è vivo finché non viene "svuotato" o "trasformato" in ordine. È il luogo dove i dati cambiano continuamente (Aggiunta, Rimozione, Modifica quantità).

---

## 🏗️ 2. Le 3 Bussole del Carrello (La Strategia)

### A. La Bussola dell'Unicità (Aggiorna vs Crea)
*   **Logica**: Se un utente aggiunge lo stesso prodotto due volte, non vogliamo due righe uguali nel carrello. Vogliamo una riga con la quantità aggiornata.
*   **Approccio**: Prima di creare un `CartItem`, controlla sempre se esiste già per quel prodotto. Se sì, somma le quantità; se no, crea la riga. Questo mantiene il database pulito.

### B. La Bussola della Validazione Stock (Il Freno)
*   **Logica**: Il carrello è la "promessa" di un acquisto. Non puoi promettere ciò che non hai in magazzino.
*   **Approccio**: Ogni volta che l'utente aggiunge o modifica la quantità, devi ricontrollare lo stock reale nel database. Se la richiesta supera la disponibilità, blocca l'operazione con un errore chiaro (es. `409 Conflict`).

### C. Lo Snapshot del Prezzo (Il Gelo Preventivo)
*   **Logica**: Salviamo il prezzo del prodotto nel momento in cui viene messo nel carrello (`unitPriceSnapshot`).
*   **Perché**: Protegge l'utente e il business da fluttuazioni improvvise e prepara il dato per la trasformazione finale in Ordine (Epica 05).

---

## ⚙️ 3. Gestione Professionale delle Collezioni (Orphan Removal)
Tecnica Senior per gestire le relazioni Many-to-One senza impazzire con i delete manuali.

*   **Orphan Removal**: Impostando `orphanRemoval = true` nella relazione `Cart` -> `CartItem`, dici a JPA di pulire automaticamente il database.
*   **Vantaggio**: Ti basta rimuovere l'oggetto dalla lista Java `cart.getItems().remove(item)` e salvare il carrello. JPA capirà che quell'articolo non è più desiderato e lo cancellerà fisicamente dalla tabella. Meno codice, meno bug.

---

## 💡 4. Checklist per il Futuro
Quando progetterai un carrello o una lista desideri, chiediti:
1.  **L'ID utente arriva dal Token JWT?** (Sicurezza)
2.  **Sto gestendo i duplicati correttamente?** (Unicità)
3.  **Sto validando lo stock in tempo reale?** (Affidabilità)
4.  **Sto usando i DTO per la risposta?** (Evitare LazyInitializationException e mostrare solo i dati utili)

---
*Documento redatto come guida per Junior Developer - Progetto Laptopverse-Store*
