package O6;

/** CompanionObjectMappingUtils.kt */
public final class d {
    private d() {}

    public static final boolean a(O6.c item, R6.e classDescriptor) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        boolean flag = u7.f.x((R6.m) classDescriptor);
        if (!flag) {
            return false;
        }
        java.util.Set set = item.b();
        q7.b item2 = y7.c.k((R6.h) classDescriptor);
        if (item2 == null) {
            boolean flag2 = n6.q.b0((Iterable) set, (Object) null);
            if (!flag2) {
                return false;
            }
            return true;
        }
        q7.b item3 = item2.g();
        boolean flag3 = n6.q.b0((Iterable) set, (Object) item3);
        if (!flag3) {
            return false;
        }
        return true;
    }
}
