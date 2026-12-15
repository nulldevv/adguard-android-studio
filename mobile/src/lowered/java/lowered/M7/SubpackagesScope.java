package lowered.M7;

/** SubpackagesScope.kt (M7.H) */
public final class SubpackagesScope {
    /** LJ7/H; */
    public Object b;
    /** Li8/c; */
    public Object c;

    /** <init>(LJ7/H;Li8/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "moduleDescriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.t8.MemberScopeImpl) self).$init();
        ((api.M7.SubpackagesScope) self).b = arg1;
        ((api.M7.SubpackagesScope) self).c = arg2;
        return;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.V.d();
        return o0;
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.t8.MemberScope$d.c;
                    i0 = ((api.t8.MemberScope$a$d$a) o0).f();
                    i0 = ((api.t8.MemberScope$d) arg1).a(i0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 2:
                    o0 = ((api.M7.SubpackagesScope) self).c;
                    i0 = ((api.i8.FqName) o0).d();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.t8.MemberScope$d) arg1).l();
                    o0 = api.t8.MemberScope$b$c$b.a;
                    iA1 = ((api.java.util.List) arg1).contains(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.f7.q.m();
                    return arg1;
                case 5:
                    arg1 = ((api.M7.SubpackagesScope) self).b;
                    o0 = ((api.M7.SubpackagesScope) self).c;
                    arg1 = ((api.J7.ModuleDescriptor) arg1).l(o0, arg2);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.i8.FqName.class);
                    o1 = ((api.i8.FqName) o1).g();
                    o2 = "shortName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    o1 = ((api.M7.SubpackagesScope) self).h(o1);
                    api.K8.a.a(o0, o1);
                    block = 6; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** h(Li8/f;)LJ7/Q; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.i8.Name) arg1).k();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.M7.SubpackagesScope) self).b;
                    o2 = ((api.M7.SubpackagesScope) self).c;
                    arg1 = ((api.i8.FqName) o2).c(arg1);
                    o2 = "child(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    arg1 = ((api.J7.ModuleDescriptor) o0).n0(arg1);
                    i0 = ((api.J7.PackageViewDescriptor) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "subpackages of ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.SubpackagesScope) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " from ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.SubpackagesScope) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
