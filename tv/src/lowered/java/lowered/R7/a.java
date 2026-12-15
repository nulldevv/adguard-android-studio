package lowered.R7;

/** scopeUtils.kt (R7.a) */
public final class a {

    /** a(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "collection";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    i0 = (arg1 instanceof api.java.util.LinkedHashSet ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.LinkedHashSet.class);
                    ((api.java.util.AbstractCollection) o0).addAll(arg2);
                    return arg1;
                case 6:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init(arg1);
                    ((api.java.util.AbstractCollection) o0).addAll(arg2);
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/Iterable;)LS7/f; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "scopes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.B7.MemberScope$h.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o3 = api.B7.MemberScope$b$h$b.b;
                    if (o2 == o3) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }
}
