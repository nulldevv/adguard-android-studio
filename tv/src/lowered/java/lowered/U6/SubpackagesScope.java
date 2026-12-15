package lowered.U6;

/** SubpackagesScope.kt (U6.H) */
public final class SubpackagesScope {
    /** LR6/H; */
    public Object b;
    /** Lq7/c; */
    public Object c;

    /** <init>(LR6/H;Lq7/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "moduleDescriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.B7.MemberScopeImpl) self).$init();
        ((api.U6.SubpackagesScope) self).b = arg1;
        ((api.U6.SubpackagesScope) self).c = arg2;
        return;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.V.d();
        return o0;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.B7.MemberScope$d.c;
                    i0 = ((api.B7.MemberScope$a$d$a) o0).f();
                    i0 = ((api.B7.MemberScope$d) arg1).a(i0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 2:
                    o0 = ((api.U6.SubpackagesScope) self).c;
                    i0 = ((api.q7.FqName) o0).d();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.B7.MemberScope$d) arg1).l();
                    o0 = api.B7.MemberScope$b$c$b.a;
                    iA1 = ((api.java.util.List) arg1).contains(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 5:
                    arg1 = ((api.U6.SubpackagesScope) self).b;
                    o0 = ((api.U6.SubpackagesScope) self).c;
                    arg1 = ((api.R6.ModuleDescriptor) arg1).q(o0, arg2);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.q7.FqName.class);
                    o1 = ((api.q7.FqName) o1).g();
                    o2 = "shortName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    o1 = ((api.U6.SubpackagesScope) self).h(o1);
                    api.S7.a.a(o0, o1);
                    block = 6; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** h(Lq7/f;)LR6/Q; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.q7.Name) arg1).k();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.U6.SubpackagesScope) self).b;
                    o2 = ((api.U6.SubpackagesScope) self).c;
                    arg1 = ((api.q7.FqName) o2).c(arg1);
                    o2 = "child(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    arg1 = ((api.R6.ModuleDescriptor) o0).r0(arg1);
                    i0 = ((api.R6.PackageViewDescriptor) arg1).isEmpty();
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
        o1 = ((api.U6.SubpackagesScope) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " from ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U6.SubpackagesScope) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
