package z1;

/** CallToBuyLicenseNotification.kt */
public final class b$a implements X3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        z1.b item2 = this.b(item);
        return item2;
    }

    public z1.b b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Long item = view.a("time");
        if (item == null) {
            return new z1.b(0L);
        }
        long value = item.longValue();
        return new z1.b(value);
    }
}
