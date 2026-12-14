package lowered.o2;

/** o2.c$e$a */
public final class c$e$a {
    public boolean e;
    /** Lo2/c; */
    public Object i;

    /** <init>(ZLo2/c;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.o2.c$e$a) self).e = arg1;
        ((api.o2.c$e$a) self).i = arg2;
        arg1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(arg1);
        return;
    }

    /** a()Lo2/N0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o2.c$e$a) self).e;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.o2.c$e$a) self).i;
                    o0 = api.o2.c.c(o0);
                    i0 = ((api.o.a) o0).a();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.o2.N0$c.$allocate();
                    o1 = api.o2.w0$c.a;
                    ((api.o2.N0$c) o0).$init(o1);
                    return o0;
                case 3:
                    o0 = ((api.o2.c$e$a) self).i;
                    o0 = api.o2.c.f(o0);
                    i1 = ((api.o2.c$e$a) self).e;
                    ((api.a1.a) o0).M9(i1);
                    o0 = api.o2.N0$a.a;
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.c$e$a) self).a();
        return o0;
    }
}
