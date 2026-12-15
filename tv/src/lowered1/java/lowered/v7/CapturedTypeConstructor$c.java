package lowered.v7;

/** CapturedTypeConstructor.kt (v7.c) */
public final class CapturedTypeConstructor$c {
    /** LI7/l0; */
    public Object a;
    /** LJ7/j; */
    public Object b;

    /** <init>(LI7/l0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "projection";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.v7.CapturedTypeConstructor$c) self).a = arg1;
        arg1 = ((api.v7.CapturedTypeConstructor$c) self).b();
        ((api.I7.TypeProjection) arg1).a();
        arg1 = api.I7.Variance.INVARIANT;
        return;
    }

    /** b()LI7/l0; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v7.CapturedTypeConstructor$c) self).a;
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

    /** d()LJ7/j; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v7.CapturedTypeConstructor$c) self).b;
        return o0;
    }

    /** e(LJ7/g;)Lv7/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.v7.CapturedTypeConstructor$c.$allocate();
        o1 = ((api.v7.CapturedTypeConstructor$c) self).b();
        arg1 = ((api.I7.TypeProjection) o1).p(arg1);
        o1 = "refine(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
        ((api.v7.CapturedTypeConstructor$c) o0).$init(arg1);
        return o0;
    }

    /** f(LJ7/j;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.v7.CapturedTypeConstructor$c) self).b = arg1;
        return;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        return o0;
    }

    /** n()LO6/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.v7.CapturedTypeConstructor$c) self).b();
        o0 = ((api.I7.TypeProjection) o0).getType();
        o0 = ((api.I7.KotlinType$G) o0).J0();
        o0 = ((api.I7.TypeConstructor) o0).n();
        o1 = "getBuiltIns(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** o()Ljava/util/Collection; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v7.CapturedTypeConstructor$c) self).b();
                    o0 = ((api.I7.TypeProjection) o0).a();
                    o1 = api.I7.Variance.OUT_VARIANCE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.v7.CapturedTypeConstructor$c) self).b();
                    o0 = ((api.I7.TypeProjection) o0).getType();
                    block = 3; continue;
                case 2:
                    o0 = ((api.v7.CapturedTypeConstructor$c) self).n();
                    o0 = ((api.O6.KotlinBuiltIns) o0).I();
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = api.n6.q.e(o0);
                    return o0;
            }
        }
    }

    /** p(LJ7/g;)LI7/h0; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = ((api.v7.CapturedTypeConstructor$c) self).e(arg1);
        return arg1;
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v7.CapturedTypeConstructor$c) self).c();
        o0 = bridge.Runtime.cast(o0, api.R6.ClassifierDescriptor.class);
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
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
        o1 = ((api.v7.CapturedTypeConstructor$c) self).b();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
