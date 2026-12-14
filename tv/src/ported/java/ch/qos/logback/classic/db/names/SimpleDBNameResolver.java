package ch.qos.logback.classic.db.names;

public class SimpleDBNameResolver implements ch.qos.logback.classic.db.names.DBNameResolver {
    private String columnNamePrefix;
    private String columnNameSuffix;
    private String tableNamePrefix;
    private String tableNameSuffix;

    public SimpleDBNameResolver() {
        this.tableNamePrefix = "";
        this.tableNameSuffix = "";
        this.columnNamePrefix = "";
        this.columnNameSuffix = "";
    }

    public String getColumnName(Enum item) {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.columnNamePrefix;
        stringBuilder.append(text);
        String text2 = item.name();
        java.util.Locale locale = java.util.Locale.US;
        String text3 = text2.toLowerCase(locale);
        stringBuilder.append(text3);
        String text4 = this.columnNameSuffix;
        stringBuilder.append(text4);
        return stringBuilder.toString();
    }

    public String getTableName(Enum item) {
        StringBuilder stringBuilder = new StringBuilder();
        String text = this.tableNamePrefix;
        stringBuilder.append(text);
        String text2 = item.name();
        java.util.Locale locale = java.util.Locale.US;
        String text3 = text2.toLowerCase(locale);
        stringBuilder.append(text3);
        String text4 = this.tableNameSuffix;
        stringBuilder.append(text4);
        return stringBuilder.toString();
    }

    public void setColumnNamePrefix(String text) {
        if (text == null) {
            this.columnNamePrefix = "";
            return;
        }
        this.columnNamePrefix = text;
    }

    public void setColumnNameSuffix(String text) {
        if (text == null) {
            this.columnNameSuffix = "";
            return;
        }
        this.columnNameSuffix = text;
    }

    public void setTableNamePrefix(String text) {
        if (text == null) {
            this.tableNamePrefix = "";
            return;
        }
        this.tableNamePrefix = text;
    }

    public void setTableNameSuffix(String text) {
        if (text == null) {
            this.tableNameSuffix = "";
            return;
        }
        this.tableNameSuffix = text;
    }
}
