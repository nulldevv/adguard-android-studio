package lowered.V0;

/** WebmasterIdSupporter.kt (V0.a$b$a) */
public final class WebmasterIdSupporter$b$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.V0.WebmasterIdSupporter$b$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LV0/a$b; */
    public static Object a(Object self, Object webmasterId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V0.WebmasterIdSupporter$b.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.V0.WebmasterIdSupporter$b.class);
                    o2 = ((api.V0.WebmasterIdSupporter$b) o2).getWebmasterIds();
                    i2 = api.n6.q.b0(o2, webmasterId);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.V0.WebmasterIdSupporter$b.class);
                    return o1;
            }
        }
    }
}
