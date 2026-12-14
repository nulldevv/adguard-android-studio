package lowered.y;

/** y.e */
public final class e {

    /** a(LI3/b;Ljava/util/List;Ljava/util/List;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "adGuardProviderIds";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "providers";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.I3.a.class);
                    o1 = ((api.I3.a) o1).g();
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.e.class);
                    i2 = ((api.I3.b) o2).a();
                    i3 = ((api.I3.b) arg1).a();
                    if (i2 != i3) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.I3.a.class);
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 12:
                    iA0 = ((api.I3.a) o0).d();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    iA0 = ((api.java.util.List) arg2).contains(arg1);
                    return iA0;
            }
        }
    }
}
