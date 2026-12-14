package G7;

/** CompanionObjectMappingUtils.kt */
public final class d {
    private d() {}

    public static final boolean a(G7.c item, J7.e classDescriptor) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        boolean flag = m8.f.x((J7.m) classDescriptor);
        if (!flag) {
            return false;
        }
        java.util.Set set = item.b();
        i8.b item2 = q8.c.k((J7.h) classDescriptor);
        if (item2 == null) {
            boolean flag2 = f7.q.b0((Iterable) set, (Object) null);
            if (!flag2) {
                return false;
            }
            return true;
        }
        i8.b item3 = item2.g();
        boolean flag3 = f7.q.b0((Iterable) set, (Object) item3);
        if (!flag3) {
            return false;
        }
        return true;
    }
}
