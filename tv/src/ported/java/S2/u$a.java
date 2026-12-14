package S2;

/** MethodsImpl.kt */
public final class u$a {
    public u$a() {}

    public u$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final String a(S2.u$a item, String text) {
        return item.b(text);
    }

    public final String b(String text) {
        String text2 = V7.o.E(text, "\r", "%0D", false, 4, (Object) null);
        String text3 = V7.o.E(text2, "\n", "%0A", false, 4, (Object) null);
        return V7.o.E(text3, "\"", "%22", false, 4, (Object) null);
    }
}
