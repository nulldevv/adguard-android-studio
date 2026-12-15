package lowered.B7;

/** SubstitutingScope.kt (B7.m) */
public final class SubstitutingScope {
    /** LB7/h; */
    public Object b;
    /** Lm6/g; */
    public Object c;
    /** LI7/q0; */
    public Object d;
    /** Ljava/util/Map; */
    public Object e;
    /** Lm6/g; */
    public Object f;

    /** <init>(LB7/h;LI7/q0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "workerScope";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "givenSubstitutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.B7.SubstitutingScope) self).b = arg1;
        arg1 = api.B7.SubstitutingScope$b.$allocate();
        ((api.B7.SubstitutingScope$b) arg1).$init(arg2);
        arg1 = api.m6.h.a(arg1);
        ((api.B7.SubstitutingScope) self).c = arg1;
        arg1 = ((api.I7.TypeSubstitutor) arg2).j();
        arg2 = "getSubstitution(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        iA2 = 1;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = api.v7.CapturedTypeConstructor$d.f(arg1, i1, iA2, o0);
        arg1 = ((api.I7.TypeSubstitution$o0) arg1).c();
        ((api.B7.SubstitutingScope) self).d = arg1;
        arg1 = api.B7.SubstitutingScope$a.$allocate();
        ((api.B7.SubstitutingScope$a) arg1).$init(self);
        arg1 = api.m6.h.a(arg1);
        ((api.B7.SubstitutingScope) self).f = arg1;
        return;
    }

    /** h(LB7/m;)LB7/h; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.B7.SubstitutingScope) arg1).b;
        return arg1;
    }

    /** i(LB7/m;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.B7.SubstitutingScope) arg1).l(arg2);
        return arg1;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.B7.SubstitutingScope) self).b;
        arg1 = ((api.B7.MemberScope$h) o0).a(arg1, arg2);
        arg1 = ((api.B7.SubstitutingScope) self).l(arg1);
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B7.SubstitutingScope) self).b;
        o0 = ((api.B7.MemberScope$h) o0).b();
        return o0;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.B7.SubstitutingScope) self).b;
        arg1 = ((api.B7.MemberScope$h) o0).c(arg1, arg2);
        arg1 = ((api.B7.SubstitutingScope) self).l(arg1);
        return arg1;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B7.SubstitutingScope) self).b;
        o0 = ((api.B7.MemberScope$h) o0).d();
        return o0;
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.B7.SubstitutingScope) self).b;
                    arg1 = ((api.B7.ResolutionScope) o0).e(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B7.SubstitutingScope) self).k(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassifierDescriptor.class);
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
        o0 = ((api.B7.SubstitutingScope) self).b;
        o0 = ((api.B7.MemberScope$h) o0).f();
        return o0;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = ((api.B7.SubstitutingScope) self).j();
        return arg1;
    }

    /** j()Ljava/util/Collection; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B7.SubstitutingScope) self).f;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
        return o0;
    }

    /** k(LR6/m;)LR6/m; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B7.SubstitutingScope) self).d;
                    i0 = ((api.I7.TypeSubstitutor) o0).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.B7.SubstitutingScope) self).e;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.B7.SubstitutingScope) self).e = o0;
                case 4:
                    o0 = ((api.B7.SubstitutingScope) self).e;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    if (o1 != null) { block = 10; continue; }
                case 5:
                    i1 = (arg1 instanceof api.R6.Substitutable ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.R6.Substitutable.class);
                    o2 = ((api.B7.SubstitutingScope) self).d;
                    o1 = ((api.R6.Substitutable) o1).c(o2);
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
                    o1 = bridge.Runtime.cast(o1, api.R6.DeclarationDescriptor.class);
                    arg1 = "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, arg1);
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
                    o0 = ((api.B7.SubstitutingScope) self).d;
                    i0 = ((api.I7.TypeSubstitutor) o0).k();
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
                    o0 = api.S7.a.g(i0);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.DeclarationDescriptor.class);
                    o1 = ((api.B7.SubstitutingScope) self).k(o1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }
}
