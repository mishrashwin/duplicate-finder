# Database Design

## PhotoFile

| Column | Type |
|---------|------|
| id | Long |
| fileName | String |
| extension | String |
| absolutePath | String |
| fileSize | Long |
| width | Integer |
| height | Integer |
| createdDate | LocalDateTime |
| modifiedDate | LocalDateTime |
| sha256 | String |
| duplicate | Boolean |

---

## Future Tables

### DuplicateGroup

Stores duplicate group information.

---

### ScanHistory

Stores scan execution history.

---

### ApplicationConfiguration

Stores configurable application settings.

---

### DeletedFiles

Stores deleted or quarantined file history.
