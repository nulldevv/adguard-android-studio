package h4;

/** RowImpl.kt */
public final class f implements h4.e {
    public final com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement a;

    public f(com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement stmt) {
        kotlin.jvm.internal.p.g((Object) stmt, "stmt");
        this.a = stmt;
    }

    public Long a(String columnName) {
        kotlin.jvm.internal.p.g((Object) columnName, "columnName");
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement sqliteDbStatement = this.a;
        return sqliteDbStatement.c(columnName);
    }

    public Integer b(String columnName) {
        kotlin.jvm.internal.p.g((Object) columnName, "columnName");
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement sqliteDbStatement = this.a;
        return sqliteDbStatement.a(columnName);
    }

    public String c(int value) {
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement sqliteDbStatement = this.a;
        return sqliteDbStatement.d(value);
    }

    public String d(String columnName) {
        kotlin.jvm.internal.p.g((Object) columnName, "columnName");
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement sqliteDbStatement = this.a;
        return sqliteDbStatement.e(columnName);
    }

    public Long getLong(int value) {
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDbStatement sqliteDbStatement = this.a;
        return sqliteDbStatement.b(value);
    }
}
