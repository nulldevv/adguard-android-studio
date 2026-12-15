package lowered.e7;

/** LazyJavaPackageScope.kt (e7.i) */
public final class LazyJavaPackageScope {
    /** Lh7/u; */
    public Object n;
    /** Le7/h; */
    public Object o;
    /** LH7/j; */
    public Object p;
    /** LH7/h; */
    public Object q;

    /** <init>(Ld7/g;Lh7/u;Le7/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jPackage";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "ownerDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.e7.LazyJavaStaticScope) self).$init(arg1);
        ((api.e7.LazyJavaPackageScope) self).n = arg2;
        ((api.e7.LazyJavaPackageScope) self).o = arg3;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaPackageScope$d.$allocate();
        ((api.e7.LazyJavaPackageScope$d) arg3).$init(arg1, self);
        arg2 = ((api.H7.StorageManager) arg2).d(arg3);
        ((api.e7.LazyJavaPackageScope) self).p = arg2;
        arg2 = ((api.d7.g) arg1).e();
        arg3 = api.e7.LazyJavaPackageScope$c.$allocate();
        ((api.e7.LazyJavaPackageScope$c) arg3).$init(self, arg1);
        arg1 = ((api.H7.StorageManager) arg2).i(arg3);
        ((api.e7.LazyJavaPackageScope) self).q = arg1;
        return;
    }

    /** M(Le7/i;)Lp7/e; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaPackageScope) arg1).R();
        return arg1;
    }

    /** N(Le7/i;Lj7/t;)Le7/i$b; */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaPackageScope) arg1).T(arg2);
        return arg1;
    }

    /** C()LR6/m; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageScope) self).S();
        return o0;
    }

    /** O(Lq7/f;Lh7/g;)LR6/e; */
    public static Object O(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q7.SpecialNames.a;
                    i0 = ((api.q7.SpecialNames) o0).a(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.e7.LazyJavaPackageScope) self).p;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    if (arg2 != null) { block = 6; continue; }
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.q7.Name) arg1).e();
                    i0 = ((api.java.util.Set) o0).contains(o2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.e7.LazyJavaPackageScope) self).q;
                    o1 = api.e7.LazyJavaPackageScope$a.$allocate();
                    ((api.e7.LazyJavaPackageScope$a) o1).$init(arg1, arg2);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    return arg1;
            }
        }
    }

    /** P(Lh7/g;)LR6/e; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "javaClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.h7.t) arg1).getName();
        arg1 = ((api.e7.LazyJavaPackageScope) self).O(o0, arg1);
        return arg1;
    }

    /** Q(Lq7/f;LZ6/b;)LR6/e; */
    public static Object Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        iA2 = 0;
        arg2 = null;
        arg1 = ((api.e7.LazyJavaPackageScope) self).O(arg1, arg2);
        return arg1;
    }

    /** R()Lp7/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaScope) self).w();
        o0 = ((api.d7.g) o0).a();
        o0 = ((api.d7.b) o0).b();
        o0 = ((api.j7.DeserializedDescriptorResolver) o0).d();
        o0 = ((api.E7.k) o0).g();
        o0 = api.S7.c.a(o0);
        return o0;
    }

    /** S()Le7/h; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageScope) self).o;
        return o0;
    }

    /** T(Lj7/t;)Le7/i$b; */
    public static Object T(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.e7.LazyJavaPackageScope$b$b.a;
                    block = 7; continue;
                case 2:
                    o0 = ((api.j7.KotlinJvmBinaryClass) arg1).b();
                    o0 = ((api.k7.KotlinClassHeader) o0).c();
                    o1 = api.k7.KotlinClassHeader$a.CLASS;
                    if (o0 != o1) { block = 6; continue; }
                case 3:
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).b();
                    arg1 = ((api.j7.DeserializedDescriptorResolver) o0).l(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = api.e7.LazyJavaPackageScope$b$a.$allocate();
                    ((api.e7.LazyJavaPackageScope$b$a) o0).$init(arg1);
                    arg1 = o0;
                    block = 7; continue;
                case 5:
                    arg1 = api.e7.LazyJavaPackageScope$b$b.a;
                    block = 7; continue;
                case 6:
                    arg1 = api.e7.LazyJavaPackageScope$b$c.a;
                case 7:
                    return arg1;
            }
        }
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = api.n6.q.m();
        return arg1;
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.e7.LazyJavaPackageScope) self).Q(arg1, arg2);
        return arg1;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.B7.MemberScope$d.c;
                    i1 = ((api.B7.MemberScope$a$d$a) o0).c();
                    i0 = ((api.B7.MemberScope$a$d$a) o0).e();
                    i0 = i0 | i1;
                    iA1 = ((api.B7.MemberScope$d) arg1).a(i0);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    block = 8; continue;
                case 2:
                    arg1 = ((api.e7.LazyJavaScope) self).v();
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.DeclarationDescriptor.class);
                    i3 = (o2 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassDescriptor.class);
                    o2 = ((api.R6.Named) o2).getName();
                    o3 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 7:
                    arg1 = o0;
                case 8:
                    return arg1;
            }
        }
    }

    /** l(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.B7.MemberScope$d.c;
                    i0 = ((api.B7.MemberScope$a$d$a) o0).e();
                    iA1 = ((api.B7.MemberScope$d) arg1).a(i0);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.V.d();
                    return arg1;
                case 2:
                    arg1 = ((api.e7.LazyJavaPackageScope) self).p;
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    arg2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) arg2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = api.q7.Name.j(o0);
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 4; continue;
                case 6:
                    return arg2;
                case 7:
                    arg1 = ((api.e7.LazyJavaPackageScope) self).n;
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    arg2 = api.S7.e.a();
                case 9:
                    arg1 = ((api.h7.u) arg1).s(arg2);
                    arg2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 11:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.h7.g.class);
                    o1 = ((api.h7.g) o0).I();
                    o2 = api.h7.D.SOURCE;
                    if (o1 != o2) { block = 13; continue; }
                case 12:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 13:
                    o0 = ((api.h7.t) o0).getName();
                case 14:
                    if (o0 == null) { block = 10; continue; }
                case 15:
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 10; continue;
                case 16:
                    return arg2;
            }
        }
    }

    /** n(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = api.n6.V.d();
        return arg1;
    }

    /** p()Le7/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.e7.DeclaredMemberIndex$a$b$a.a;
        return o0;
    }

    /** r(Ljava/util/Collection;Lq7/f;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        return;
    }

    /** t(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = api.n6.V.d();
        return arg1;
    }
}
