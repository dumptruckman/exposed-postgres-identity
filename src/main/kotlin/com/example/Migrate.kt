package com.example

import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
import org.jetbrains.exposed.v1.migration.MigrationUtils

fun JdbcTransaction.getMigrations(table: IdTable<*>) =
    MigrationUtils.statementsRequiredForDatabaseMigration(table)

fun JdbcTransaction.applyMigrations(migrations: List<String>) {
    migrations.forEach {
        exec(it)
    }
}
