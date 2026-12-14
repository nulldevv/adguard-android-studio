package k3;

/** DatabaseAdapterImpl.kt */
public final class b$e extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;

    public b$e(k3.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        k3.b item = this.e;
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver sqliteDriver = k3.b.u(item);
        if (sqliteDriver == null) {
            k3.b item2 = this.e;
            k3.b.S(item2, (com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) null);
            return;
        }
        sqliteDriver.c();
        k3.b item3 = this.e;
        k3.b.S(item3, (com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver) null);
    }
}
