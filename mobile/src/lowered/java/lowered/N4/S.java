package lowered.N4;

/** N4.S */
public final class S {
    public int a;
    /** Lt7/o; */
    public Object b;
    /** Lt7/a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    public boolean f;

    /** <init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "bindViewHolder";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N4.S) self).a = arg1;
        ((api.N4.S) self).b = arg2;
        ((api.N4.S) self).c = arg3;
        ((api.N4.S) self).d = arg4;
        ((api.N4.S) self).e = arg5;
        ((api.N4.S) self).f = arg6;
        return;
    }

    /** <init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg3;
                case 3:
                    i0 = arg7 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o6 = o1;
                    block = 6; continue;
                case 5:
                    o6 = arg4;
                case 6:
                    i0 = arg7 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o7 = o1;
                    block = 9; continue;
                case 8:
                    o7 = arg5;
                case 9:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = 1;
                    i8 = i0;
                    block = 12; continue;
                case 11:
                    i8 = arg6;
                case 12:
                    o2 = self;
                    i3 = arg1;
                    o4 = arg2;
                    ((api.N4.S) o2).$init(i3, o4, o5, o6, o7, i8);
                    return;
            }
        }
    }

    /** c()Lkotlin/jvm/functions/Function1; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.S) self).e;
        return o0;
    }

    /** d()Lkotlin/jvm/functions/Function1; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.S) self).d;
        return o0;
    }

    /** e()Lt7/o; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.S) self).b;
        return o0;
    }

    /** f()Lt7/a; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.S) self).c;
        return o0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N4.S) self).a;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N4.S) self).f;
        return i0;
    }
}
