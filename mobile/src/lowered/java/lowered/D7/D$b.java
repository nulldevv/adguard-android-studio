package lowered.D7;

/** D7.D$b */
public final class D$b {
    /** LD7/D; */
    public Object e;

    /** <init>(LD7/D;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.D7.D$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.D$b) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.D$b) self).e;
                    o0 = ((api.D7.D) o0).f();
                    o0 = ((api.J7.g0) o0).getUpperBounds();
                    o1 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.G.class);
                    o3 = api.D7.C.$allocate();
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    ((api.D7.C) o3).$init(o2, o5, i4, o5);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }
}
