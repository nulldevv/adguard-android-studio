package j7;

/** AbstractBinaryClassAnnotationLoader.kt */
public final class c {
    private c() {}

    public static final j7.w a(l7.n proto, n7.c nameResolver, n7.g typeTable, boolean flag, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.f((Object) proto, "proto");
        kotlin.jvm.internal.p.f((Object) nameResolver, "nameResolver");
        kotlin.jvm.internal.p.f((Object) typeTable, "typeTable");
        s7.i$f item = o7.a.d;
        kotlin.jvm.internal.p.e((Object) item, "propertySignature");
        Object object = n7.e.a((s7.i$d) proto, item);
        o7.a$d item2 = (o7.a$d) object;
        if (item2 != null) {
            if (!flag) {
                if (!flag2) {
                    return null;
                }
                boolean flag4 = item2.I();
                if (!flag4) {
                    return null;
                }
                j7.w$a item3 = j7.w.b;
                o7.a$c item4 = item2.D();
                kotlin.jvm.internal.p.e((Object) item4, "getSyntheticMethod(...)");
                return item3.c(nameResolver, item4);
            }
            p7.i item5 = p7.i.a;
            p7.d$a item6 = item5.c(proto, nameResolver, typeTable, flag3);
            if (item6 != null) {
                j7.w$a item7 = j7.w.b;
                return item7.b((p7.d) item6);
            }
            return null;
        }
        return null;
    }

    public static j7.w b(l7.n item, n7.c item2, n7.g item3, boolean flag, boolean flag2, boolean flag3, int value, Object object) {
        int value2 = (value & 8);
        if (value2 == 0) {
            int value3 = (value & 16);
            if (value3 == 0) {
                int value4 = (value & 32);
                if (value4 == 0) {
                    return j7.c.a(item, item2, item3, flag, flag2, flag3);
                }
                return j7.c.a(item, item2, item3, flag, flag2, true);
            }
            int value5 = (value & 32);
            if (value5 == 0) {
                return j7.c.a(item, item2, item3, flag, false, flag3);
            }
            return j7.c.a(item, item2, item3, flag, false, true);
        }
        int value6 = (value & 16);
        if (value6 == 0) {
            int value7 = (value & 32);
            if (value7 == 0) {
                return j7.c.a(item, item2, item3, false, flag2, flag3);
            }
            return j7.c.a(item, item2, item3, false, flag2, true);
        }
        int value8 = (value & 32);
        if (value8 == 0) {
            return j7.c.a(item, item2, item3, false, false, flag3);
        }
        return j7.c.a(item, item2, item3, false, false, true);
    }
}
