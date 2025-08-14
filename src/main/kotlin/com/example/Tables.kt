package com.example

import org.jetbrains.exposed.v1.core.Column
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable

const val TABLE_NAME = "my_table"
const val ID_COLUMN_NAME = "id"

object BasicTable : IdTable<Int>(TABLE_NAME) {
    override val id: Column<EntityID<Int>> = integer(ID_COLUMN_NAME)
        .autoIncrement()
        .entityId()
    override val primaryKey = PrimaryKey(id)
}

object TableWithWorkaround : IdTable<Int>(TABLE_NAME) {
    override val id: Column<EntityID<Int>> = integer(ID_COLUMN_NAME)
        .withDefinition("GENERATED ALWAYS AS IDENTITY")
        .databaseGenerated()
        .entityId()
    override val primaryKey = PrimaryKey(BasicTable.id)
}
