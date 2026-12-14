package lowered.m3;

/** m3.O$c */
public final class O$c {
    /** Lt7/a; */
    public Object a;
    /** Lm3/O$b; */
    public Object b;
    /** Lm3/O$b; */
    public Object c;
    public boolean d;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.m3.O$c) o0).$init(o1, o2, o3, i4, o5);
        return;
    }

    /** <init>(Lt7/a;Lm3/O$b;Lm3/O$b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m3.O$c) self).a = arg1;
        ((api.m3.O$c) self).b = arg2;
        ((api.m3.O$c) self).c = arg3;
        return;
    }

    /** <init>(Lt7/a;Lm3/O$b;Lm3/O$b;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = o0;
                case 6:
                    ((api.m3.O$c) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()Lt7/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.O$c) self).a;
        return o0;
    }

    /** b()Lm3/O$b; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.O$c) self).b;
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m3.O$c) self).d;
        return i0;
    }

    /** d()Lm3/O$b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.O$c) self).c;
        return o0;
    }

    /** e(Lt7/a;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.m3.O$c) self).a = arg1;
        return;
    }

    /** f(Z)V */
    public static void f(Object self, int arg1) throws Throwable {
        ((api.m3.O$c) self).d = arg1;
        return;
    }
}
