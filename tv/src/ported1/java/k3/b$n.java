package k3;

/** DatabaseAdapterImpl.kt */
public final class b$n extends kotlin.jvm.internal.r implements B6.a {
    public final k3.b e;
    public final String i;
    public final java.util.List j;
    public final m3.a k;
    public final boolean l;
    public final com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction m;

    public b$n(k3.b item, String text, java.util.List list, m3.a item2, boolean flag, com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction sqliteFunction) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = list;
        this.k = item2;
        this.l = flag;
        this.m = sqliteFunction;
    }

    public final Boolean invokeTyped() {
        k3.b item = this.e;
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver sqliteDriver = k3.b.o(item);
        if (sqliteDriver != null) {
            String text = this.i;
            java.util.List list = this.j;
            m3.a item2 = this.k;
            boolean flag = this.l;
            com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction sqliteFunction = this.m;
            boolean flag2 = sqliteDriver.h(text, list, item2, flag, sqliteFunction);
            if (flag2) {
                return Boolean.valueOf(flag2);
            }
            F2.n item3 = k3.b.B();
            String text2 = this.i;
            k3.b$n$a item4 = new k3.b$n$a(text2);
            item3.b((B6.a) item4);
            return Boolean.valueOf(flag2);
        }
        return Boolean.FALSE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
