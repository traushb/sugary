# Sugary (Android Kotlin)

A more complete Kotlin/Compose architecture for sugar tracking with SQLite persistence, timeline graphing, and CSV export.

## Included now
- **SQLite via Room** (`SugaryDatabase`, `SugarEntryDao`, `SugarRepository`).
- **Gram-based sugar entries** with title, date, and amount.
- **Modern Material 3 UI structure** with cards, top app bar, and tonal actions.
- **Timeline graph** rendered with Compose `Canvas`.
- **CSV export** helper that emits `date,title,grams` rows.

## Example
- title: `oatmeal`
- amount: `14.5 grams`
