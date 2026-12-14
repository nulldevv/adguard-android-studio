package c8;

/** InlineList.kt */
public final class l {
    private l() {}

    public static Object a(Object object) {
        return object;
    }

    public static Object b(Object object, int value, kotlin.jvm.internal.h item) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return c8.l.a(object);
        }
        return c8.l.a((Object) null);
    }

    public static final Object c(Object object, Object object2) {
        if (object != null) {
            boolean flag = object instanceof java.util.ArrayList;
            if (!flag) {
                java.util.ArrayList arrayList = new java.util.ArrayList(4);
                arrayList.add(object);
                arrayList.add(object2);
                return c8.l.a((Object) arrayList);
            }
            kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            java.util.ArrayList arrayList2 = (java.util.ArrayList) object;
            arrayList2.add(object2);
            Object object3 = c8.l.a(object);
            return object3;
        }
        Object object4 = c8.l.a(object2);
        return object4;
    }
}
