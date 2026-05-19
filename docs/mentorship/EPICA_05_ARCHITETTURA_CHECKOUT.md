# 🎓 Mentorship: L'Architettura del Checkout e degli Ordini

Questo documento riassume i concetti fondamentali appresi durante l'**Epica 05**. Rappresenta lo standard professionale per la gestione di sistemi transazionali.

---

## 🧭 1. La Bussola Suprema: Da "Volatile" a "Permanente"
Il concetto più importante di tutta l'architettura software enterprise.

*   **Logica**: Il checkout è l'atto di trasformare dati **temporanei e volatili** (il Carrello) in dati **ufficiali e permanenti** (l'Ordine).
*   **Approccio**: Ogni volta che devi "congelare" una situazione (un acquisto, una prenotazione, un'iscrizione), devi creare una **nuova tabella** (es. `Orders`) che faccia da **"fotocopia immutabile"** della situazione attuale.
*   **Perché**: Se l'utente svuota il carrello o il prodotto cambia prezzo domani, l'ordine deve restare intatto come testimonianza legale del contratto stipulato.

---

## 🏗️ 2. Le 4 Bussole del Checkout (La Strategia)

### A. La Sequenza Chirurgica (Atomicità)
*   **Strumento**: `@Transactional`
*   **Regola**: O succede **tutto** (scalare stock, creare ordine, svuotare carrello) o non succede **nulla**. Mai lasciare il database a metà strada (Incoerenza).

### B. La Fonte della Verità (Diffidenza)
*   **Regola**: **Non fidarti mai del Frontend**. Il carrello è un suggerimento, ma il Database è la verità.
*   **Azione**: Ricalcola sempre i prezzi e controlla lo stock leggendo i dati "freschi" dal DB durante il checkout. Impedisce manomissioni dei prezzi lato client.

### C. Lo Snapshot Pattern (Il Gelo dei Prezzi)
*   **Regola**: Salva Nome e Prezzo come testo/numeri dentro `OrderItem`.
*   **Azione**: Stai "fotografando" l'istante dell'acquisto. Il catalogo evolve, ma l'ordine è un contratto che non deve cambiare mai più nel tempo.

### D. La Sicurezza dell'Identità (Chi fa cosa)
*   **Regola**: L'ID utente arriva dal **Token JWT**, non dall'URL.
*   **Azione**: È il server che identifica l'utente. Questo impedisce che qualcuno operi sul carrello di un altro utente.

---

## ⚙️ 3. La Macchina a Stati (Il Controllo dei Binari)
Lo "Stato" non è un'etichetta, è un meccanismo di sicurezza per il business.

*   **Transizioni Protette**: L'ordine segue un percorso logico (PENDING -> PAID -> SHIPPED -> DELIVERED). Non si possono saltare i passaggi (es. non si spedisce ciò che non è pagato).
*   **Separazione dei Poteri**: L'utente "chiede" (Checkout), ma solo l'Admin (o il sistema) ha l'autorità di "confermare" (Pagamento, Spedizione). Usiamo `@PreAuthorize` per blindare questi permessi.
*   **Stati "Tomba" (Finali)**: Stati come `DELIVERED` o `CANCELLED` chiudono la storia dell'oggetto. Il codice deve impedire qualsiasi modifica ulteriore.

---

## 💡 4. Checklist per il Futuro
Quando dovrai progettare un nuovo sistema (es. prenotazione voli, aste, iscrizioni), chiediti:
1.  **È una trasformazione Volatile -> Permanente?** (Serve una tabella di storico?)
2.  **Ho protetto l'operazione con una Transazione?** (Tutto o Niente?)
3.  **Ho ricalcolato i prezzi lato Server?** (Fonte della Verità?)
4.  **Ho fatto lo Snapshot dei dati critici?** (Il prezzo può cambiare in futuro?)
5.  **Ho definito i binari del ciclo di vita?** (State Machine?)

---
*Documento redatto come guida per Junior Developer - Progetto Laptopverse-Store*
