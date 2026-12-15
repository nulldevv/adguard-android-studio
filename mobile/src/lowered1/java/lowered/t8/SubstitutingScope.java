package lowered.t8;

/** SubstitutingScope.kt (t8.m) */
public final class SubstitutingScope {
    /** Lt8/h; */
    public Object b;
    /** Le7/g; */
    public Object c;
    /** LA8/q0; */
    public Object d;
    /** Ljava/util/Map; */
    public Object e;
    /** Le7/g; */
    public Object f;

    /** <init>(Lt8/h;LA8/q0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "workerScope";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "givenSubstitutor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t8.SubstitutingScope) self).b = arg1;
        arg1 = api.t8.SubstitutingScope$b.$allocate();
        ((api.t8.SubstitutingScope$b) arg1).$init(arg2);
        arg1 = api.e7.h.b(arg1);
        ((api.t8.SubstitutingScope) self).c = arg1;
        arg1 = ((api.A8.TypeSubstitutor) arg2).j();
        arg2 = "getSubstitution(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        iA2 = 1;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = api.n8.CapturedTypeConstructor$d.f(arg1, i1, iA2, o0);
        arg1 = ((api.A8.TypeSubstitution$o0) arg1).c();
        ((api.t8.SubstitutingScope) self).d = arg1;
        arg1 = api.t8.SubstitutingScope$a.$allocate();
        ((api.t8.SubstitutingScope$a) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.t8.SubstitutingScope) self).f = arg1;
        return;
    }

    /** h(Lt8/m;)Lt8/h; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.t8.SubstitutingScope) arg1).b;
        return arg1;
    }

    /** i(Lt8/m;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.t8.SubstitutingScope) arg1).l(arg2);
        return arg1;
    }

    /** a(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.t8.SubstitutingScope) self).b;
        arg1 = ((api.t8.MemberScope$h) o0).a(arg1, arg2);
        arg1 = ((api.t8.SubstitutingScope) self).l(arg1);
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstitutingScope) self).b;
        o0 = ((api.t8.MemberScope$h) o0).b();
        return o0;
    }

    /** c(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.t8.SubstitutingScope) self).b;
        arg1 = ((api.t8.MemberScope$h) o0).c(arg1, arg2);
        arg1 = ((api.t8.SubstitutingScope) self).l(arg1);
        return arg1;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstitutingScope) self).b;
        o0 = ((api.t8.MemberScope$h) o0).d();
        return o0;
    }

    /** e(Li8/f;LR7/b;)LJ7/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.t8.SubstitutingScope) self).b;
                    arg1 = ((api.t8.ResolutionScope) o0).e(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.t8.SubstitutingScope) self).k(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassifierDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstitutingScope) self).b;
        o0 = ((api.t8.MemberScope$h) o0).f();
        return o0;
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = ((api.t8.SubstitutingScope) self).j();
        return arg1;
    }

    /** j()Ljava/util/Collection; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstitutingScope) self).f;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** k(LJ7/m;)LJ7/m; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t8.SubstitutingScope) self).d;
                    i0 = ((api.A8.TypeSubstitutor) o0).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.t8.SubstitutingScope) self).e;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.t8.SubstitutingScope) self).e = o0;
                case 4:
                    o0 = ((api.t8.SubstitutingScope) self).e;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    if (o1 != null) { block = 10; continue; }
                case 5:
                    i1 = (arg1 instanceof api.J7.Substitutable ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.J7.Substitutable.class);
                    o2 = ((api.t8.SubstitutingScope) self).d;
                    o1 = ((api.J7.Substitutable) o1).c(o2);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.java.util.Map) o0).put(arg1, o1);
                    block = 10; continue;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " substitution fails";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown descriptor in scope: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.J7.DeclarationDescriptor.class);
                    arg1 = "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, arg1);
                    return o1;
            }
        }
    }

    /** l(Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t8.SubstitutingScope) self).d;
                    i0 = ((api.A8.TypeSubstitutor) o0).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = ((api.java.util.Collection) arg1).size();
                    o0 = api.K8.a.g(i0);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.DeclarationDescriptor.class);
                    o1 = ((api.t8.SubstitutingScope) self).k(o1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }
}
