package ch.qos.logback.classic.db.names;

public class DefaultDBNameResolver implements ch.qos.logback.classic.db.names.DBNameResolver {
    public DefaultDBNameResolver() {}

    public String getColumnName(Enum item) {
        String text = item.toString();
        java.util.Locale locale = java.util.Locale.US;
        return text.toLowerCase(locale);
    }

    public String getTableName(Enum item) {
        String text = item.toString();
        java.util.Locale locale = java.util.Locale.US;
        return text.toLowerCase(locale);
    }
}
