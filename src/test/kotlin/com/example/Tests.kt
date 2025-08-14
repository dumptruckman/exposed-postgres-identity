package com.example

import org.jetbrains.exposed.v1.core.vendors.currentDialect
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.testcontainers.containers.PostgreSQLContainer
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class Tests {

    private lateinit var postgres: PostgreSQLContainer<Nothing>;
    private lateinit var db: Database;
    private lateinit var expectedCreateTableDdl: String;

    @BeforeTest
    fun setUp() {
        postgres = PostgreSQLContainer("postgres:17-alpine")
        postgres.start()
        db = connectDb()

        val integerType = transaction(db) {
            currentDialect.dataTypeProvider.integerType()
        }
        expectedCreateTableDdl =
            "CREATE TABLE IF NOT EXISTS $TABLE_NAME ($ID_COLUMN_NAME $integerType GENERATED ALWAYS AS IDENTITY PRIMARY KEY)"
    }

    private fun connectDb() = Database.connect(postgres.jdbcUrl, postgres.driverClassName, postgres.username, postgres.password)

    private fun reconnectDb() {
        db.connector().close()
        db = connectDb()
    }

    @AfterTest
    fun tearDown() {
        db.connector().close()
        postgres.stop()
        postgres.close()
    }

    @Test
    fun `BasicTable should be created correctly`() {
        val migrations = transaction(db) {
            getMigrations(BasicTable)
        }

        assertEquals(listOf(expectedCreateTableDdl), migrations)
    }

    @Test
    fun `TableWithWorkaround should be created correctly`() {
        val migrations = transaction(db) {
            getMigrations(TableWithWorkaround)
        }

        assertEquals(listOf(expectedCreateTableDdl), migrations)
    }

    @Test
    fun `TableWithWorkaround should not have additional migrations after creation`() {
        transaction(db) {
            applyMigrations(getMigrations(TableWithWorkaround))
        }
        reconnectDb()
        val additionalMigrations = transaction(db) {
            getMigrations(TableWithWorkaround)
        }

        assertEquals(listOf(), additionalMigrations)
    }
}
