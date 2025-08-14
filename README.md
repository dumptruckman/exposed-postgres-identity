This repo is intended to reproduce the issue of the Kotlin Exposed library with PostgreSQL.

The issue is that Exposed does not properly support identity columns. Instead, it defaults to producing `SERIAL`
columns. There is a known workaround to get Exposed to produce `GENERATED ALWAYS AS IDENTITY` columns. However, using
said workaround, the exposed-migration module always attempts to alter this table when creating new migrations.

## Testing

To see the issue, run `./gradlew test`. Alternately, run the tests in your IDE.
