package lowered.b8;

/** b8.r$a */
public final class r$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.b8.r$a) self).$init();
        return;
    }

    /** a()Lb8/t; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (self instanceof api.b8.r$a$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o0 = bridge.Runtime.cast(o0, api.b8.r$a$b.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.b8.r$a$b) o0).b();
                case 5:
                    return o1;
            }
        }
    }
}
