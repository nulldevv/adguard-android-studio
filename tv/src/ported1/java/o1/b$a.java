package o1;

/** CallToBuyLicenseNotification.kt */
public final class b$a implements a3.a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        o1.b item2 = this.b(item);
        return item2;
    }

    public o1.b b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Long item = view.a("time");
        if (item == null) {
            return new o1.b(0L);
        }
        long value = item.longValue();
        return new o1.b(value);
    }
}
