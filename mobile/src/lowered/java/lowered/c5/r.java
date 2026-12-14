package lowered.c5;

/** c5.r */
public final class r {
    /** Ld5/c; */
    public Object a;
    /** Ld5/d; */
    public Object b;
    /** Le5/d; */
    public Object c;

    /** <init>(Ld5/c;Ld5/d;Le5/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "dataSource";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "config";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c5.r) self).a = arg1;
        ((api.c5.r) self).b = arg2;
        ((api.c5.r) self).c = arg3;
        return;
    }

    /** <init>(Ld5/c;Ld5/d;Le5/d;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA2 = 0, iA5 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.e5.d.$allocate();
                    i4 = 3;
                    i5 = 0;
                    o5 = null;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    o0 = arg3;
                    ((api.e5.d) o0).$init(l1, i3, i4, o5);
                case 4:
                    ((api.c5.r) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()Le5/d; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c5.r) self).c;
        return o0;
    }

    /** b()Ld5/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c5.r) self).a;
        return o0;
    }

    /** c()Ld5/d; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c5.r) self).b;
        return o0;
    }
}
