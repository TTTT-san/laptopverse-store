# Task 3.1: Modellazione Database (Entities)

## Obiettivo
Creare le entità JPA per gestire il catalogo prodotti.

## Requisiti
- **Entity Category**:
  - `id` (Long/UUID), `name`, `slug` (Unique), `description`.
  - Relazione Self-referencing (Parent/Children).
- **Entity Product**:
  - `id`, `name`, `sku` (Unique), `slug`, `price` (BigDecimal), `stockQuantity`, `isActive`.
  - Relazione ManyToOne con `Category`.
  - `createdAt`, `updatedAt` (Auditing).

## Note
- Usa `Lombok` per ridurre il boilerplate (se presente nel progetto).
- Attenzione alla gestione del `parent` in `Category` per evitare cicli infiniti.
