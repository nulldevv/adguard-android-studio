package lowered.B8;

/** NewKotlinTypeChecker.kt (B8.m) */
public final class NewKotlinTypeChecker$m {
    /** LB8/g; */
    public Object c;
    /** LB8/f; */
    public Object d;
    /** Lm8/l; */
    public Object e;

    /** <init>(LB8/g;LB8/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "kotlinTypePreparator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.B8.NewKotlinTypeChecker$m) self).c = arg1;
        ((api.B8.NewKotlinTypeChecker$m) self).d = arg2;
        arg1 = ((api.B8.NewKotlinTypeChecker$m) self).d();
        arg1 = api.m8.OverridingUtil.m(arg1);
        arg2 = "createWithTypeRefiner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.B8.NewKotlinTypeChecker$m) self).e = arg1;
        return;
    }

    /** <init>(LB8/g;LB8/f;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.B8.KotlinTypePreparator$a.a;
                case 2:
                    ((api.B8.NewKotlinTypeChecker$m) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()Lm8/l; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewKotlinTypeChecker$m) self).e;
        return o0;
    }

    /** b(LA8/G;LA8/G;)Z */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        o0 = "subtype";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "supertype";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o5 = ((api.B8.NewKotlinTypeChecker$m) self).d();
        o4 = ((api.B8.NewKotlinTypeChecker$m) self).f();
        i6 = 6;
        i7 = 0;
        o7 = null;
        i1 = 1;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = api.B8.ClassicTypeCheckerState.b(i1, i2, o3, o4, o5, i6, o7);
        arg1 = ((api.A8.KotlinType$G) arg1).M0();
        arg2 = ((api.A8.KotlinType$G) arg2).M0();
        iA1 = ((api.B8.NewKotlinTypeChecker$m) self).g(o0, arg1, arg2);
        return iA1;
    }

    /** c(LA8/G;LA8/G;)Z */
    public static int c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        o0 = "a";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "b";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o5 = ((api.B8.NewKotlinTypeChecker$m) self).d();
        o4 = ((api.B8.NewKotlinTypeChecker$m) self).f();
        i6 = 6;
        i7 = 0;
        o7 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = api.B8.ClassicTypeCheckerState.b(i1, i2, o3, o4, o5, i6, o7);
        arg1 = ((api.A8.KotlinType$G) arg1).M0();
        arg2 = ((api.A8.KotlinType$G) arg2).M0();
        iA1 = ((api.B8.NewKotlinTypeChecker$m) self).e(o0, arg1, arg2);
        return iA1;
    }

    /** d()LB8/g; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewKotlinTypeChecker$m) self).c;
        return o0;
    }

    /** e(LA8/g0;LA8/w0;LA8/w0;)Z */
    public static int e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "a";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "b";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = api.A8.AbstractTypeChecker$f.a;
        iA1 = ((api.A8.AbstractTypeChecker$f) o0).k(arg1, arg2, arg3);
        return iA1;
    }

    /** f()LB8/f; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B8.NewKotlinTypeChecker$m) self).d;
        return o0;
    }

    /** g(LA8/g0;LA8/w0;LA8/w0;)Z */
    public static int g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "subType";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "superType";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o1 = api.A8.AbstractTypeChecker$f.a;
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        iA1 = api.A8.AbstractTypeChecker$f.t(o1, o2, o3, o4, i5, i6, o7);
        return iA1;
    }
}
