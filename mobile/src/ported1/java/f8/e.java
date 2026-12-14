package f8;

/** ProtoBufUtil.kt */
public final class e {
    private e() {}

    public static final Object a(k8.i$d item, k8.i$f extension) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) extension, "extension");
        boolean flag = item.x(extension);
        if (!flag) {
            return null;
        }
        Object object = item.u(extension);
        return object;
    }

    public static final Object b(k8.i$d item, k8.i$f extension, int value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) extension, "extension");
        int value2 = item.w(extension);
        if (value >= value2) {
            return null;
        }
        Object object = item.v(extension, value);
        return object;
    }
}
