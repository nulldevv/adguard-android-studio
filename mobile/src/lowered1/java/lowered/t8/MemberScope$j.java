package lowered.t8;

/** MemberScope.kt (t8.j) */
public final class MemberScope$j {

    /** a(Ljava/lang/Iterable;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.t8.MemberScope$h.class);
                    o1 = ((api.t8.MemberScope$h) o1).f();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    api.f7.q.C(o0, o1);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }
}
