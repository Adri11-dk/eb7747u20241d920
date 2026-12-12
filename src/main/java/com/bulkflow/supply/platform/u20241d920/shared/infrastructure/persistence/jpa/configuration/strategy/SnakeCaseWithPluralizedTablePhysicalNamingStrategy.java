package com.bulkflow.supply.platform.u20241d920.shared.infrastructure.persistence.jpa.configuration.strategy;

import jakarta.persistence.*;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {
    @Override public Identifier toPhysicalCatalogName(Identifier id, JdbcEnvironment env) { return null; }
    @Override public Identifier toPhysicalSchemaName(Identifier id, JdbcEnvironment env) { return toSnakeCase(id); }
    @Override public Identifier toPhysicalTableName(Identifier id, JdbcEnvironment env) { return id == null ? null : toSnakeCase(Identifier.toIdentifier(pluralize(id.getText()))); }
    @Override public Identifier toPhysicalSequenceName(Identifier id, JdbcEnvironment env) { return toSnakeCase(id); }
    @Override public Identifier toPhysicalColumnName(Identifier id, JdbcEnvironment env) { return toSnakeCase(id); }

    private Identifier toSnakeCase(Identifier id) {
        return id == null ? null : Identifier.toIdentifier(id.getText().replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase());
    }
}
