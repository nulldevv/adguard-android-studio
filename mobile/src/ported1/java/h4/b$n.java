package h4;

/** DatabaseAdapterImpl.kt */
public final class b$n extends kotlin.jvm.internal.r implements t7.a {
    public final h4.b e;
    public final String i;
    public final java.util.List j;
    public final j4.a k;
    public final boolean l;
    public final com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction m;

    public b$n(h4.b item, String text, java.util.List list, j4.a item2, boolean flag, com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction sqliteFunction) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = list;
        this.k = item2;
        this.l = flag;
        this.m = sqliteFunction;
    }

    public final Boolean invokeTyped() {
        h4.b item = this.e;
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteDriver sqliteDriver = h4.b.p(item);
        if (sqliteDriver != null) {
            String text = this.i;
            java.util.List list = this.j;
            j4.a item2 = this.k;
            boolean flag = this.l;
            com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction sqliteFunction = this.m;
            boolean flag2 = sqliteDriver.h(text, list, item2, flag, sqliteFunction);
            if (flag2) {
                return Boolean.valueOf(flag2);
            }
            C3.n item3 = h4.b.D();
            String text2 = this.i;
            h4.b$n$a item4 = new h4.b$n$a(text2);
            item3.e((t7.a) item4);
            return Boolean.valueOf(flag2);
        }
        return Boolean.FALSE;
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
