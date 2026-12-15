package lowered.e7;

/** LazyJavaClassMemberScope.kt (e7.g) */
public final class LazyJavaClassMemberScope {
    /** LR6/e; */
    public Object n;
    /** Lh7/g; */
    public Object o;
    public boolean p;
    /** LH7/i; */
    public Object q;
    /** LH7/i; */
    public Object r;
    /** LH7/i; */
    public Object s;
    /** LH7/i; */
    public Object t;
    /** LH7/h; */
    public Object u;

    /** <init>(Ld7/g;LR6/e;Lh7/g;ZLe7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "ownerDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.e7.LazyJavaScope) self).$init(arg1, arg5);
        ((api.e7.LazyJavaClassMemberScope) self).n = arg2;
        ((api.e7.LazyJavaClassMemberScope) self).o = arg3;
        ((api.e7.LazyJavaClassMemberScope) self).p = arg4;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaClassMemberScope$f.$allocate();
        ((api.e7.LazyJavaClassMemberScope$f) arg3).$init(self, arg1);
        arg2 = ((api.H7.StorageManager) arg2).a(arg3);
        ((api.e7.LazyJavaClassMemberScope) self).q = arg2;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaClassMemberScope$j.$allocate();
        ((api.e7.LazyJavaClassMemberScope$j) arg3).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).a(arg3);
        ((api.e7.LazyJavaClassMemberScope) self).r = arg2;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaClassMemberScope$h.$allocate();
        ((api.e7.LazyJavaClassMemberScope$h) arg3).$init(arg1, self);
        arg2 = ((api.H7.StorageManager) arg2).a(arg3);
        ((api.e7.LazyJavaClassMemberScope) self).s = arg2;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaClassMemberScope$g.$allocate();
        ((api.e7.LazyJavaClassMemberScope$g) arg3).$init(self);
        arg2 = ((api.H7.StorageManager) arg2).a(arg3);
        ((api.e7.LazyJavaClassMemberScope) self).t = arg2;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaClassMemberScope$k.$allocate();
        ((api.e7.LazyJavaClassMemberScope$k) arg3).$init(self, arg1);
        arg1 = ((api.H7.StorageManager) arg2).i(arg3);
        ((api.e7.LazyJavaClassMemberScope) self).u = arg1;
        return;
    }

    /** <init>(Ld7/g;LR6/e;Lh7/g;ZLe7/g;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    iA5 = 0;
                    arg5 = null;
                case 2:
                    o5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    ((api.e7.LazyJavaClassMemberScope) o0).$init(o1, o2, o3, i4, o5);
                    return;
            }
        }
    }

    /** M(Le7/g;)LR6/d; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).e0();
        return arg1;
    }

    /** N(Le7/g;)LR6/d; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).f0();
        return arg1;
    }

    /** O(Le7/g;)LH7/i; */
    public static Object O(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).t;
        return arg1;
    }

    /** P(Le7/g;)LH7/i; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).s;
        return arg1;
    }

    /** Q(Le7/g;)Lh7/g; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).o;
        return arg1;
    }

    /** R(Le7/g;)LH7/i; */
    public static Object R(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).r;
        return arg1;
    }

    /** S(Le7/g;Lh7/k;)Lc7/b; */
    public static Object S(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).H0(arg2);
        return arg1;
    }

    /** T(Le7/g;Lq7/f;)Ljava/util/Collection; */
    public static Object T(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).J0(arg2);
        return arg1;
    }

    /** U(Le7/g;Lq7/f;)Ljava/util/Collection; */
    public static Object U(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).K0(arg2);
        return arg1;
    }

    /** k0(Le7/g;Lh7/r;LI7/G;LR6/E;ILjava/lang/Object;)Lc7/f; */
    public static Object k0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.e7.LazyJavaClassMemberScope) arg1).j0(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** A0(Lq7/f;)Ljava/util/Set; */
    public static Object A0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).c0();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    o2 = ((api.I7.KotlinType$G) o2).o();
                    o3 = api.Z6.LookupLocation$d.WHEN_GET_SUPER_MEMBERS;
                    o2 = ((api.B7.MemberScope$h) o2).c(arg1, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.R6.PropertyDescriptor.class);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o1, o3);
                    block = 1; continue;
                case 6:
                    arg1 = api.n6.q.d1(o1);
                    return arg1;
            }
        }
    }

    /** B0(LR6/a0;LR6/y;)Z */
    public static int B0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    o3 = api.j7.y.c(arg1, i0, i0, i1, o2);
                    o4 = ((api.R6.FunctionDescriptor) arg2).a();
                    o5 = "getOriginal(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o1 = api.j7.y.c(o4, i0, i0, i1, o2);
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o3, o1);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.e7.LazyJavaClassMemberScope) self).p0(arg1, arg2);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** C()LR6/m; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
        return o0;
    }

    /** C0(LR6/a0;)Z */
    public static int C0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.Named) arg1).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.a7.F.a(o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.q7.Name.class);
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).A0(o1);
                    i3 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.java.util.Collection) o1).isEmpty();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.PropertyDescriptor.class);
                    o4 = api.e7.LazyJavaClassMemberScope$i.$allocate();
                    ((api.e7.LazyJavaClassMemberScope$i) o4).$init(arg1, self);
                    i4 = ((api.e7.LazyJavaClassMemberScope) self).o0(o3, o4);
                    if (i4 == 0) { block = 9; continue; }
                case 11:
                    i3 = ((api.R6.VariableDescriptor) o3).f0();
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.R6.Named) arg1).getName();
                    o3 = ((api.q7.Name) o3).e();
                    o4 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    i3 = api.a7.JvmAbi.d(o3);
                    if (i3 != 0) { block = 9; continue; }
                case 13:
                    return i2;
                case 14:
                    i0 = ((api.e7.LazyJavaClassMemberScope) self).q0(arg1);
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    i0 = ((api.e7.LazyJavaClassMemberScope) self).L0(arg1);
                    if (i0 != 0) { block = 18; continue; }
                case 16:
                    iA1 = ((api.e7.LazyJavaClassMemberScope) self).s0(arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    i2 = 1;
                case 18:
                    return i2;
            }
        }
    }

    /** D0(LR6/a0;Lkotlin/jvm/functions/Function1;Ljava/util/Collection;)LR6/a0; */
    public static Object D0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.a7.f.k(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg2 = ((api.e7.LazyJavaClassMemberScope) self).h0(arg1, arg2);
                    if (arg2 == null) { block = 8; continue; }
                case 3:
                    i1 = ((api.e7.LazyJavaClassMemberScope) self).C0(arg2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = o0;
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).g0(arg2, arg1, arg3);
                case 8:
                    return o0;
            }
        }
    }

    /** E0(LR6/a0;Lkotlin/jvm/functions/Function1;Lq7/f;Ljava/util/Collection;)LR6/a0; */
    public static Object E0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.a7.H.d(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.SimpleFunctionDescriptor.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.a7.H.b(arg1);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = api.q7.Name.j(o1);
                    o2 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Collection.class);
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.SimpleFunctionDescriptor.class);
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).m0(o1, arg3);
                    i2 = ((api.e7.LazyJavaClassMemberScope) self).r0(arg1, o1);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).g0(o1, arg1, arg4);
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }

    /** F0(LR6/a0;Lkotlin/jvm/functions/Function1;)LR6/a0; */
    public static Object F0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.R6.FunctionDescriptor) arg1).isSuspend();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.R6.Named) arg1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).n0(o0);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.e7.LazyJavaClassMemberScope) self).p0(o0, arg1);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 3; continue; }
                case 9:
                    o1 = o0;
                case 10:
                    return o1;
            }
        }
    }

    /** G(Lc7/e;)Z */
    public static int G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    i0 = ((api.h7.g) o0).t();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.e7.LazyJavaClassMemberScope) self).C0(arg1);
                    return iA1;
            }
        }
    }

    /** G0(Lq7/f;LZ6/b;)V */
    public static void G0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.e7.LazyJavaScope) self).w();
        o0 = ((api.d7.g) o0).a();
        o0 = ((api.d7.b) o0).l();
        o1 = ((api.e7.LazyJavaClassMemberScope) self).z0();
        api.Y6.a.a(o0, arg2, o1, arg1);
        return;
    }

    /** H(Lh7/r;Ljava/util/List;LI7/G;Ljava/util/List;)Le7/j$a; */
    public static Object H(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0;
        o0 = "method";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "methodTypeParameters";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "returnType";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "valueParameters";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = ((api.e7.LazyJavaScope) self).w();
        o0 = ((api.d7.g) o0).a();
        o1 = ((api.d7.b) o0).s();
        o3 = ((api.e7.LazyJavaClassMemberScope) self).z0();
        i5 = 0;
        o5 = null;
        o2 = arg1;
        o4 = arg3;
        o6 = arg4;
        o7 = arg2;
        arg1 = ((api.b7.SignaturePropagator) o1).b(o2, o3, o4, o5, o6, o7);
        arg2 = "resolvePropagatedSignature(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        arg2 = api.e7.LazyJavaScope$a.$allocate();
        o1 = ((api.b7.SignaturePropagator$b) arg1).d();
        arg3 = "getReturnType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, arg3);
        o2 = ((api.b7.SignaturePropagator$b) arg1).c();
        o3 = ((api.b7.SignaturePropagator$b) arg1).f();
        arg3 = "getValueParameters(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o3, arg3);
        o4 = ((api.b7.SignaturePropagator$b) arg1).e();
        arg3 = "getTypeParameters(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o4, arg3);
        i5 = ((api.b7.SignaturePropagator$b) arg1).g();
        o6 = ((api.b7.SignaturePropagator$b) arg1).b();
        arg1 = "getErrors(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o6, arg1);
        o0 = arg2;
        ((api.e7.LazyJavaScope$a) o0).$init(o1, o2, o3, o4, i5, o6);
        return arg2;
    }

    /** H0(Lh7/k;)Lc7/b; */
    public static Object H0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o1 = ((api.e7.LazyJavaScope) self).w();
                    o1 = api.d7.LazyJavaAnnotations$e.a(o1, arg1);
                    o2 = ((api.e7.LazyJavaScope) self).w();
                    o2 = ((api.d7.g) o2).a();
                    o2 = ((api.d7.b) o2).t();
                    o2 = ((api.g7.JavaSourceElementFactory$b) o2).a(arg1);
                    i3 = 0;
                    o3 = null;
                    o1 = api.c7.JavaClassConstructorDescriptor.q1(o0, o1, i3, o2);
                    o2 = "createJavaConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = ((api.e7.LazyJavaScope) self).w();
                    o4 = ((api.R6.ClassDescriptor) o0).t();
                    i4 = ((api.java.util.List) o4).size();
                    o2 = api.d7.a.e(o2, o1, arg1, i4);
                    o4 = ((api.h7.k) arg1).i();
                    o4 = ((api.e7.LazyJavaScope) self).K(o2, o1, o4);
                    o5 = ((api.R6.ClassDescriptor) o0).t();
                    o6 = "getDeclaredTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o6 = ((api.h7.z) arg1).getTypeParameters();
                    o7 = api.java.util.ArrayList.$allocate();
                    i8 = 10;
                    i8 = api.n6.q.x(o6, i8);
                    ((api.java.util.ArrayList) o7).$init(i8);
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 1:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 3; continue; }
                case 2:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.h7.y.class);
                    o9 = ((api.d7.g) o2).f();
                    o8 = ((api.d7.k) o9).a(o8);
                    api.kotlin.jvm.internal.Intrinsics.c(o8);
                    ((api.java.util.Collection) o7).add(o8);
                    block = 1; continue;
                case 3:
                    o5 = api.n6.q.H0(o5, o7);
                    o6 = ((api.e7.LazyJavaScope$b) o4).a();
                    o7 = ((api.h7.s) arg1).getVisibility();
                    o7 = api.a7.J.d(o7);
                    ((api.U6.ClassConstructorDescriptorImpl) o1).o1(o6, o7, o5);
                    ((api.c7.JavaClassConstructorDescriptor) o1).V0(i3);
                    i3 = ((api.e7.LazyJavaScope$b) o4).b();
                    ((api.c7.JavaClassConstructorDescriptor) o1).W0(i3);
                    o0 = ((api.R6.ClassDescriptor) o0).r();
                    ((api.U6.FunctionDescriptorImpl) o1).d1(o0);
                    o0 = ((api.d7.g) o2).a();
                    o0 = ((api.d7.b) o0).h();
                    ((api.b7.JavaResolverCache) o0).a(arg1, o1);
                    return o1;
            }
        }
    }

    /** I0(Lh7/w;)Lc7/e; */
    public static Object I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i15 = 0;
        o0 = arg1;
        o1 = ((api.e7.LazyJavaScope) self).w();
        o1 = api.d7.LazyJavaAnnotations$e.a(o1, o0);
        o2 = ((api.e7.LazyJavaClassMemberScope) self).z0();
        o3 = ((api.h7.t) arg1).getName();
        o4 = ((api.e7.LazyJavaScope) self).w();
        o4 = ((api.d7.g) o4).a();
        o4 = ((api.d7.b) o4).t();
        o4 = ((api.g7.JavaSourceElementFactory$b) o4).a(o0);
        i5 = 1;
        o1 = api.c7.JavaMethodDescriptor.m1(o2, o1, o3, o4, i5);
        o2 = "createJavaMethod(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o6 = api.I7.TypeUsage.COMMON;
        i10 = 6;
        i11 = 0;
        o11 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        o2 = api.f7.JavaTypeAttributes$b.b(o6, i7, i8, o9, i10, o11);
        o3 = ((api.e7.LazyJavaScope) self).w();
        o3 = ((api.d7.g) o3).g();
        o4 = ((api.h7.w) arg1).getType();
        o12 = ((api.f7.JavaTypeResolver$d) o3).o(o4, o2);
        o8 = ((api.e7.LazyJavaClassMemberScope) self).z();
        o9 = api.n6.q.m();
        o10 = api.n6.q.m();
        o11 = api.n6.q.m();
        o2 = api.R6.Modality.Companion;
        i3 = 0;
        o3 = null;
        o13 = ((api.R6.Modality$a) o2).a(i3, i3, i5);
        o14 = api.R6.DescriptorVisibilities.e;
        i15 = 0;
        o15 = null;
        i7 = 0;
        o7 = null;
        o6 = o1;
        ((api.c7.JavaMethodDescriptor) o6).l1(o7, o8, o9, o10, o11, o12, o13, o14, o15);
        ((api.c7.JavaMethodDescriptor) o1).p1(i3, i3);
        o2 = ((api.e7.LazyJavaScope) self).w();
        o2 = ((api.d7.g) o2).a();
        o2 = ((api.d7.b) o2).h();
        ((api.b7.JavaResolverCache) o2).c(o0, o1);
        return o1;
    }

    /** J0(Lq7/f;)Ljava/util/Collection; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaScope) self).y();
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.e7.DeclaredMemberIndex$b.class);
                    arg1 = ((api.e7.DeclaredMemberIndex$b) o0).a(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.h7.r.class);
                    o1 = ((api.e7.LazyJavaScope) self).I(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** K0(Lq7/f;)Ljava/util/Collection; */
    public static Object K0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).y0(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    i3 = api.a7.H.a(o2);
                    if (i3 != 0) { block = 1; continue; }
                case 3:
                    o2 = api.a7.f.k(o2);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** L0(LR6/a0;)Z */
    public static int L0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.f.o;
                    o1 = ((api.R6.Named) arg1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i0 = ((api.a7.f) o0).l(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.R6.Named) arg1).getName();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).y0(o0);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.SimpleFunctionDescriptor.class);
                    o3 = api.a7.f.k(o3);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 6:
                    i0 = ((api.java.util.Collection) o2).isEmpty();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.FunctionDescriptor.class);
                    i2 = ((api.e7.LazyJavaClassMemberScope) self).B0(arg1, o2);
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    i1 = 1;
                case 12:
                    return i1;
            }
        }
    }

    /** V(Ljava/util/List;LR6/l;ILh7/r;LI7/G;LI7/G;)V */
    public static void V(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S6.Annotations$g.b;
                    o5 = ((api.S6.Annotations$a$g$a) o0).b();
                    o6 = ((api.h7.t) arg4).getName();
                    o7 = api.I7.TypeUtils.n(arg5);
                    o0 = "makeNotNullable(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o0);
                    i8 = ((api.h7.r) arg4).L();
                    if (arg6 == null) { block = 3; continue; }
                case 1:
                    o0 = api.I7.TypeUtils.n(arg6);
                case 2:
                    o11 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).t();
                    o1 = arg4;
                    o12 = ((api.g7.JavaSourceElementFactory$b) o0).a(o1);
                    o0 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    i3 = 0;
                    o3 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o1 = o0;
                    o2 = arg2;
                    i4 = arg3;
                    ((api.U6.ValueParameterDescriptorImpl) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
                    o1 = arg1;
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }

    /** W(Ljava/util/Collection;Lq7/f;Ljava/util/Collection;Z)V */
    public static void W(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o4 = ((api.d7.b) o0).c();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).k();
                    o5 = ((api.J7.NewKotlinTypeChecker$l) o0).a();
                    o0 = arg2;
                    o1 = arg3;
                    o2 = arg1;
                    arg2 = api.b7.DescriptorResolverUtils.d(o0, o1, o2, o3, o4, o5);
                    arg3 = "resolveOverridesForNonStaticMembers(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.util.Collection) arg1).addAll(arg2);
                    block = 9; continue;
                case 2:
                    arg3 = api.n6.q.H0(arg1, arg2);
                    oA4 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(arg2, i0);
                    ((api.java.util.ArrayList) oA4).$init(i0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    o1 = api.a7.H.e(o0);
                    o1 = bridge.Runtime.cast(o1, api.R6.SimpleFunctionDescriptor.class);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    block = 7; continue;
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).g0(o0, o1, arg3);
                case 7:
                    ((api.java.util.Collection) oA4).add(o0);
                    block = 3; continue;
                case 8:
                    ((api.java.util.Collection) arg1).addAll(oA4);
                case 9:
                    return;
            }
        }
    }

    /** X(Lq7/f;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V */
    public static void X(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.util.Collection) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).E0(o0, arg5, arg1, arg2);
                    api.S7.a.a(arg4, o1);
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).D0(o0, arg5, arg2);
                    api.S7.a.a(arg4, o1);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).F0(o0, arg5);
                    api.S7.a.a(arg4, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** Y(Ljava/util/Set;Ljava/util/Collection;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V */
    public static void Y(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.PropertyDescriptor.class);
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).i0(o0, arg4);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) arg2).add(o1);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    ((api.java.util.Set) arg3).add(o0);
                case 5:
                    return;
            }
        }
    }

    /** Z(Lq7/f;Ljava/util/Collection;)V */
    public static void Z(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaScope) self).y();
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.e7.DeclaredMemberIndex$b.class);
                    arg1 = ((api.e7.DeclaredMemberIndex$b) o0).a(arg1);
                    arg1 = api.n6.q.N0(arg1);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.h7.r.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.R6.Modality.FINAL;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    arg1 = api.e7.LazyJavaClassMemberScope.k0(o0, o1, o2, o3, i4, o5);
                    ((api.java.util.Collection) arg2).add(arg1);
                    return;
            }
        }
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.e7.LazyJavaClassMemberScope) self).G0(arg1, arg2);
        arg1 = ((api.e7.LazyJavaScope) self).$parent$a(arg1, arg2);
        return arg1;
    }

    /** a0(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/LinkedHashSet; */
    public static Object a0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o0 = ((api.R6.ClassifierDescriptor) o0).h();
                    o0 = ((api.I7.TypeConstructor) o0).o();
                    o1 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    o2 = ((api.I7.KotlinType$G) o2).o();
                    o2 = ((api.B7.MemberScope$h) o2).b();
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.e7.LazyJavaScope) self).y();
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.e7.DeclaredMemberIndex$b.class);
                    o0 = ((api.e7.DeclaredMemberIndex$b) o0).b();
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    o0 = ((api.e7.LazyJavaScope) self).y();
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.e7.DeclaredMemberIndex$b.class);
                    o0 = ((api.e7.DeclaredMemberIndex$b) o0).e();
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).l(arg1, arg2);
                    ((api.java.util.AbstractCollection) o1).addAll(arg1);
                    arg1 = ((api.e7.LazyJavaScope) self).w();
                    arg2 = ((api.e7.LazyJavaScope) self).w();
                    arg2 = ((api.d7.g) arg2).a();
                    arg2 = ((api.d7.b) arg2).w();
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    arg1 = ((api.z7.SyntheticJavaPartsProvider$f) arg2).d(arg1, o0);
                    ((api.java.util.AbstractCollection) o1).addAll(arg1);
                    return o1;
            }
        }
    }

    /** b0()Le7/a; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.e7.DeclaredMemberIndex$a.$allocate();
        o1 = ((api.e7.LazyJavaClassMemberScope) self).o;
        o2 = api.e7.LazyJavaClassMemberScope$a.e;
        ((api.e7.DeclaredMemberIndex$a) o0).$init(o1, o2);
        return o0;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.e7.LazyJavaClassMemberScope) self).G0(arg1, arg2);
        arg1 = ((api.e7.LazyJavaScope) self).$parent$c(arg1, arg2);
        return arg1;
    }

    /** c0()Ljava/util/Collection; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e7.LazyJavaClassMemberScope) self).p;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o0 = ((api.R6.ClassifierDescriptor) o0).h();
                    o0 = ((api.I7.TypeConstructor) o0).o();
                    o1 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
                case 2:
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).k();
                    o0 = ((api.J7.NewKotlinTypeChecker$l) o0).d();
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o0 = ((api.J7.KotlinTypeRefiner$g) o0).g(o1);
                    return o0;
            }
        }
    }

    /** d0(LU6/f;)Ljava/util/List; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    o0 = ((api.h7.g) o0).M();
                    o8 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o8).$init(i1);
                    o2 = api.I7.TypeUsage.COMMON;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o9 = api.f7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h7.r.class);
                    o4 = ((api.h7.t) o4).getName();
                    o5 = api.a7.JvmAnnotationNames$B.c;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 1; continue;
                case 4:
                    ((api.java.util.ArrayList) o2).add(o3);
                    block = 1; continue;
                case 5:
                    o0 = api.m6.Tuples$n.$allocate();
                    ((api.m6.Tuples$n) o0).$init(o1, o2);
                    o1 = ((api.m6.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    ((api.java.util.List) o1).size();
                    o1 = api.n6.q.o0(o1);
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.h7.r.class);
                    i11 = 1;
                    if (o10 == null) { block = 10; continue; }
                case 6:
                    o1 = ((api.h7.r) o10).getReturnType();
                    i2 = (o1 instanceof api.h7.f ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.m6.Tuples$n.$allocate();
                    o3 = ((api.e7.LazyJavaScope) self).w();
                    o3 = ((api.d7.g) o3).g();
                    o1 = bridge.Runtime.cast(o1, api.h7.f.class);
                    o3 = ((api.f7.JavaTypeResolver$d) o3).k(o1, o9, i11);
                    o4 = ((api.e7.LazyJavaScope) self).w();
                    o4 = ((api.d7.g) o4).g();
                    o1 = ((api.h7.f) o1).q();
                    o1 = ((api.f7.JavaTypeResolver$d) o4).o(o1, o9);
                    ((api.m6.Tuples$n) o2).$init(o3, o1);
                    block = 9; continue;
                case 8:
                    o2 = api.m6.Tuples$n.$allocate();
                    o3 = ((api.e7.LazyJavaScope) self).w();
                    o3 = ((api.d7.g) o3).g();
                    o1 = ((api.f7.JavaTypeResolver$d) o3).o(o1, o9);
                    i3 = 0;
                    o3 = null;
                    ((api.m6.Tuples$n) o2).$init(o1, o3);
                case 9:
                    o1 = ((api.m6.Tuples$n) o2).a();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.I7.KotlinType$G.class);
                    o1 = ((api.m6.Tuples$n) o2).b();
                    o7 = o1;
                    o7 = bridge.Runtime.cast(o7, api.I7.KotlinType$G.class);
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = o8;
                    o3 = arg1;
                    o5 = o10;
                    ((api.e7.LazyJavaClassMemberScope) o1).V(o2, o3, i4, o5, o6, o7);
                case 10:
                    i1 = 0;
                    o1 = null;
                    if (o10 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i11 = i1;
                case 13:
                    o0 = ((api.java.util.List) o0).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    i10 = i1 + 1;
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.h7.r.class);
                    o2 = ((api.e7.LazyJavaScope) self).w();
                    o2 = ((api.d7.g) o2).g();
                    o3 = ((api.h7.r) o5).getReturnType();
                    o6 = ((api.f7.JavaTypeResolver$d) o2).o(o3, o9);
                    i4 = i1 + i11;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    o2 = o8;
                    o3 = arg1;
                    ((api.e7.LazyJavaClassMemberScope) o1).V(o2, o3, i4, o5, o6, o7);
                    i1 = i10;
                    block = 14; continue;
                case 16:
                    return o8;
            }
        }
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.e7.LazyJavaClassMemberScope) self).G0(arg1, arg2);
                    arg2 = ((api.e7.LazyJavaScope) self).B();
                    arg2 = bridge.Runtime.cast(arg2, api.e7.LazyJavaClassMemberScope.class);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.e7.LazyJavaClassMemberScope) arg2).u;
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.R6.ClassDescriptor.class);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = ((api.e7.LazyJavaClassMemberScope) self).u;
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.R6.ClassifierDescriptor.class);
                case 5:
                    return arg2;
            }
        }
    }

    /** e0()LR6/d; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    i0 = ((api.h7.g) o0).t();
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    i1 = ((api.h7.g) o1).H();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    i1 = ((api.h7.g) o1).w();
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o2 = api.S6.Annotations$g.b;
                    o2 = ((api.S6.Annotations$a$g$a) o2).b();
                    o3 = ((api.e7.LazyJavaScope) self).w();
                    o3 = ((api.d7.g) o3).a();
                    o3 = ((api.d7.b) o3).t();
                    o4 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    o3 = ((api.g7.JavaSourceElementFactory$b) o3).a(o4);
                    i4 = 1;
                    o2 = api.c7.JavaClassConstructorDescriptor.q1(o1, o2, i4, o3);
                    o3 = "createJavaConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).d0(o2);
                    block = 7; continue;
                case 6:
                    o0 = api.java.util.Collections.emptyList();
                case 7:
                    i3 = 0;
                    o3 = null;
                    ((api.c7.JavaClassConstructorDescriptor) o2).W0(i3);
                    o3 = ((api.e7.LazyJavaClassMemberScope) self).w0(o1);
                    ((api.U6.ClassConstructorDescriptorImpl) o2).n1(o0, o3);
                    ((api.c7.JavaClassConstructorDescriptor) o2).V0(i4);
                    o0 = ((api.R6.ClassDescriptor) o1).r();
                    ((api.U6.FunctionDescriptorImpl) o2).d1(o0);
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).h();
                    o1 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    ((api.b7.JavaResolverCache) o0).a(o1, o2);
                    return o2;
            }
        }
    }

    /** f0()LR6/d; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
        o1 = api.S6.Annotations$g.b;
        o1 = ((api.S6.Annotations$a$g$a) o1).b();
        o2 = ((api.e7.LazyJavaScope) self).w();
        o2 = ((api.d7.g) o2).a();
        o2 = ((api.d7.b) o2).t();
        o3 = ((api.e7.LazyJavaClassMemberScope) self).o;
        o2 = ((api.g7.JavaSourceElementFactory$b) o2).a(o3);
        i3 = 1;
        o1 = api.c7.JavaClassConstructorDescriptor.q1(o0, o1, i3, o2);
        o2 = "createJavaConstructor(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = ((api.e7.LazyJavaClassMemberScope) self).l0(o1);
        i3 = 0;
        o3 = null;
        ((api.c7.JavaClassConstructorDescriptor) o1).W0(i3);
        o4 = ((api.e7.LazyJavaClassMemberScope) self).w0(o0);
        ((api.U6.ClassConstructorDescriptorImpl) o1).n1(o2, o4);
        ((api.c7.JavaClassConstructorDescriptor) o1).V0(i3);
        o0 = ((api.R6.ClassDescriptor) o0).r();
        ((api.U6.FunctionDescriptorImpl) o1).d1(o0);
        return o1;
    }

    /** g0(LR6/a0;LR6/a;Ljava/util/Collection;)LR6/a0; */
    public static Object g0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg3).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    o1 = ((api.R6.FunctionDescriptor) o0).a0();
                    if (o1 != null) { block = 4; continue; }
                case 7:
                    i0 = ((api.e7.LazyJavaClassMemberScope) self).p0(o0, arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 8:
                    arg1 = ((api.R6.SimpleFunctionDescriptor) arg1).s();
                    arg1 = ((api.R6.FunctionDescriptor$a) arg1).p();
                    arg1 = ((api.R6.FunctionDescriptor$a) arg1).build();
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.SimpleFunctionDescriptor.class);
                case 9:
                    return arg1;
            }
        }
    }

    /** h0(LR6/y;Lkotlin/jvm/functions/Function1;)LR6/a0; */
    public static Object h0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.Named) arg1).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    i2 = ((api.e7.LazyJavaClassMemberScope) self).B0(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    arg2 = ((api.R6.SimpleFunctionDescriptor) o0).s();
                    o1 = ((api.R6.CallableDescriptor) arg1).i();
                    o2 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.R6.ValueParameterDescriptor.class);
                    o4 = ((api.R6.ValueDescriptor) o4).getType();
                    ((api.java.util.Collection) o3).add(o4);
                    block = 7; continue;
                case 9:
                    o0 = ((api.R6.CallableDescriptor) o0).i();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    arg1 = api.c7.h.a(o3, o0, arg1);
                    ((api.R6.FunctionDescriptor$a) arg2).d(arg1);
                    ((api.R6.FunctionDescriptor$a) arg2).t();
                    ((api.R6.FunctionDescriptor$a) arg2).h();
                    arg1 = api.c7.JavaMethodDescriptor.O;
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.R6.FunctionDescriptor$a) arg2).b(arg1, o0);
                    arg1 = ((api.R6.FunctionDescriptor$a) arg2).build();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.R6.SimpleFunctionDescriptor.class);
                case 10:
                    return o1;
            }
        }
    }

    /** i0(LR6/V;Lkotlin/jvm/functions/Function1;)Lc7/f; */
    public static Object i0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e7.LazyJavaClassMemberScope) self).o0(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).u0(arg1, arg2);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    i2 = ((api.R6.VariableDescriptor) arg1).f0();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.e7.LazyJavaClassMemberScope) self).v0(arg1, arg2);
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    block = 5; continue;
                case 4:
                    arg2 = o1;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    ((api.R6.MemberDescriptor) arg2).k();
                    ((api.R6.MemberDescriptor) o0).k();
                case 7:
                    o10 = api.c7.JavaForKotlinOverridePropertyDescriptor.$allocate();
                    o2 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    ((api.c7.JavaForKotlinOverridePropertyDescriptor) o10).$init(o2, o0, arg2, arg1);
                    o3 = ((api.R6.CallableDescriptor) o0).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o4 = api.n6.q.m();
                    o5 = ((api.e7.LazyJavaClassMemberScope) self).z();
                    i6 = 0;
                    o6 = null;
                    o7 = api.n6.q.m();
                    o2 = o10;
                    ((api.U6.PropertyDescriptorImpl) o2).Y0(o3, o4, o5, o6, o7);
                    o3 = ((api.S6.Annotations$a) o0).getAnnotations();
                    i6 = 0;
                    o6 = null;
                    o7 = ((api.R6.DeclarationDescriptorWithSource) o0).getSource();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.u7.DescriptorFactory.k(o2, o3, i4, i5, i6, o7);
                    ((api.U6.PropertyAccessorDescriptorImpl) arg1).K0(o0);
                    o0 = ((api.U6.VariableDescriptorImpl) o10).getType();
                    ((api.U6.PropertyGetterDescriptorImpl) arg1).N0(o0);
                    o0 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    if (arg2 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.R6.CallableDescriptor) arg2).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.n6.q.o0(o0);
                    o0 = bridge.Runtime.cast(o0, api.R6.ValueParameterDescriptor.class);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o3 = ((api.S6.Annotations$a) arg2).getAnnotations();
                    o4 = ((api.S6.Annotations$a) o0).getAnnotations();
                    o8 = ((api.R6.MemberDescriptor) arg2).getVisibility();
                    o9 = ((api.R6.DeclarationDescriptorWithSource) arg2).getSource();
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = o10;
                    o1 = api.u7.DescriptorFactory.m(o2, o3, o4, i5, i6, i7, o8, o9);
                    ((api.U6.PropertyAccessorDescriptorImpl) o1).K0(arg2);
                    block = 11; continue;
                case 10:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No parameter found for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.AssertionError) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    ((api.U6.PropertyDescriptorImpl) o10).R0(arg1, o1);
                    return o10;
            }
        }
    }

    /** j0(Lh7/r;LI7/G;LR6/E;)Lc7/f; */
    public static Object j0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i11 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = arg1;
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o8 = api.d7.LazyJavaAnnotations$e.a(o0, o6);
                    o7 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o0 = ((api.h7.s) arg1).getVisibility();
                    o10 = api.a7.J.d(o0);
                    o12 = ((api.h7.t) arg1).getName();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).t();
                    o13 = ((api.g7.JavaSourceElementFactory$b) o0).a(o6);
                    i14 = 0;
                    o14 = null;
                    i11 = 0;
                    o11 = null;
                    o9 = arg3;
                    o7 = api.c7.JavaPropertyDescriptor.c1(o7, o8, o9, o10, i11, o12, o13, i14);
                    o0 = "create(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o0);
                    o0 = api.S6.Annotations$g.b;
                    o0 = ((api.S6.Annotations$a$g$a) o0).b();
                    o8 = api.u7.DescriptorFactory.d(o7, o0);
                    o0 = "createDefaultGetter(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.U6.PropertyDescriptorImpl) o7).R0(o8, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = o7;
                    o2 = arg1;
                    o0 = api.d7.a.f(o0, o1, o2, i3, i4, o5);
                    o9 = self;
                    o0 = ((api.e7.LazyJavaScope) self).q(o6, o0);
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o9 = self;
                    o6 = arg2;
                case 3:
                    o2 = api.n6.q.m();
                    o3 = ((api.e7.LazyJavaClassMemberScope) self).z();
                    i4 = 0;
                    o4 = null;
                    o5 = api.n6.q.m();
                    o0 = o7;
                    o1 = o6;
                    ((api.U6.PropertyDescriptorImpl) o0).Y0(o1, o2, o3, o4, o5);
                    ((api.U6.PropertyGetterDescriptorImpl) o8).N0(o6);
                    return o7;
            }
        }
    }

    /** l(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = ((api.e7.LazyJavaClassMemberScope) self).r;
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
        arg2 = ((api.e7.LazyJavaClassMemberScope) self).t;
        arg2 = ((api.B6.Functions$a) arg2).invoke();
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        arg2 = ((api.java.util.Map) arg2).keySet();
        arg1 = api.n6.V.l(arg1, arg2);
        return arg1;
    }

    /** l0(LU6/f;)Ljava/util/List; */
    public static Object l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.e7.LazyJavaClassMemberScope) o0).o;
                    o1 = ((api.h7.g) o1).n();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Collection) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o4 = api.I7.TypeUsage.COMMON;
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = api.f7.JavaTypeAttributes$b.b(o4, i5, i6, o7, i8, o9);
                    o1 = ((api.java.util.Collection) o1).iterator();
                    i4 = 0;
                    o4 = null;
                case 1:
                    i8 = i4;
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 2:
                    i4 = i8 + 1;
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.h7.w.class);
                    o6 = ((api.e7.LazyJavaScope) self).w();
                    o6 = ((api.d7.g) o6).g();
                    o7 = ((api.h7.w) o5).getType();
                    o11 = ((api.f7.JavaTypeResolver$d) o6).o(o7, o3);
                    i6 = ((api.h7.w) o5).h();
                    if (i6 == 0) { block = 5; continue; }
                case 3:
                    o6 = ((api.e7.LazyJavaScope) self).w();
                    o6 = ((api.d7.g) o6).a();
                    o6 = ((api.d7.b) o6).m();
                    o6 = ((api.R6.ModuleDescriptor) o6).n();
                    o6 = ((api.O6.KotlinBuiltIns) o6).k(o11);
                case 4:
                    o15 = o6;
                    block = 6; continue;
                case 5:
                    i6 = 0;
                    o6 = null;
                    block = 4; continue;
                case 6:
                    o14 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    o6 = api.S6.Annotations$g.b;
                    o9 = ((api.S6.Annotations$a$g$a) o6).b();
                    o10 = ((api.h7.t) o5).getName();
                    o6 = ((api.e7.LazyJavaScope) self).w();
                    o6 = ((api.d7.g) o6).a();
                    o6 = ((api.d7.b) o6).t();
                    o16 = ((api.g7.JavaSourceElementFactory$b) o6).a(o5);
                    i7 = 0;
                    o7 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i17 = 0;
                    o17 = null;
                    o5 = o14;
                    o6 = arg1;
                    o18 = o14;
                    i14 = i17;
                    ((api.U6.ValueParameterDescriptorImpl) o5).$init(o6, o7, i8, o9, o10, o11, i12, i13, i14, o15, o16);
                    o5 = o18;
                    ((api.java.util.ArrayList) o2).add(o5);
                    block = 1; continue;
                case 7:
                    return o2;
            }
        }
    }

    /** m0(LR6/a0;Lq7/f;)LR6/a0; */
    public static Object m0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R6.SimpleFunctionDescriptor) arg1).s();
        ((api.R6.FunctionDescriptor$a) arg1).q(arg2);
        ((api.R6.FunctionDescriptor$a) arg1).t();
        ((api.R6.FunctionDescriptor$a) arg1).h();
        arg1 = ((api.R6.FunctionDescriptor$a) arg1).build();
        api.kotlin.jvm.internal.Intrinsics.c(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.R6.SimpleFunctionDescriptor.class);
        return arg1;
    }

    /** n(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaClassMemberScope) self).a0(arg1, arg2);
        return arg1;
    }

    /** n0(LR6/a0;)LR6/a0; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.CallableDescriptor) arg1).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.n6.q.z0(o0);
                    o0 = bridge.Runtime.cast(o0, api.R6.ValueParameterDescriptor.class);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 18; continue; }
                case 1:
                    o3 = ((api.R6.ValueDescriptor) o0).getType();
                    o3 = ((api.I7.KotlinType$G) o3).J0();
                    o3 = ((api.I7.TypeConstructor) o3).q();
                    if (o3 == null) { block = 8; continue; }
                case 2:
                    o3 = api.y7.DescriptorUtils.m(o3);
                    if (o3 == null) { block = 8; continue; }
                case 3:
                    i4 = ((api.q7.FqNameUnsafe) o3).f();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o3 = ((api.q7.FqNameUnsafe) o3).l();
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o4 = api.O6.StandardNames.t;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    block = 18; continue;
                case 14:
                    o2 = ((api.R6.SimpleFunctionDescriptor) arg1).s();
                    arg1 = ((api.R6.CallableDescriptor) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    i1 = 1;
                    arg1 = api.n6.q.e0(arg1, i1);
                    arg1 = ((api.R6.FunctionDescriptor$a) o2).d(arg1);
                    o0 = ((api.R6.ValueDescriptor) o0).getType();
                    o0 = ((api.I7.KotlinType$G) o0).H0();
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.java.util.List) o0).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.I7.TypeProjection.class);
                    o0 = ((api.I7.TypeProjection) o0).getType();
                    arg1 = ((api.R6.FunctionDescriptor$a) arg1).i(o0);
                    arg1 = ((api.R6.FunctionDescriptor$a) arg1).build();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.SimpleFunctionDescriptor.class);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.U6.SimpleFunctionDescriptorImpl.class);
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.U6.FunctionDescriptorImpl) o0).e1(i1);
                case 17:
                    return arg1;
                case 18:
                    return o2;
            }
        }
    }

    /** o(Ljava/util/Collection;Lq7/f;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    i0 = ((api.h7.g) o0).v();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.e7.LazyJavaScope) self).y();
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.e7.DeclaredMemberIndex$b.class);
                    o0 = ((api.e7.DeclaredMemberIndex$b) o0).d(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.SimpleFunctionDescriptor.class);
                    o1 = ((api.R6.CallableDescriptor) o1).i();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.e7.LazyJavaScope) self).y();
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.e7.DeclaredMemberIndex$b.class);
                    o0 = ((api.e7.DeclaredMemberIndex$b) o0).d(arg2);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).I0(o0);
                    ((api.java.util.Collection) arg1).add(o0);
                case 9:
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o1 = ((api.e7.LazyJavaScope) self).w();
                    o1 = ((api.d7.g) o1).a();
                    o1 = ((api.d7.b) o1).w();
                    o2 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    ((api.z7.SyntheticJavaPartsProvider$f) o1).c(o0, o2, arg2, arg1);
                    return;
            }
        }
    }

    /** o0(LR6/V;Lkotlin/jvm/functions/Function1;)Z */
    public static int o0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e7.JavaDescriptorUtil.a(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).u0(arg1, arg2);
                    arg2 = ((api.e7.LazyJavaClassMemberScope) self).v0(arg1, arg2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    iA1 = ((api.R6.VariableDescriptor) arg1).f0();
                    i2 = 1;
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    if (arg2 == null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.R6.MemberDescriptor) arg2).k();
                    arg2 = ((api.R6.MemberDescriptor) o0).k();
                    if (arg1 != arg2) { block = 9; continue; }
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
            }
        }
    }

    /** p()Le7/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassMemberScope) self).b0();
        return o0;
    }

    /** p0(LR6/a;LR6/a;)Z */
    public static int p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u7.OverridingUtil.f;
                    i1 = 1;
                    o0 = ((api.u7.OverridingUtil) o0).F(arg2, arg1, i1);
                    o0 = ((api.u7.OverridingUtil$i) o0).c();
                    o2 = "getResult(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o2 = api.u7.OverridingUtil$i$a.OVERRIDABLE;
                    if (o0 != o2) { block = 3; continue; }
                case 1:
                    o0 = api.a7.JavaIncompatibilityRulesOverridabilityCondition.a;
                    iA1 = ((api.a7.JavaIncompatibilityRulesOverridabilityCondition$a) o0).a(arg2, arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** q0(LR6/a0;)Z */
    public static int q0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.SpecialGenericSignatures.a;
                    o1 = ((api.R6.Named) arg1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.a7.SpecialGenericSignatures$a) o0).b(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.e7.LazyJavaClassMemberScope) self).y0(o0);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.R6.SimpleFunctionDescriptor.class);
                    i5 = api.a7.H.a(o5);
                    if (i5 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 3; continue;
                case 6:
                    i2 = ((api.java.util.List) o3).isEmpty();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).m0(arg1, o0);
                    i0 = ((api.java.util.Collection) o3).isEmpty();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o0 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    i2 = ((api.e7.LazyJavaClassMemberScope) self).r0(o2, arg1);
                    if (i2 == 0) { block = 11; continue; }
                case 13:
                    i1 = 1;
                case 14:
                    return i1;
            }
        }
    }

    /** r(Ljava/util/Collection;Lq7/f;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o6 = ((api.e7.LazyJavaClassMemberScope) self).y0(arg2);
                    o0 = api.a7.SpecialGenericSignatures.a;
                    i0 = ((api.a7.SpecialGenericSignatures$a) o0).k(arg2);
                    if (i0 != 0) { block = 14; continue; }
                case 1:
                    o0 = api.a7.f.o;
                    i0 = ((api.a7.f) o0).l(arg2);
                    if (i0 != 0) { block = 14; continue; }
                case 2:
                    i0 = (o6 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.java.util.Collection) o6).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o0 = ((api.java.lang.Iterable) o6).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.FunctionDescriptor.class);
                    i1 = ((api.R6.FunctionDescriptor) o1).isSuspend();
                    if (i1 == 0) { block = 6; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o6).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.R6.SimpleFunctionDescriptor.class);
                    i3 = ((api.e7.LazyJavaClassMemberScope) self).C0(o3);
                    if (i3 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 10; continue;
                case 13:
                    i1 = 0;
                    o1 = null;
                    ((api.e7.LazyJavaClassMemberScope) self).W(arg1, arg2, o0, i1);
                    return;
                case 14:
                    o0 = api.S7.SmartSet.j;
                    o7 = ((api.S7.SmartSet$b) o0).a();
                    o2 = api.n6.q.m();
                    o3 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o4 = api.E7.ErrorReporter.a;
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).k();
                    o5 = ((api.J7.NewKotlinTypeChecker$l) o0).a();
                    o0 = arg2;
                    o1 = o6;
                    o8 = api.b7.DescriptorResolverUtils.d(o0, o1, o2, o3, o4, o5);
                    o0 = "resolveOverridesForNonStaticMembers(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o0);
                    o5 = api.e7.LazyJavaClassMemberScope$b.$allocate();
                    ((api.e7.LazyJavaClassMemberScope$b) o5).$init(self);
                    o0 = self;
                    o1 = arg2;
                    o2 = arg1;
                    o3 = o8;
                    o4 = arg1;
                    ((api.e7.LazyJavaClassMemberScope) o0).X(o1, o2, o3, o4, o5);
                    o5 = api.e7.LazyJavaClassMemberScope$c.$allocate();
                    ((api.e7.LazyJavaClassMemberScope$c) o5).$init(self);
                    o4 = o7;
                    ((api.e7.LazyJavaClassMemberScope) o0).X(o1, o2, o3, o4, o5);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o6).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.R6.SimpleFunctionDescriptor.class);
                    i3 = ((api.e7.LazyJavaClassMemberScope) self).C0(o3);
                    if (i3 == 0) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 15; continue;
                case 18:
                    o0 = api.n6.q.H0(o0, o7);
                    i1 = 1;
                    ((api.e7.LazyJavaClassMemberScope) self).W(arg1, arg2, o0, i1);
                    return;
            }
        }
    }

    /** r0(LR6/a0;LR6/y;)Z */
    public static int r0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.e.o;
                    i0 = ((api.a7.e) o0).k(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.R6.FunctionDescriptor) arg2).a();
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    iA1 = ((api.e7.LazyJavaClassMemberScope) self).p0(arg2, arg1);
                    return iA1;
            }
        }
    }

    /** s(Lq7/f;Ljava/util/Collection;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    i0 = ((api.h7.g) o0).t();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.e7.LazyJavaClassMemberScope) self).Z(arg1, arg2);
                case 2:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).A0(arg1);
                    i1 = ((api.java.util.Set) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = api.S7.SmartSet.j;
                    o2 = ((api.S7.SmartSet$b) o1).a();
                    o1 = ((api.S7.SmartSet$b) o1).a();
                    o3 = api.e7.LazyJavaClassMemberScope$d.$allocate();
                    ((api.e7.LazyJavaClassMemberScope$d) o3).$init(self);
                    ((api.e7.LazyJavaClassMemberScope) self).Y(o0, arg2, o2, o3);
                    o2 = api.n6.V.j(o0, o2);
                    o3 = api.e7.LazyJavaClassMemberScope$e.$allocate();
                    ((api.e7.LazyJavaClassMemberScope$e) o3).$init(self);
                    i4 = 0;
                    o4 = null;
                    ((api.e7.LazyJavaClassMemberScope) self).Y(o2, o1, o4, o3);
                    o6 = api.n6.V.l(o0, o1);
                    o8 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o9 = ((api.d7.b) o0).c();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).k();
                    o10 = ((api.J7.NewKotlinTypeChecker$l) o0).a();
                    o5 = arg1;
                    o7 = arg2;
                    arg1 = api.b7.DescriptorResolverUtils.d(o5, o6, o7, o8, o9, o10);
                    o0 = "resolveOverridesForNonStaticMembers(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    ((api.java.util.Collection) arg2).addAll(arg1);
                    return;
            }
        }
    }

    /** s0(LR6/a0;)Z */
    public static int s0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).n0(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.R6.Named) arg1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).y0(arg1);
                    i2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    i3 = ((api.R6.FunctionDescriptor) o2).isSuspend();
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    i2 = ((api.e7.LazyJavaClassMemberScope) self).p0(o0, o2);
                    if (i2 == 0) { block = 6; continue; }
                case 9:
                    i1 = 1;
                case 10:
                    return i1;
            }
        }
    }

    /** t(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).o;
                    iA1 = ((api.h7.g) arg1).t();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.e7.LazyJavaScope) self).b();
                    return arg1;
                case 2:
                    arg1 = api.java.util.LinkedHashSet.$allocate();
                    arg2 = ((api.e7.LazyJavaScope) self).y();
                    arg2 = ((api.B6.Functions$a) arg2).invoke();
                    arg2 = bridge.Runtime.cast(arg2, api.e7.DeclaredMemberIndex$b.class);
                    arg2 = ((api.e7.DeclaredMemberIndex$b) arg2).f();
                    ((api.java.util.LinkedHashSet) arg1).$init(arg2);
                    arg2 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    arg2 = ((api.R6.ClassifierDescriptor) arg2).h();
                    arg2 = ((api.I7.TypeConstructor) arg2).o();
                    o0 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    o0 = ((api.I7.KotlinType$G) o0).o();
                    o0 = ((api.B7.MemberScope$h) o0).d();
                    api.n6.q.C(arg1, o0);
                    block = 3; continue;
                case 5:
                    return arg1;
            }
        }
    }

    /** t0(LR6/V;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LR6/a0; */
    public static Object t0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.q7.Name.j(arg2);
                    o0 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 9; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.R6.SimpleFunctionDescriptor.class);
                    o1 = ((api.R6.CallableDescriptor) arg3).i();
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o1 = api.J7.KotlinTypeChecker.a;
                    o2 = ((api.R6.CallableDescriptor) arg3).getReturnType();
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    o3 = ((api.R6.ValueDescriptor) arg1).getType();
                    i1 = ((api.J7.KotlinTypeChecker) o1).c(o2, o3);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = arg3;
                case 8:
                    if (o0 == null) { block = 1; continue; }
                case 9:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Lazy Java member scope for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.e7.LazyJavaClassMemberScope) self).o;
        o1 = ((api.h7.g) o1).d();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u0(LR6/V;Lkotlin/jvm/functions/Function1;)LR6/a0; */
    public static Object u0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.PropertyDescriptor) arg1).getGetter();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.a7.H.d(o0);
                    o0 = bridge.Runtime.cast(o0, api.R6.PropertyGetterDescriptor.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.a7.ClassicBuiltinSpecialProperties.a;
                    o1 = ((api.a7.ClassicBuiltinSpecialProperties) o1).a(o0);
                case 5:
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    o2 = ((api.e7.LazyJavaClassMemberScope) self).z0();
                    i0 = api.a7.H.f(o2, o0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).t0(arg1, o1, arg2);
                    return arg1;
                case 8:
                    o0 = ((api.R6.Named) arg1).getName();
                    o0 = ((api.q7.Name) o0).e();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.a7.JvmAbi.b(o0);
                    arg1 = ((api.e7.LazyJavaClassMemberScope) self).t0(arg1, o0, arg2);
                    return arg1;
            }
        }
    }

    /** v0(LR6/V;Lkotlin/jvm/functions/Function1;)LR6/a0; */
    public static Object v0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.Named) arg1).getName();
                    o0 = ((api.q7.Name) o0).e();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.a7.JvmAbi.e(o0);
                    o0 = api.q7.Name.j(o0);
                    o1 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Iterable.class);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    o2 = ((api.R6.CallableDescriptor) o0).i();
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 1;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o2 = ((api.R6.CallableDescriptor) o0).getReturnType();
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    i2 = api.O6.KotlinBuiltIns.C0(o2);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    o2 = api.J7.KotlinTypeChecker.a;
                    o3 = ((api.R6.CallableDescriptor) o0).i();
                    o4 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o3 = api.n6.q.M0(o3);
                    o3 = bridge.Runtime.cast(o3, api.R6.ValueParameterDescriptor.class);
                    o3 = ((api.R6.ValueDescriptor) o3).getType();
                    o4 = ((api.R6.ValueDescriptor) arg1).getType();
                    i2 = ((api.J7.KotlinTypeChecker) o2).b(o3, o4);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o1 = o0;
                case 10:
                    if (o1 == null) { block = 1; continue; }
                case 11:
                    return o1;
            }
        }
    }

    /** w0(LR6/e;)LR6/u; */
    public static Object w0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.R6.ClassDescriptor) arg1).getVisibility();
                    o0 = "getVisibility(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = api.a7.JavaDescriptorVisibilities.b;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.a7.JavaDescriptorVisibilities.c;
                    o0 = "PROTECTED_AND_PACKAGE";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** x0()LH7/i; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassMemberScope) self).q;
        return o0;
    }

    /** y0(Lq7/f;)Ljava/util/Set; */
    public static Object y0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope) self).c0();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    o2 = ((api.I7.KotlinType$G) o2).o();
                    o3 = api.Z6.LookupLocation$d.WHEN_GET_SUPER_MEMBERS;
                    o2 = ((api.B7.MemberScope$h) o2).a(arg1, o3);
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** z()LR6/Y; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassMemberScope) self).z0();
        o0 = api.u7.DescriptorUtils.l(o0);
        return o0;
    }

    /** z0()LR6/e; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassMemberScope) self).n;
        return o0;
    }
}
