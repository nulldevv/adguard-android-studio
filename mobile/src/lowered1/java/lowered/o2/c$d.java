package lowered.o2;

/** o2.c$d */
public final class c$d {
    /** Lo2/c; */
    public Object e;

    /** <init>(Lo2/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.c$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.c$d) self).e;
                    o0 = api.o2.c.f(o0);
                    i0 = ((api.a1.a) o0).P2();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.o2.c$d) self).e;
                    o0 = api.o2.c.c(o0);
                    i0 = ((api.o.a) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.c$d) self).invoke();
        return o0;
    }
}
