# Idempotent Background Transaction Processing Service

Features:
- Idempotency using transactionId
- Async background processing
- Retry counter
- Status tracking

APIs:
POST /api/v1/transactions
GET /api/v1/transactions/{id}
GET /api/v1/transactions/summary