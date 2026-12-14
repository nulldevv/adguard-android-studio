package g;

/** PortRangeExtensions.kt */
public final class f {
    private f() {}

    public static final String a(o1.o item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        int value = item.b();
        int value2 = item.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(value);
        stringBuilder.append(":");
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }
}
