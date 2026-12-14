package t4;

/** AssetsProvider.kt */
public final class b extends t4.p {
    public static final t4.b a;
    public static final F2.n b;

    static {
        t4.b item = new t4.b();
        a = item;
        F2.q item2 = F2.q.a;
        Class type = t4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        b = item3;
    }

    public b() {
        super();
    }

    public static java.util.List f(t4.b item, String text, boolean flag, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.e(text, flag);
        }
        return item.e(text, false);
    }

    public final F2.n c() {
        return t4.b.b;
    }

    public final String d(String filePath) {
        kotlin.jvm.internal.p.f((Object) filePath, "filePath");
        return this.a(filePath);
    }

    public final java.util.List e(String filePath, boolean flag) {
        kotlin.jvm.internal.p.f((Object) filePath, "filePath");
        String text = this.d(filePath);
        if (text != null) {
            if (!flag) {
                return A2.e.e((CharSequence) text, "\n\r", false, 2, (Object) null);
            }
            java.util.List list = A2.e.c((CharSequence) text);
            return list;
        }
        return null;
    }
}
