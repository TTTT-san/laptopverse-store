# Task 3.1: Modellazione Database - Product Entity 🏗️

## Obiettivo
Creare l'entità JPA `Product` per gestire i laptop nel catalogo.

## Requisiti Implementati
- **Campi**: `id` (UUID), `name`, `sku` (Unique), `slug` (Unique), `price` (BigDecimal), `stockQuantity`, `isActive`.
- **Relazione**: ManyToOne con `Category` (obbligatoria).
- **Specifiche**: `Map<String, String>` gestita con `@ElementCollection`.
- **Auditing**: `createdAt`, `updatedAt` automatici.
- **Performance**: Indici su `sku` e `slug`.

## Prossimi Passi
- Creare `ProductRepository`.
- Definire `ProductDTO` e `ProductMapper`.
- Implementare `ProductService`.
