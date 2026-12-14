package lowered.L1;

/** L1.i$a */
public final class i$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.L1.i$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LL1/i; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.L1.i.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L1.i.class);
                    o3 = ((api.java.lang.Enum) o2).name();
                    i3 = api.kotlin.jvm.internal.p.b(o3, arg1);
                    if (i3 != 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.L1.i) o2).getValue();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.L1.i.class);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = api.L1.i.Regular;
                case 8:
                    return o1;
            }
        }
    }
}
