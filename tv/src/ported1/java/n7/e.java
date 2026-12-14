package n7;

/** ProtoBufUtil.kt */
public final class e {
    private e() {}

    public static final Object a(s7.i$d item, s7.i$f extension) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) extension, "extension");
        boolean flag = item.x(extension);
        if (!flag) {
            return null;
        }
        Object object = item.u(extension);
        return object;
    }

    public static final Object b(s7.i$d item, s7.i$f extension, int value) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) extension, "extension");
        int value2 = item.w(extension);
        if (value >= value2) {
            return null;
        }
        Object object = item.v(extension, value);
        return object;
    }
}
