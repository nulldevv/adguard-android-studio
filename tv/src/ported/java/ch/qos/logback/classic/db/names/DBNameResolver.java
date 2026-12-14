package ch.qos.logback.classic.db.names;

public interface DBNameResolver {
    String getColumnName(Enum item);

    String getTableName(Enum item);
}
