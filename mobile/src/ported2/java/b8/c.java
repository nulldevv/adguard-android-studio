package b8;

/** AbstractBinaryClassAnnotationLoader.kt */
public final class c {
    private c() {}

    public static final b8.w a(d8.n proto, f8.c nameResolver, f8.g typeTable, boolean flag, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.g((Object) proto, "proto");
        kotlin.jvm.internal.p.g((Object) nameResolver, "nameResolver");
        kotlin.jvm.internal.p.g((Object) typeTable, "typeTable");
        k8.i$f item = g8.a.d;
        kotlin.jvm.internal.p.f((Object) item, "propertySignature");
        Object object = f8.e.a((k8.i$d) proto, item);
        g8.a$d item2 = (g8.a$d) object;
        if (item2 != null) {
            if (!flag) {
                if (!flag2) {
                    return null;
                }
                boolean flag4 = item2.I();
                if (!flag4) {
                    return null;
                }
                b8.w$a item3 = b8.w.b;
                g8.a$c item4 = item2.D();
                kotlin.jvm.internal.p.f((Object) item4, "getSyntheticMethod(...)");
                return item3.c(nameResolver, item4);
            }
            h8.i item5 = h8.i.a;
            h8.d$a item6 = item5.c(proto, nameResolver, typeTable, flag3);
            if (item6 != null) {
                b8.w$a item7 = b8.w.b;
                return item7.b((h8.d) item6);
            }
            return null;
        }
        return null;
    }

    public static b8.w b(d8.n item, f8.c item2, f8.g item3, boolean flag, boolean flag2, boolean flag3, int value, Object object) {
        int value2 = (value & 8);
        if (value2 == 0) {
            int value3 = (value & 16);
            if (value3 == 0) {
                int value4 = (value & 32);
                if (value4 == 0) {
                    return b8.c.a(item, item2, item3, flag, flag2, flag3);
                }
                return b8.c.a(item, item2, item3, flag, flag2, true);
            }
            int value5 = (value & 32);
            if (value5 == 0) {
                return b8.c.a(item, item2, item3, flag, false, flag3);
            }
            return b8.c.a(item, item2, item3, flag, false, true);
        }
        int value6 = (value & 16);
        if (value6 == 0) {
            int value7 = (value & 32);
            if (value7 == 0) {
                return b8.c.a(item, item2, item3, false, flag2, flag3);
            }
            return b8.c.a(item, item2, item3, false, flag2, true);
        }
        int value8 = (value & 32);
        if (value8 == 0) {
            return b8.c.a(item, item2, item3, false, false, flag3);
        }
        return b8.c.a(item, item2, item3, false, false, true);
    }
}
