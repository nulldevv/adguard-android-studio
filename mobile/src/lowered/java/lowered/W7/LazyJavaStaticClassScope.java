package lowered.W7;

/** LazyJavaStaticClassScope.kt (W7.l) */
public final class LazyJavaStaticClassScope {
    /** LZ7/g; */
    public Object n;
    /** LU7/c; */
    public Object o;

    /** <init>(LV7/g;LZ7/g;LU7/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "ownerDescriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.W7.LazyJavaStaticScope) self).$init(arg1);
        ((api.W7.LazyJavaStaticClassScope) self).n = arg2;
        ((api.W7.LazyJavaStaticClassScope) self).o = arg3;
        return;
    }

    /** M(LJ7/e;)Ljava/lang/Iterable; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = api.W7.LazyJavaStaticClassScope.P(arg1);
        return arg1;
    }

    /** P(LJ7/e;)Ljava/lang/Iterable; */
    public static Object P(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.J7.ClassifierDescriptor) arg1).h();
        arg1 = ((api.A8.TypeConstructor) arg1).p();
        o0 = "getSupertypes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.f7.q.Z(arg1);
        o0 = api.W7.LazyJavaStaticClassScope$d.e;
        arg1 = api.M8.k.z(arg1, o0);
        arg1 = api.M8.k.k(arg1);
        return arg1;
    }

    /** C()LJ7/m; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaStaticClassScope) self).Q();
        return o0;
    }

    /** N()LW7/a; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.W7.DeclaredMemberIndex$a.$allocate();
        o1 = ((api.W7.LazyJavaStaticClassScope) self).n;
        o2 = api.W7.LazyJavaStaticClassScope$a.e;
        ((api.W7.DeclaredMemberIndex$a) o0).$init(o1, o2);
        return o0;
    }

    /** O(LJ7/e;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object O(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.f7.q.e(arg1);
        o1 = api.W7.k.a;
        o2 = api.W7.LazyJavaStaticClassScope$e.$allocate();
        ((api.W7.LazyJavaStaticClassScope$e) o2).$init(arg1, arg2, arg3);
        api.K8.DFS.b(o0, o1, o2);
        return arg2;
    }

    /** Q()LU7/c; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaStaticClassScope) self).o;
        return o0;
    }

    /** R(LJ7/V;)LJ7/V; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).j();
                    i0 = ((api.J7.CallableMemberDescriptor$a) o0).isReal();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.J7.PropertyDescriptor) arg1).e();
                    o0 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.PropertyDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = ((api.W7.LazyJavaStaticClassScope) self).R(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    arg1 = api.f7.q.c0(o0);
                    arg1 = api.f7.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.PropertyDescriptor.class);
                    return arg1;
            }
        }
    }

    /** S(Li8/f;LJ7/e;)Ljava/util/Set; */
    public static Object S(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.U7.h.b(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.V.d();
                    return arg1;
                case 2:
                    o0 = api.R7.LookupLocation$d.WHEN_GET_SUPER_MEMBERS;
                    arg1 = ((api.W7.LazyJavaScope) arg2).c(arg1, o0);
                    arg1 = api.f7.q.d1(arg1);
                    return arg1;
            }
        }
    }

    /** e(Li8/f;LR7/b;)LJ7/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** l(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = api.f7.V.d();
        return arg1;
    }

    /** n(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg1 = ((api.W7.LazyJavaScope) self).y();
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.W7.DeclaredMemberIndex$b.class);
                    arg1 = ((api.W7.DeclaredMemberIndex$b) arg1).a();
                    arg1 = api.f7.q.c1(arg1);
                    arg2 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    arg2 = api.U7.h.b(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.W7.LazyJavaScope) arg2).b();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.f7.V.d();
                case 5:
                    ((api.java.util.Set) arg1).addAll(arg2);
                    arg2 = ((api.W7.LazyJavaStaticClassScope) self).n;
                    iA2 = ((api.Z7.g) arg2).C();
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = api.G7.StandardNames.f;
                    o0 = api.G7.StandardNames.d;
                    arg2 = new api.i8.Name[] {(api.i8.Name) arg2, (api.i8.Name) o0};
                    arg2 = api.f7.q.p(arg2);
                    ((api.java.util.Set) arg1).addAll(arg2);
                case 7:
                    arg2 = ((api.W7.LazyJavaScope) self).w();
                    o0 = ((api.W7.LazyJavaScope) self).w();
                    o0 = ((api.V7.g) o0).a();
                    o0 = ((api.V7.b) o0).w();
                    o1 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    arg2 = ((api.r8.SyntheticJavaPartsProvider$f) o0).a(arg2, o1);
                    ((api.java.util.Set) arg1).addAll(arg2);
                    return arg1;
            }
        }
    }

    /** o(Ljava/util/Collection;Li8/f;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.W7.LazyJavaScope) self).w();
        o1 = ((api.W7.LazyJavaScope) self).w();
        o1 = ((api.V7.g) o1).a();
        o1 = ((api.V7.b) o1).w();
        o2 = ((api.W7.LazyJavaStaticClassScope) self).Q();
        ((api.r8.SyntheticJavaPartsProvider$f) o1).g(o0, o2, arg2, arg1);
        return;
    }

    /** p()LW7/b; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaStaticClassScope) self).N();
        return o0;
    }

    /** r(Ljava/util/Collection;Li8/f;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    o2 = ((api.W7.LazyJavaStaticClassScope) self).S(arg2, o0);
                    o4 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    o0 = ((api.W7.LazyJavaScope) self).w();
                    o0 = ((api.V7.g) o0).a();
                    o5 = ((api.V7.b) o0).c();
                    o0 = ((api.W7.LazyJavaScope) self).w();
                    o0 = ((api.V7.g) o0).a();
                    o0 = ((api.V7.b) o0).k();
                    o6 = ((api.B8.NewKotlinTypeChecker$l) o0).a();
                    o1 = arg2;
                    o3 = arg1;
                    o0 = api.T7.DescriptorResolverUtils.e(o1, o2, o3, o4, o5, o6);
                    o1 = "resolveOverridesForStaticMembers(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.java.util.Collection) arg1).addAll(o0);
                    o0 = ((api.W7.LazyJavaStaticClassScope) self).n;
                    i0 = ((api.Z7.g) o0).C();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.G7.StandardNames.f;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    arg2 = api.m8.DescriptorFactory.g(arg2);
                    o0 = "createEnumValueOfMethod(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.java.util.Collection) arg1).add(arg2);
                    block = 5; continue;
                case 3:
                    o0 = api.G7.StandardNames.d;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    arg2 = api.m8.DescriptorFactory.h(arg2);
                    o0 = "createEnumValuesMethod(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.java.util.Collection) arg1).add(arg2);
                case 5:
                    return;
            }
        }
    }

    /** s(Li8/f;Ljava/util/Collection;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o2 = api.W7.LazyJavaStaticClassScope$b.$allocate();
                    ((api.W7.LazyJavaStaticClassScope$b) o2).$init(arg1);
                    o4 = ((api.W7.LazyJavaStaticClassScope) self).O(o0, o1, o2);
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    i0 = i0 ^ 1;
                    o1 = "resolveOverridesForStaticMembers(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o6 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    o0 = ((api.W7.LazyJavaScope) self).w();
                    o0 = ((api.V7.g) o0).a();
                    o7 = ((api.V7.b) o0).c();
                    o0 = ((api.W7.LazyJavaScope) self).w();
                    o0 = ((api.V7.g) o0).a();
                    o0 = ((api.V7.b) o0).k();
                    o8 = ((api.B8.NewKotlinTypeChecker$l) o0).a();
                    o3 = arg1;
                    o5 = arg2;
                    o0 = api.T7.DescriptorResolverUtils.e(o3, o4, o5, o6, o7, o8);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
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
                    o4 = bridge.Runtime.cast(o4, api.J7.PropertyDescriptor.class);
                    o4 = ((api.W7.LazyJavaStaticClassScope) self).R(o4);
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
                    o7 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    o3 = ((api.W7.LazyJavaScope) self).w();
                    o3 = ((api.V7.g) o3).a();
                    o8 = ((api.V7.b) o3).c();
                    o3 = ((api.W7.LazyJavaScope) self).w();
                    o3 = ((api.V7.g) o3).a();
                    o3 = ((api.V7.b) o3).k();
                    o9 = ((api.B8.NewKotlinTypeChecker$l) o3).a();
                    o4 = arg1;
                    o6 = arg2;
                    o3 = api.T7.DescriptorResolverUtils.e(o4, o5, o6, o7, o8, o9);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    api.f7.q.C(o2, o3);
                    block = 8; continue;
                case 10:
                    ((api.java.util.Collection) arg2).addAll(o2);
                case 11:
                    o0 = ((api.W7.LazyJavaStaticClassScope) self).n;
                    i0 = ((api.Z7.g) o0).C();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = api.G7.StandardNames.e;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    arg1 = api.m8.DescriptorFactory.f(arg1);
                    api.K8.a.a(arg2, arg1);
                case 14:
                    return;
            }
        }
    }

    /** t(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg1 = ((api.W7.LazyJavaScope) self).y();
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.W7.DeclaredMemberIndex$b.class);
                    arg1 = ((api.W7.DeclaredMemberIndex$b) arg1).f();
                    arg1 = api.f7.q.c1(arg1);
                    arg2 = ((api.W7.LazyJavaStaticClassScope) self).Q();
                    o0 = api.W7.LazyJavaStaticClassScope$c.e;
                    ((api.W7.LazyJavaStaticClassScope) self).O(arg2, arg1, o0);
                    arg2 = ((api.W7.LazyJavaStaticClassScope) self).n;
                    iA2 = ((api.Z7.g) arg2).C();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.G7.StandardNames.e;
                    ((api.java.util.Set) arg1).add(arg2);
                case 2:
                    return arg1;
            }
        }
    }
}
