package lowered.J7;

/** NewCapturedType.kt (J7.j) */
public final class NewCapturedType$j {
    /** LI7/l0; */
    public Object a;
    /** LB6/a; */
    public Object b;
    /** LJ7/j; */
    public Object c;
    /** LR6/g0; */
    public Object d;
    /** Lm6/g; */
    public Object e;

    /** <init>(LI7/l0;LB6/a;LJ7/j;LR6/g0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "projection";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J7.NewCapturedType$j) self).a = arg1;
        ((api.J7.NewCapturedType$j) self).b = arg2;
        ((api.J7.NewCapturedType$j) self).c = arg3;
        ((api.J7.NewCapturedType$j) self).d = arg4;
        arg1 = api.m6.Lazy$k.PUBLICATION;
        arg2 = api.J7.NewCapturedType$b.$allocate();
        ((api.J7.NewCapturedType$b) arg2).$init(self);
        arg1 = api.m6.h.b(arg1, arg2);
        ((api.J7.NewCapturedType$j) self).e = arg1;
        return;
    }

    /** <init>(LI7/l0;LB6/a;LJ7/j;LR6/g0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = o0;
                case 6:
                    ((api.J7.NewCapturedType$j) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** <init>(LI7/l0;Ljava/util/List;LJ7/j;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "projection";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "supertypes";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o3 = api.J7.NewCapturedType$a.$allocate();
        ((api.J7.NewCapturedType$a) o3).$init(arg2);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o4 = arg3;
        ((api.J7.NewCapturedType$j) o1).$init(o2, o3, o4, o5, i6, o7);
        return;
    }

    /** <init>(LI7/l0;Ljava/util/List;LJ7/j;ILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    ((api.J7.NewCapturedType$j) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** c(LJ7/j;)LB6/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.J7.NewCapturedType$j) arg1).b;
        return arg1;
    }

    /** b()LI7/l0; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NewCapturedType$j) self).a;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.NewCapturedType$j) self).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NewCapturedType$j) self).e;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.J7.NewCapturedType$j.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.NewCapturedType$j.class);
                    o1 = ((api.J7.NewCapturedType$j) self).c;
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = self;
                case 9:
                    o3 = ((api.J7.NewCapturedType$j) arg1).c;
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = o3;
                case 12:
                    if (o1 != arg1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = i2;
                case 15:
                    return i0;
            }
        }
    }

    /** f(Ljava/util/List;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "supertypes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.J7.NewCapturedType$c.$allocate();
        ((api.J7.NewCapturedType$c) o0).$init(arg1);
        ((api.J7.NewCapturedType$j) self).b = o0;
        return;
    }

    /** g(LJ7/g;)LJ7/j; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.J7.NewCapturedType$j) self).b();
                    o0 = ((api.I7.TypeProjection) o0).p(arg1);
                    o1 = "refine(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ((api.J7.NewCapturedType$j) self).b;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J7.NewCapturedType$d.$allocate();
                    ((api.J7.NewCapturedType$d) o1).$init(self, arg1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = ((api.J7.NewCapturedType$j) self).c;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = self;
                case 5:
                    o2 = ((api.J7.NewCapturedType$j) self).d;
                    o3 = api.J7.NewCapturedType$j.$allocate();
                    ((api.J7.NewCapturedType$j) o3).$init(o0, o1, arg1, o2);
                    return o3;
            }
        }
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.NewCapturedType$j) self).c;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.J7.NewCapturedType$j) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) self).$parent$$hashCode();
                case 3:
                    return i0;
            }
        }
    }

    /** n()LO6/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J7.NewCapturedType$j) self).b();
        o0 = ((api.I7.TypeProjection) o0).getType();
        o1 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = api.N7.TypeUtils.i(o0);
        return o0;
    }

    /** o()Ljava/util/Collection; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.NewCapturedType$j) self).d();
        return o0;
    }

    /** p(LJ7/g;)LI7/h0; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = ((api.J7.NewCapturedType$j) self).g(arg1);
        return arg1;
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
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
        o1 = "CapturedType(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.J7.NewCapturedType$j) self).b();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
