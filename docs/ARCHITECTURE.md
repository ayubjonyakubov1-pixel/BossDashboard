# Architecture decisions

- Offline-first: Room/SQLite is the MVP source of truth; UI observes repository Flows.
- Money: persist Long minor units plus ISO currency code. Never mix currencies in arithmetic. FX conversion is out of MVP.
- Inventory: derive stock from an append-only StockMovement ledger. Sales post negative movements; returns post positive movements.
- Finance: sales, payments, refunds and expenses are separate records. Revenue, cash received and profit are different metrics.
- Multi-company readiness: each business-owned record carries UUID and businessId.
- Localization: Android resources values (English), values-ru (Russian), values-uz (Uzbek Latin). Avoid hardcoded UI strings.
- Future sync: stable IDs, server revisions, idempotency keys, outbox/change log and explicit conflict policy. Never copy SQLite database files between devices.
