package lowered.n8;

/** n8.a */
public final class a {
    /** LA8/l0; */
    public Object i;
    /** Ln8/b; */
    public Object j;
    public boolean k;
    /** LA8/d0; */
    public Object l;

    /** <init>(LA8/l0;Ln8/b;ZLA8/d0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "typeProjection";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "constructor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "attributes";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.A8.O) self).$init();
        ((api.n8.a) self).i = arg1;
        ((api.n8.a) self).j = arg2;
        ((api.n8.a) self).k = arg3;
        ((api.n8.a) self).l = arg4;
        return;
    }

    /** <init>(LA8/l0;Ln8/b;ZLA8/d0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.n8.c.$allocate();
                    ((api.n8.c) arg2).$init(arg1);
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.A8.d0.i;
                    arg4 = ((api.A8.d0$a) arg4).i();
                case 6:
                    ((api.n8.a) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** H0()Ljava/util/List; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** I0()LA8/d0; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n8.a) self).l;
        return o0;
    }

    /** J0()LA8/h0; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n8.a) self).S0();
        return o0;
    }

    /** K0()Z */
    public static int K0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.n8.a) self).k;
        return i0;
    }

    /** L0(LB8/g;)LA8/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.n8.a) self).U0(arg1);
        return arg1;
    }

    /** N0(Z)LA8/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.n8.a) self).T0(arg1);
        return oA1;
    }

    /** O0(LB8/g;)LA8/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.n8.a) self).U0(arg1);
        return arg1;
    }

    /** P0(LA8/d0;)LA8/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.n8.a) self).R0(arg1);
        return arg1;
    }

    /** Q0(Z)LA8/O; */
    public static Object Q0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.n8.a) self).T0(arg1);
        return oA1;
    }

    /** R0(LA8/d0;)LA8/O; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.n8.a.$allocate();
        o1 = ((api.n8.a) self).i;
        o2 = ((api.n8.a) self).S0();
        i3 = ((api.n8.a) self).K0();
        ((api.n8.a) o0).$init(o1, o2, i3, arg1);
        return o0;
    }

    /** S0()Ln8/b; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n8.a) self).j;
        return o0;
    }

    /** T0(Z)Ln8/a; */
    public static Object T0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n8.a) self).K0();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.n8.a.$allocate();
                    o1 = ((api.n8.a) self).i;
                    o2 = ((api.n8.a) self).S0();
                    o3 = ((api.n8.a) self).I0();
                    ((api.n8.a) o0).$init(o1, o2, arg1, o3);
                    return o0;
            }
        }
    }

    /** U0(LB8/g;)Ln8/a; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.n8.a.$allocate();
        o1 = ((api.n8.a) self).i;
        arg1 = ((api.A8.l0) o1).q(arg1);
        o1 = "refine(...)";
        api.kotlin.jvm.internal.p.f(arg1, o1);
        o1 = ((api.n8.a) self).S0();
        i2 = ((api.n8.a) self).K0();
        o3 = ((api.n8.a) self).I0();
        ((api.n8.a) o0).$init(arg1, o1, i2, o3);
        return o0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.C8.g.CAPTURED_TYPE_SCOPE;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.String[i1];
        i2 = 1;
        o0 = api.C8.k.a(o0, i2, o1);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Captured(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.n8.a) self).i;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = ((api.n8.a) self).K0();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "?";
                    block = 3; continue;
                case 2:
                    o1 = "";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
