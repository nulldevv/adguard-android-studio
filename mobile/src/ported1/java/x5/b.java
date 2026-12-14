package x5;

/** AssetsProvider.kt */
public final class b extends x5.p {
    public static final x5.b a;
    public static final C3.n b;

    static {
        x5.b item = new x5.b();
        a = item;
        C3.q item2 = C3.q.a;
        Class type = x5.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        b = item3;
    }

    public b() {
        super();
    }

    public static java.util.List f(x5.b item, String text, boolean flag, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.e(text, flag);
        }
        return item.e(text, false);
    }

    public final C3.n c() {
        return x5.b.b;
    }

    public final String d(String filePath) {
        kotlin.jvm.internal.p.g((Object) filePath, "filePath");
        return this.a(filePath);
    }

    public final java.util.List e(String filePath, boolean flag) {
        kotlin.jvm.internal.p.g((Object) filePath, "filePath");
        String text = this.d(filePath);
        if (text != null) {
            if (!flag) {
                return x3.e.e((CharSequence) text, "\n\r", false, 2, (Object) null);
            }
            java.util.List list = x3.e.c((CharSequence) text);
            return list;
        }
        return null;
    }
}
