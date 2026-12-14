package lowered.x5;

/** x5.d */
public final class d {

    /** a(Ljava/util/Collection;Ljava/util/Collection;)Ljava/lang/Boolean; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "recorded";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 11; continue;
                case 2:
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.FALSE;
                    block = 11; continue;
                case 4:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i0 = ((api.java.util.Collection) arg2).contains(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                case 11:
                    return arg1;
            }
        }
    }
}
