package q1;

/** DatabaseAdapterInitDecorator.kt */
public final class f$i extends kotlin.jvm.internal.r implements B6.a {
    public final q1.f e;
    public final String i;
    public final java.util.List j;
    public final m3.a k;
    public final boolean l;
    public final com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction m;

    public f$i(q1.f item, String text, java.util.List list, m3.a item2, boolean flag, com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction sqliteFunction) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = list;
        this.k = item2;
        this.l = flag;
        this.m = sqliteFunction;
    }

    public final Boolean invokeTyped() {
        q1.f item = this.e;
        k3.a item2 = q1.f.N(item);
        String text = this.i;
        java.util.List list = this.j;
        m3.a item3 = this.k;
        boolean flag = this.l;
        com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction sqliteFunction = this.m;
        boolean flag2 = item2.f0(text, list, item3, flag, sqliteFunction);
        return Boolean.valueOf(flag2);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
