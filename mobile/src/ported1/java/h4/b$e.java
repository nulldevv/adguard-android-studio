package h4;

/** DatabaseAdapterImpl.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;

    public b$e(h4.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        h4.b item = this.e;
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver sqliteDriver = h4.b.v(item);
        if (sqliteDriver == null) {
            h4.b item2 = this.e;
            h4.b.R(item2, (com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) null);
            return;
        }
        sqliteDriver.c();
        h4.b item3 = this.e;
        h4.b.R(item3, (com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) null);
    }
}
