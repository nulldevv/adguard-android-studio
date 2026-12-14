package lowered.K7;

/** K7.h */
public final class h {
    /** LI7/h0; */
    public Object i;
    /** LB7/h; */
    public Object j;
    /** LK7/j; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    public boolean m;
    /** [Ljava/lang/String; */
    public String[] n;
    public String o;

    /** <init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "constructor";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "memberScope";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "kind";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.I7.O) self).$init();
        ((api.K7.h) self).i = arg1;
        ((api.K7.h) self).j = arg2;
        ((api.K7.h) self).k = arg3;
        ((api.K7.h) self).l = arg4;
        ((api.K7.h) self).m = arg5;
        ((api.K7.h) self).n = arg6;
        arg1 = api.kotlin.jvm.internal.K.a;
        arg1 = ((api.K7.j) arg3).getDebugMessage();
        iA2 = java.lang.reflect.Array.getLength(arg6);
        arg2 = api.java.util.Arrays.copyOf$2(arg6, iA2);
        iA3 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, iA3);
        arg1 = api.java.lang.String.format(arg1, arg2);
        arg2 = "format(...)";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        ((api.K7.h) self).o = arg1;
        return;
    }

    /** <init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA5 = null;
        int i5 = 0, iA4 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 8;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.n6.q.m();
                case 2:
                    o4 = arg4;
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    arg5 = 0;
                    oA5 = null;
                case 4:
                    i5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o6 = arg6;
                    ((api.K7.h) o0).$init(o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** H0()Ljava/util/List; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K7.h) self).l;
        return o0;
    }

    /** I0()LI7/d0; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.I7.d0.i;
        o0 = ((api.I7.d0$a) o0).i();
        return o0;
    }

    /** J0()LI7/h0; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K7.h) self).i;
        return o0;
    }

    /** K0()Z */
    public static int K0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K7.h) self).m;
        return i0;
    }

    /** L0(LJ7/g;)LI7/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.K7.h) self).U0(arg1);
        return arg1;
    }

    /** N0(Z)LI7/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.K7.h) self).Q0(arg1);
        return oA1;
    }

    /** O0(LJ7/g;)LI7/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.K7.h) self).U0(arg1);
        return arg1;
    }

    /** P0(LI7/d0;)LI7/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.K7.h) self).R0(arg1);
        return arg1;
    }

    /** Q0(Z)LI7/O; */
    public static Object Q0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0;
        o7 = api.K7.h.$allocate();
        o1 = ((api.K7.h) self).J0();
        o2 = ((api.K7.h) self).o();
        o3 = ((api.K7.h) self).k;
        o4 = ((api.K7.h) self).H0();
        o0 = ((api.K7.h) self).n;
        i5 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i5);
        o6 = o0;
        o6 = bridge.Runtime.cast(o6, api.java.lang.String[].class);
        o0 = o7;
        i5 = arg1;
        ((api.K7.h) o0).$init(o1, o2, o3, o4, i5, o6);
        return o7;
    }

    /** R0(LI7/d0;)LI7/O; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return self;
    }

    /** S0()Ljava/lang/String; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K7.h) self).o;
        return o0;
    }

    /** T0()LK7/j; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K7.h) self).k;
        return o0;
    }

    /** U0(LJ7/g;)LK7/h; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return self;
    }

    /** V0(Ljava/util/List;)LK7/h; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0;
        o0 = "newArguments";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.K7.h.$allocate();
        o2 = ((api.K7.h) self).J0();
        o3 = ((api.K7.h) self).o();
        o4 = ((api.K7.h) self).k;
        i6 = ((api.K7.h) self).K0();
        o1 = ((api.K7.h) self).n;
        i5 = java.lang.reflect.Array.getLength(o1);
        o1 = api.java.util.Arrays.copyOf$2(o1, i5);
        o7 = o1;
        o7 = bridge.Runtime.cast(o7, api.java.lang.String[].class);
        o1 = o0;
        o5 = arg1;
        ((api.K7.h) o1).$init(o2, o3, o4, o5, i6, o7);
        return o0;
    }

    /** o()LB7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K7.h) self).j;
        return o0;
    }
}
