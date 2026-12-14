package lowered.b2;

/** b2.o$h */
public final class o$h {
    /** LL2/a; */
    public Object e;
    /** Lb2/o; */
    public Object i;

    /** <init>(LL2/a;Lb2/o;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.o$h) self).e = arg1;
        ((api.b2.o$h) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.o$h) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.o$h) self).e;
                    i0 = ((api.L2.a) o0).c();
                    i1 = 10000;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.b2.o$h) self).i;
                    o0 = api.b2.o.b(o0);
                    i1 = 0;
                    o1 = null;
                    ((api.w.b) o0).G0(o1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.b2.o$h) self).i;
                    o0 = api.b2.o.c(o0);
                    o1 = ((api.b2.o$h) self).e;
                    o2 = ((api.b2.o$h) self).i;
                    o2 = api.b2.o.c(o2);
                    o2 = ((api.K2.d) o2).i();
                    o0 = ((api.K2.d) o0).j(o1, o2);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.b2.o$h) self).i;
                    o1 = api.b2.o.b(o1);
                    ((api.w.b) o1).G0(o0);
                case 4:
                    o0 = ((api.b2.o$h) self).i;
                    api.b2.o.e(o0);
                    return;
            }
        }
    }
}
