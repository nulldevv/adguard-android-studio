package lowered.t8;

/** InnerClassesScopeWrapper.kt (t8.f) */
public final class InnerClassesScopeWrapper {
    /** Lt8/h; */
    public Object b;

    /** <init>(Lt8/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "workerScope";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.t8.MemberScopeImpl) self).$init();
        ((api.t8.InnerClassesScopeWrapper) self).b = arg1;
        return;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.InnerClassesScopeWrapper) self).b;
        o0 = ((api.t8.MemberScope$h) o0).b();
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.InnerClassesScopeWrapper) self).b;
        o0 = ((api.t8.MemberScope$h) o0).d();
        return o0;
    }

    /** e(Li8/f;LR7/b;)LJ7/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.t8.InnerClassesScopeWrapper) self).b;
                    arg1 = ((api.t8.ResolutionScope) o0).e(arg1, arg2);
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    o0 = arg2;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg2 = o0;
                    block = 8; continue;
                case 6:
                    i0 = (arg1 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.J7.TypeAliasDescriptor.class);
                case 8:
                    return arg2;
            }
        }
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.InnerClassesScopeWrapper) self).b;
        o0 = ((api.t8.MemberScope$h) o0).f();
        return o0;
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.t8.InnerClassesScopeWrapper) self).h(arg1, arg2);
        return arg1;
    }

    /** h(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.t8.MemberScope$d.c;
                    i0 = ((api.t8.MemberScope$a$d$a) o0).c();
                    arg1 = ((api.t8.MemberScope$d) arg1).n(i0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o0 = ((api.t8.InnerClassesScopeWrapper) self).b;
                    arg1 = ((api.t8.ResolutionScope) o0).g(arg1, arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i1 = (o0 instanceof api.J7.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 3; continue;
                case 6:
                    return arg2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Classes from ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.t8.InnerClassesScopeWrapper) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
