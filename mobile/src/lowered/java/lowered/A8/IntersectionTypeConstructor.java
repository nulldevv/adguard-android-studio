package lowered.A8;

/** IntersectionTypeConstructor.kt (A8.F) */
public final class IntersectionTypeConstructor {
    /** LA8/G; */
    public Object a;
    /** Ljava/util/LinkedHashSet; */
    public Object b;
    public int c;

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "typesToIntersect";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.java.util.Collection) arg1).isEmpty();
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init(arg1);
        ((api.A8.IntersectionTypeConstructor) self).b = o0;
        iA1 = ((api.java.lang.Object) o0).$hashCode();
        ((api.A8.IntersectionTypeConstructor) self).c = iA1;
        return;
    }

    /** <init>(Ljava/util/Collection;LA8/G;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.A8.IntersectionTypeConstructor) self).$init(arg1);
        ((api.A8.IntersectionTypeConstructor) self).a = arg2;
        return;
    }

    /** g(LA8/F;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.A8.IntersectionTypeConstructor$c.e;
                case 2:
                    arg1 = ((api.A8.IntersectionTypeConstructor) arg1).f(arg2);
                    return arg1;
            }
        }
    }

    /** c()Lt8/h; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.t8.TypeIntersectionScope.d;
        o1 = "member scope for intersection type";
        o2 = ((api.A8.IntersectionTypeConstructor) self).b;
        o0 = ((api.t8.TypeIntersectionScope$a) o0).a(o1, o2);
        return o0;
    }

    /** d()LA8/O; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        o0 = api.A8.TypeAttributes$d0.i;
        o1 = ((api.A8.TypeAttributes$a) o0).i();
        o3 = api.f7.q.m();
        o5 = ((api.A8.IntersectionTypeConstructor) self).c();
        o6 = api.A8.IntersectionTypeConstructor$a.$allocate();
        ((api.A8.IntersectionTypeConstructor$a) o6).$init(self);
        i4 = 0;
        o4 = null;
        o2 = self;
        o0 = api.A8.KotlinTypeFactory$H.l(o1, o2, o3, i4, o5, o6);
        return o0;
    }

    /** e()LA8/G; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.IntersectionTypeConstructor) self).a;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    o0 = ((api.A8.IntersectionTypeConstructor) self).b;
                    arg1 = bridge.Runtime.cast(arg1, api.A8.IntersectionTypeConstructor.class);
                    arg1 = ((api.A8.IntersectionTypeConstructor) arg1).b;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    return iA1;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        o0 = "getProperTypeRelatedToStringify";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.A8.IntersectionTypeConstructor) self).b;
        o1 = api.A8.Comparisons$b.$allocate();
        ((api.A8.Comparisons$b) o1).$init(arg1);
        o2 = api.f7.q.S0(o0, o1);
        o8 = api.A8.IntersectionTypeConstructor$d.$allocate();
        ((api.A8.IntersectionTypeConstructor$d) o8).$init(arg1);
        i9 = 24;
        i10 = 0;
        o10 = null;
        o3 = " & ";
        o4 = "{";
        o5 = "}";
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        arg1 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return arg1;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** h(LB8/g;)LA8/F; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.IntersectionTypeConstructor) self).p();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o2).L0(arg1);
                    ((api.java.util.Collection) o1).add(o2);
                    i2 = 1;
                    block = 1; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o2 = ((api.A8.IntersectionTypeConstructor) self).e();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.A8.KotlinType$G) o2).L0(arg1);
                case 7:
                    arg1 = api.A8.IntersectionTypeConstructor.$allocate();
                    ((api.A8.IntersectionTypeConstructor) arg1).$init(o1);
                    o0 = ((api.A8.IntersectionTypeConstructor) arg1).i(o0);
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = self;
                case 10:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A8.IntersectionTypeConstructor) self).c;
        return i0;
    }

    /** i(LA8/G;)LA8/F; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A8.IntersectionTypeConstructor.$allocate();
        o1 = ((api.A8.IntersectionTypeConstructor) self).b;
        ((api.A8.IntersectionTypeConstructor) o0).$init(o1, arg1);
        return o0;
    }

    /** o()LG7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.A8.IntersectionTypeConstructor) self).b;
        o0 = ((api.java.util.AbstractCollection) o0).iterator();
        o0 = ((api.java.util.Iterator) o0).next();
        o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
        o0 = ((api.A8.KotlinType$G) o0).J0();
        o0 = ((api.A8.TypeConstructor) o0).o();
        o1 = "getBuiltIns(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** p()Ljava/util/Collection; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.IntersectionTypeConstructor) self).b;
        return o0;
    }

    /** q(LB8/g;)LA8/h0; */
    public static Object q(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A8.IntersectionTypeConstructor) self).h(arg1);
        return arg1;
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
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
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        o0 = api.A8.IntersectionTypeConstructor.g(self, o0, i1, o0);
        return o0;
    }
}
