package lowered.n6;

/** n6.Q */
public final class Q {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.P) self).$init();
        return;
    }

    /** x(Ljava/util/Map;)LU7/h; */
    public static Object x(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.java.util.Map) arg1).entrySet();
        arg1 = api.n6.q.Z(arg1);
        return arg1;
    }

    /** y(Ljava/util/Map;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.util.Map) arg1).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.m6.n.$allocate();
                    o0 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.m6.n) arg1).$init(o0, o1);
                    arg1 = api.n6.q.e(arg1);
                    return arg1;
                case 6:
                    o2 = api.java.util.ArrayList.$allocate();
                    iA0 = ((api.java.util.Map) arg1).size();
                    ((api.java.util.ArrayList) o2).$init(iA0);
                    arg1 = api.m6.n.$allocate();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.m6.n) arg1).$init(o3, o1);
                    ((api.java.util.ArrayList) o2).add(arg1);
                case 7:
                    arg1 = ((api.java.util.Iterator) o0).next();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    o1 = api.m6.n.$allocate();
                    o3 = ((api.java.util.Map$Entry) arg1).getKey();
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    ((api.m6.n) o1).$init(o3, arg1);
                    ((api.java.util.ArrayList) o2).add(o1);
                    iA0 = ((api.java.util.Iterator) o0).hasNext();
                    if (iA0 != 0) { block = 7; continue; }
                case 8:
                    return o2;
            }
        }
    }
}
