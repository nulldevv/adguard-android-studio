package lowered.p2;

/** p2.N$a */
public final class N$a {
    /** Lp2/G; */
    public Object a;
    /** Lp2/N$b; */
    public Object b;
    public boolean c;
    /** Lp2/N$c; */
    public Object d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.p2.N$a) o0).$init(o1, o2, i3, o4, i5, o6);
        return;
    }

    /** <init>(Lp2/G;Lp2/N$b;ZLp2/N$c;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.p2.N$a) self).a = arg1;
        ((api.p2.N$a) self).b = arg2;
        ((api.p2.N$a) self).c = arg3;
        ((api.p2.N$a) self).d = arg4;
        return;
    }

    /** <init>(Lp2/G;Lp2/N$b;ZLp2/N$c;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = 0;
                    oA3 = null;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = o0;
                case 8:
                    ((api.p2.N$a) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Lp2/G; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.N$a) self).a;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.p2.N$a) self).c;
        return i0;
    }

    /** c()Lp2/N$c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.N$a) self).d;
        return o0;
    }

    /** d()Lp2/N$b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.N$a) self).b;
        return o0;
    }
}
