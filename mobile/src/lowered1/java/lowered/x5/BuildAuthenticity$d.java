package lowered.x5;

/** BuildAuthenticity.kt (x5.d) */
public final class BuildAuthenticity$d {

    /** a(Ljava/util/Collection;Ljava/util/Collection;)Ljava/lang/Boolean; */
    public static Object a(Object current, Object recorded) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.Intrinsics.g(current, o0);
                    o0 = "recorded";
                    api.kotlin.jvm.internal.Intrinsics.g(recorded, o0);
                    i0 = ((api.java.util.Collection) current).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    current = null;
                    block = 11; continue;
                case 2:
                    i0 = ((api.java.util.Collection) recorded).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    current = api.java.lang.Boolean.FALSE;
                    block = 11; continue;
                case 4:
                    i0 = ((api.java.util.Collection) current).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    current = ((api.java.lang.Iterable) current).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) current).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) current).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i0 = ((api.java.util.Collection) recorded).contains(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    current = api.java.lang.Boolean.valueOf(i1);
                case 11:
                    return current;
            }
        }
    }
}
