# Metodo Master-Chain di Springo

Il successo non è scrivere codice, ma vederti progettare soluzioni. Seguiamo questo percorso obbligatorio per ogni nuova sfida:

## 1. PROGETTAZIONE (Top-Down ⬇️ - La Visione)
Prima di toccare la tastiera, analizziamo il "Ticket del Cliente" per capire il flusso del dato:
- **Business**: Cosa vuole realmente il cliente? Qual è il valore aggiunto?
- **Flusso**: Come viaggia il dato dal Controller al DB e ritorno? Visualizza l'intero viaggio.
- **Logica**: Quali regole applichiamo? Definisci validazioni, filtri e casi d'uso.

## 2. ESECUZIONE (Bottom-Up ⬆️ - La Costruzione)
Costruiamo la catena un anello alla volta, assicurandoci che ogni anello sia solido:

### Anello 1: Base (Entity/Repository)
Definiamo il modello dati persistente e il modo in cui interagiremo con esso.
- **Entity**: La rappresentazione della tabella DB.
- **Repository**: L'interfaccia JpaRepository per le query.

### Anello 2: Ponte (DTO/Mapper)
Separiamo la logica interna (Entity) da quella esterna (API).
- **DTO**: L'oggetto che scambiamo con il client.
- **Mapper**: Il componente che trasforma Entity in DTO e viceversa.

### Anello 3: Motore (Service)
Il cuore pulsante dell'applicazione. Qui risiede la logica di business.
- Implementa le regole definite in fase di Progettazione.
- Gestisce le transazioni e le eccezioni.

### Anello 4: Porta (Controller)
L'interfaccia verso il mondo esterno.
- Espone gli endpoint REST.
- Gestisce il binding dei dati e lo stato delle risposte HTTP.

## Mantra: SINTASSI ≠ BRAVURA
Non imparare il codice a memoria. Impara a leggere lo schema. Se non capisci perché usiamo un componente, non lo scriveremo.
