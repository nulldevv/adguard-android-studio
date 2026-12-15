package lowered.e7;

/** LazyJavaStaticClassScope.kt (e7.l) */
public final class LazyJavaStaticClassScope {
    /** Lh7/g; */
    public Object n;
    /** Lc7/c; */
    public Object o;

    /** <init>(Ld7/g;Lh7/g;Lc7/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "ownerDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.e7.LazyJavaStaticScope) self).$init(arg1);
        ((api.e7.LazyJavaStaticClassScope) self).n = arg2;
        ((api.e7.LazyJavaStaticClassScope) self).o = arg3;
        return;
    }

    /** M(LR6/e;)Ljava/lang/Iterable; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = api.e7.LazyJavaStaticClassScope.P(arg1);
        return arg1;
    }

    /** P(LR6/e;)Ljava/lang/Iterable; */
    public static Object P(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.R6.ClassifierDescriptor) arg1).h();
        arg1 = ((api.I7.TypeConstructor) arg1).o();
        o0 = "getSupertypes(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        arg1 = api.n6.q.Z(arg1);
        o0 = api.e7.LazyJavaStaticClassScope$d.e;
        arg1 = api.U7.k.z(arg1, o0);
        arg1 = api.U7.k.k(arg1);
        return arg1;
    }

    /** C()LR6/m; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaStaticClassScope) self).Q();
        return o0;
    }

    /** N()Le7/a; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.e7.DeclaredMemberIndex$a.$allocate();
        o1 = ((api.e7.LazyJavaStaticClassScope) self).n;
        o2 = api.e7.LazyJavaStaticClassScope$a.e;
        ((api.e7.DeclaredMemberIndex$a) o0).$init(o1, o2);
        return o0;
    }

    /** O(LR6/e;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object O(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.n6.q.e(arg1);
        o1 = api.e7.k.a;
        o2 = api.e7.LazyJavaStaticClassScope$e.$allocate();
        ((api.e7.LazyJavaStaticClassScope$e) o2).$init(arg1, arg2, arg3);
        api.S7.DFS.b(o0, o1, o2);
        return arg2;
    }

    /** Q()Lc7/c; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaStaticClassScope) self).o;
        return o0;
    }

    /** R(LR6/V;)LR6/V; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.CallableMemberDescriptor) arg1).j();
                    i0 = ((api.R6.CallableMemberDescriptor$a) o0).isReal();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.R6.PropertyDescriptor) arg1).e();
                    o0 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.PropertyDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.e7.LazyJavaStaticClassScope) self).R(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    arg1 = api.n6.q.c0(o0);
                    arg1 = api.n6.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PropertyDescriptor.class);
                    return arg1;
            }
        }
    }

    /** S(Lq7/f;LR6/e;)Ljava/util/Set; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.c7.h.b(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.V.d();
                    return arg1;
                case 2:
                    o0 = api.Z6.LookupLocation$d.WHEN_GET_SUPER_MEMBERS;
                    arg1 = ((api.e7.LazyJavaScope) arg2).a(arg1, o0);
                    arg1 = api.n6.q.d1(arg1);
                    return arg1;
            }
        }
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** l(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = api.n6.V.d();
        return arg1;
    }

    /** n(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = ((api.e7.LazyJavaScope) self).y();
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.e7.DeclaredMemberIndex$b.class);
                    arg1 = ((api.e7.DeclaredMemberIndex$b) arg1).b();
                    arg1 = api.n6.q.c1(arg1);
                    arg2 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    arg2 = api.c7.h.b(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.e7.LazyJavaScope) arg2).b();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.n6.V.d();
                case 5:
                    ((api.java.util.Set) arg1).addAll(arg2);
                    arg2 = ((api.e7.LazyJavaStaticClassScope) self).n;
                    iA2 = ((api.h7.g) arg2).C();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = api.O6.StandardNames.f;
                    o0 = api.O6.StandardNames.d;
                    arg2 = new api.q7.Name[] {(api.q7.Name) arg2, (api.q7.Name) o0};
                    arg2 = api.n6.q.p(arg2);
                    ((api.java.util.Set) arg1).addAll(arg2);
                case 7:
                    arg2 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).w();
                    o1 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    arg2 = ((api.z7.SyntheticJavaPartsProvider$f) o0).b(arg2, o1);
                    ((api.java.util.Set) arg1).addAll(arg2);
                    return arg1;
            }
        }
    }

    /** o(Ljava/util/Collection;Lq7/f;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.e7.LazyJavaScope) self).w();
        o1 = ((api.e7.LazyJavaScope) self).w();
        o1 = ((api.d7.g) o1).a();
        o1 = ((api.d7.b) o1).w();
        o2 = ((api.e7.LazyJavaStaticClassScope) self).Q();
        ((api.z7.SyntheticJavaPartsProvider$f) o1).e(o0, o2, arg2, arg1);
        return;
    }

    /** p()Le7/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaStaticClassScope) self).N();
        return o0;
    }

    /** r(Ljava/util/Collection;Lq7/f;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    o2 = ((api.e7.LazyJavaStaticClassScope) self).S(arg2, o0);
                    o4 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o5 = ((api.d7.b) o0).c();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).k();
                    o6 = ((api.J7.NewKotlinTypeChecker$l) o0).a();
                    o1 = arg2;
                    o3 = arg1;
                    o0 = api.b7.DescriptorResolverUtils.e(o1, o2, o3, o4, o5, o6);
                    o1 = "resolveOverridesForStaticMembers(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.java.util.Collection) arg1).addAll(o0);
                    o0 = ((api.e7.LazyJavaStaticClassScope) self).n;
                    i0 = ((api.h7.g) o0).C();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.O6.StandardNames.f;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    arg2 = api.u7.DescriptorFactory.g(arg2);
                    o0 = "createEnumValueOfMethod(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    ((api.java.util.Collection) arg1).add(arg2);
                    block = 5; continue;
                case 3:
                    o0 = api.O6.StandardNames.d;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    arg2 = api.u7.DescriptorFactory.h(arg2);
                    o0 = "createEnumValuesMethod(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    ((api.java.util.Collection) arg1).add(arg2);
                case 5:
                    return;
            }
        }
    }

    /** s(Lq7/f;Ljava/util/Collection;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o2 = api.e7.LazyJavaStaticClassScope$b.$allocate();
                    ((api.e7.LazyJavaStaticClassScope$b) o2).$init(arg1);
                    o4 = ((api.e7.LazyJavaStaticClassScope) self).O(o0, o1, o2);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    i0 = i0 ^ 1;
                    o1 = "resolveOverridesForStaticMembers(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o6 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o7 = ((api.d7.b) o0).c();
                    o0 = ((api.e7.LazyJavaScope) self).w();
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).k();
                    o8 = ((api.J7.NewKotlinTypeChecker$l) o0).a();
                    o3 = arg1;
                    o5 = arg2;
                    o0 = api.b7.DescriptorResolverUtils.e(o3, o4, o5, o6, o7, o8);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.java.util.Collection) arg2).addAll(o0);
                    block = 11; continue;
                case 2:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o2 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.R6.PropertyDescriptor.class);
                    o4 = ((api.e7.LazyJavaStaticClassScope) self).R(o4);
                    o5 = ((api.java.util.Map) o0).get(o4);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o0).put(o4, o5);
                case 6:
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    ((api.java.util.List) o5).add(o3);
                    block = 3; continue;
                case 7:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.java.util.Collection.class);
                    o7 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    o3 = ((api.e7.LazyJavaScope) self).w();
                    o3 = ((api.d7.g) o3).a();
                    o8 = ((api.d7.b) o3).c();
                    o3 = ((api.e7.LazyJavaScope) self).w();
                    o3 = ((api.d7.g) o3).a();
                    o3 = ((api.d7.b) o3).k();
                    o9 = ((api.J7.NewKotlinTypeChecker$l) o3).a();
                    o4 = arg1;
                    o6 = arg2;
                    o3 = api.b7.DescriptorResolverUtils.e(o4, o5, o6, o7, o8, o9);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    api.n6.q.C(o2, o3);
                    block = 8; continue;
                case 10:
                    ((api.java.util.Collection) arg2).addAll(o2);
                case 11:
                    o0 = ((api.e7.LazyJavaStaticClassScope) self).n;
                    i0 = ((api.h7.g) o0).C();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = api.O6.StandardNames.e;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    arg1 = api.u7.DescriptorFactory.f(arg1);
                    api.S7.a.a(arg2, arg1);
                case 14:
                    return;
            }
        }
    }

    /** t(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = ((api.e7.LazyJavaScope) self).y();
                    arg1 = ((api.B6.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.e7.DeclaredMemberIndex$b.class);
                    arg1 = ((api.e7.DeclaredMemberIndex$b) arg1).f();
                    arg1 = api.n6.q.c1(arg1);
                    arg2 = ((api.e7.LazyJavaStaticClassScope) self).Q();
                    o0 = api.e7.LazyJavaStaticClassScope$c.e;
                    ((api.e7.LazyJavaStaticClassScope) self).O(arg2, arg1, o0);
                    arg2 = ((api.e7.LazyJavaStaticClassScope) self).n;
                    iA2 = ((api.h7.g) arg2).C();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.O6.StandardNames.e;
                    ((api.java.util.Set) arg1).add(arg2);
                case 2:
                    return arg1;
            }
        }
    }
}
