package lowered.I3;

/** I3.c$a */
public final class c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I3.c$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LI3/c; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.I3.c.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.I3.c.class);
                    o3 = api.I3.c.access$getValue$p(o3);
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.c.class);
                    if (o1 != null) { block = 11; continue; }
                case 6:
                    o0 = api.I3.c.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.I3.c.class);
                    o3 = ((api.java.lang.Enum) o3).name();
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 == 0) { block = 7; continue; }
                case 9:
                    o2 = o1;
                case 10:
                    o1 = o2;
                    o1 = bridge.Runtime.cast(o1, api.I3.c.class);
                case 11:
                    return o1;
            }
        }
    }
}
