package lowered.I0;

/** OrbotSupporter.kt (I0.b$c$a) */
public final class OrbotSupporter$c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I0.OrbotSupporter$c$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LI0/b$c; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I0.OrbotSupporter$c.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.I0.OrbotSupporter$c) o3).getStatus();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    return o3;
            }
        }
    }
}
