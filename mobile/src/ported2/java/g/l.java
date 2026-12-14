package g;

/** PortRangeExtensions.kt */
public final class l {
    private l() {}

    public static final String a(z1.o item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        int value = item.b();
        int value2 = item.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(value);
        stringBuilder.append(":");
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }
}
