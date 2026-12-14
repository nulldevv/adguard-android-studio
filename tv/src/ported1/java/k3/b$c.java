package k3;

/** DatabaseAdapterImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final java.util.List i;

    public b$c(k3.b item, java.util.List list) {
        super(0);
        this.e = item;
        this.i = list;
    }

    public final Boolean invokeTyped() {
        k3.b item = this.e;
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver sqliteDriver = k3.b.o(item);
        if (sqliteDriver != null) {
            java.util.List list = this.i;
            boolean flag = sqliteDriver.b(list);
            return Boolean.valueOf(flag);
        }
        return Boolean.FALSE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
