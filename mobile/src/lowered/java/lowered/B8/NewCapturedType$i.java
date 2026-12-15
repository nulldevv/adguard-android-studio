package lowered.B8;

/** NewCapturedType.kt (B8.i) */
public final class NewCapturedType$i {
    /** LE8/b; */
    public Object i;
    /** LB8/j; */
    public Object j;
    /** LA8/w0; */
    public Object k;
    /** LA8/d0; */
    public Object l;
    public boolean m;
    public boolean n;

    /** <init>(LE8/b;LA8/w0;LA8/l0;LJ7/g0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "captureStatus";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "projection";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "typeParameter";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = api.B8.NewCapturedType$j.$allocate();
        i6 = 6;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o2 = arg3;
        o5 = arg4;
        ((api.B8.NewCapturedType$j) o1).$init(o2, o3, o4, o5, i6, o7);
        i8 = 56;
        i9 = 0;
        o9 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = o0;
        o4 = arg2;
        ((api.B8.NewCapturedType$i) o1).$init(o2, o3, o4, o5, i6, i7, i8, o9);
        return;
    }

    /** <init>(LE8/b;LB8/j;LA8/w0;LA8/d0;ZZ)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        o0 = "captureStatus";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.A8.KotlinType$O) self).$init();
        ((api.B8.NewCapturedType$i) self).i = arg1;
        ((api.B8.NewCapturedType$i) self).j = arg2;
        ((api.B8.NewCapturedType$i) self).k = arg3;
        ((api.B8.NewCapturedType$i) self).l = arg4;
        ((api.B8.NewCapturedType$i) self).m = arg5;
        ((api.B8.NewCapturedType$i) self).n = arg6;
        return;
    }

    /** <init>(LE8/b;LB8/j;LA8/w0;LA8/d0;ZZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0, i6 = 0, iA4 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 8;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.A8.TypeAttributes$d0.i;
                    arg4 = ((api.A8.TypeAttributes$a) arg4).i();
                case 2:
                    o4 = arg4;
                    iA4 = arg7 & 16;
                    iA8 = 0;
                    arg8 = null;
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    i5 = iA8;
                    block = 5; continue;
                case 4:
                    i5 = arg5;
                case 5:
                    iA4 = arg7 & 32;
                    if (iA4 == 0) { block = 7; continue; }
                case 6:
                    i6 = iA8;
                    block = 8; continue;
                case 7:
                    i6 = arg6;
                case 8:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    ((api.B8.NewCapturedType$i) o0).$init(o1, o2, o3, o4, i5, i6);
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
        o0 = ((api.B8.NewCapturedType$i) self).l;
        return o0;
    }

    /** J0()LA8/h0; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewCapturedType$i) self).T0();
        return o0;
    }

    /** K0()Z */
    public static int K0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B8.NewCapturedType$i) self).m;
        return i0;
    }

    /** L0(LB8/g;)LA8/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.B8.NewCapturedType$i) self).X0(arg1);
        return arg1;
    }

    /** N0(Z)LA8/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.B8.NewCapturedType$i) self).W0(arg1);
        return oA1;
    }

    /** O0(LB8/g;)LA8/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.B8.NewCapturedType$i) self).X0(arg1);
        return arg1;
    }

    /** P0(LA8/d0;)LA8/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.B8.NewCapturedType$i) self).R0(arg1);
        return arg1;
    }

    /** Q0(Z)LA8/O; */
    public static Object Q0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.B8.NewCapturedType$i) self).W0(arg1);
        return oA1;
    }

    /** R0(LA8/d0;)LA8/O; */
    public static Object R0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0, i7 = 0;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.B8.NewCapturedType$i.$allocate();
        o2 = ((api.B8.NewCapturedType$i) self).i;
        o3 = ((api.B8.NewCapturedType$i) self).T0();
        o4 = ((api.B8.NewCapturedType$i) self).k;
        i6 = ((api.B8.NewCapturedType$i) self).K0();
        i7 = ((api.B8.NewCapturedType$i) self).n;
        o1 = o0;
        o5 = arg1;
        ((api.B8.NewCapturedType$i) o1).$init(o2, o3, o4, o5, i6, i7);
        return o0;
    }

    /** S0()LE8/b; */
    public static Object S0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewCapturedType$i) self).i;
        return o0;
    }

    /** T0()LB8/j; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewCapturedType$i) self).j;
        return o0;
    }

    /** U0()LA8/w0; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewCapturedType$i) self).k;
        return o0;
    }

    /** V0()Z */
    public static int V0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B8.NewCapturedType$i) self).n;
        return i0;
    }

    /** W0(Z)LB8/i; */
    public static Object W0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o9 = api.B8.NewCapturedType$i.$allocate();
        o1 = ((api.B8.NewCapturedType$i) self).i;
        o2 = ((api.B8.NewCapturedType$i) self).T0();
        o3 = ((api.B8.NewCapturedType$i) self).k;
        o4 = ((api.B8.NewCapturedType$i) self).I0();
        i7 = 32;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o0 = o9;
        i5 = arg1;
        ((api.B8.NewCapturedType$i) o0).$init(o1, o2, o3, o4, i5, i6, i7, o8);
        return o9;
    }

    /** X0(LB8/g;)LB8/i; */
    public static Object X0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o2 = ((api.B8.NewCapturedType$i) self).i;
                    o0 = ((api.B8.NewCapturedType$i) self).T0();
                    o3 = ((api.B8.NewCapturedType$j) o0).g(arg1);
                    o0 = ((api.B8.NewCapturedType$i) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.B8.KotlinTypeRefiner$g) arg1).h(o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                case 2:
                    o4 = arg1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 2; continue;
                case 4:
                    o5 = ((api.B8.NewCapturedType$i) self).I0();
                    i6 = ((api.B8.NewCapturedType$i) self).K0();
                    arg1 = api.B8.NewCapturedType$i.$allocate();
                    i7 = 0;
                    o7 = null;
                    i8 = 32;
                    i9 = 0;
                    o9 = null;
                    o1 = arg1;
                    ((api.B8.NewCapturedType$i) o1).$init(o2, o3, o4, o5, i6, i7, i8, o9);
                    return arg1;
            }
        }
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.C8.ErrorScopeKind.CAPTURED_TYPE_SCOPE;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.String[i1];
        i2 = 1;
        o0 = api.C8.ErrorUtils.a(o0, i2, o1);
        return o0;
    }
}
