package lowered.n8;

/** CapturedTypeConstructor.kt (n8.c) */
public final class CapturedTypeConstructor$c {
    /** LA8/l0; */
    public Object a;
    /** LB8/j; */
    public Object b;

    /** <init>(LA8/l0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "projection";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n8.CapturedTypeConstructor$c) self).a = arg1;
        arg1 = ((api.n8.CapturedTypeConstructor$c) self).b();
        ((api.A8.TypeProjection) arg1).a();
        arg1 = api.A8.Variance.INVARIANT;
        return;
    }

    /** b()LA8/l0; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n8.CapturedTypeConstructor$c) self).a;
        return o0;
    }

    /** c()Ljava/lang/Void; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** d()LB8/j; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n8.CapturedTypeConstructor$c) self).b;
        return o0;
    }

    /** e(LB8/g;)Ln8/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.n8.CapturedTypeConstructor$c.$allocate();
        o1 = ((api.n8.CapturedTypeConstructor$c) self).b();
        arg1 = ((api.A8.TypeProjection) o1).q(arg1);
        o1 = "refine(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        ((api.n8.CapturedTypeConstructor$c) o0).$init(arg1);
        return o0;
    }

    /** f(LB8/j;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.n8.CapturedTypeConstructor$c) self).b = arg1;
        return;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** o()LG7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.n8.CapturedTypeConstructor$c) self).b();
        o0 = ((api.A8.TypeProjection) o0).getType();
        o0 = ((api.A8.KotlinType$G) o0).J0();
        o0 = ((api.A8.TypeConstructor) o0).o();
        o1 = "getBuiltIns(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** p()Ljava/util/Collection; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n8.CapturedTypeConstructor$c) self).b();
                    o0 = ((api.A8.TypeProjection) o0).a();
                    o1 = api.A8.Variance.OUT_VARIANCE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.n8.CapturedTypeConstructor$c) self).b();
                    o0 = ((api.A8.TypeProjection) o0).getType();
                    block = 3; continue;
                case 2:
                    o0 = ((api.n8.CapturedTypeConstructor$c) self).o();
                    o0 = ((api.G7.KotlinBuiltIns) o0).I();
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = api.f7.q.e(o0);
                    return o0;
            }
        }
    }

    /** q(LB8/g;)LA8/h0; */
    public static Object q(Object self, Object arg1) throws Throwable {
        arg1 = ((api.n8.CapturedTypeConstructor$c) self).e(arg1);
        return arg1;
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n8.CapturedTypeConstructor$c) self).c();
        o0 = bridge.Runtime.cast(o0, api.J7.ClassifierDescriptor.class);
        return o0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "CapturedTypeConstructor(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.n8.CapturedTypeConstructor$c) self).b();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
