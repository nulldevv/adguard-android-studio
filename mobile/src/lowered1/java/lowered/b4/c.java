package lowered.b4;

/** b4.c */
public final class c {
    /** Ljava/util/Map; */
    public Object e;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "map";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.b4.c) self).e = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.b4.c) self).e;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.X3.b.class);
                    o2 = api.java.lang.String.valueOf(o2);
                    o3 = api.b4.c$a.$allocate();
                    ((api.b4.c$a) o3).$init(o1);
                    ((api.c4.b) arg1).b(o2, o3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
