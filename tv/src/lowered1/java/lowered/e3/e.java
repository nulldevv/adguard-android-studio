package lowered.e3;

/** e3.e */
public final class e {
    /** Le3/e$a; */
    public static Object i;
    /** Ljava/util/Map; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e3.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e3.e$a) o0).$init(o1);
        api.e3.e.i = o0;
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "map";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e3.e) self).e = arg1;
        return;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.e3.e) self).e;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = api.java.lang.String.valueOf(o2);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i3 = (o1 instanceof api.java.lang.String ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.f3.b) arg1).b(o2, o1);
                    block = 1; continue;
                case 5:
                    i3 = (o1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    ((api.f3.b) arg1).l(o2, o1);
                    block = 1; continue;
                case 7:
                    i3 = (o1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    ((api.f3.b) arg1).g(o2, o1);
                    block = 1; continue;
                case 9:
                    i3 = (o1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Long.class);
                    ((api.f3.b) arg1).c(o2, o1);
                    block = 1; continue;
                case 11:
                    i3 = (o1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Double.class);
                    ((api.f3.b) arg1).i(o2, o1);
                    block = 1; continue;
                case 13:
                    i3 = (o1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l3));
                    ((api.f3.b) arg1).i(o2, o1);
                    block = 1; continue;
                case 15:
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.f3.b) arg1).b(o2, o1);
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }
}
