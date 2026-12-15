package lowered.B7;

/** TypeIntersectionScope.kt (B7.n) */
public final class TypeIntersectionScope {
    /** LB7/n$a; */
    public static Object d;
    public String b;
    /** LB7/h; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.B7.TypeIntersectionScope$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B7.TypeIntersectionScope$a) o0).$init(o1);
        api.B7.TypeIntersectionScope.d = o0;
        return;
    }

    /** <init>(Ljava/lang/String;LB7/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.B7.AbstractScopeAdapter) self).$init();
        ((api.B7.TypeIntersectionScope) self).b = arg1;
        ((api.B7.TypeIntersectionScope) self).c = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;LB7/h;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.B7.TypeIntersectionScope) self).$init(arg1, arg2);
        return;
    }

    /** j(Ljava/lang/String;Ljava/util/Collection;)LB7/h; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.B7.TypeIntersectionScope.d;
        arg1 = ((api.B7.TypeIntersectionScope$a) o0).a(arg1, arg2);
        return arg1;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.B7.AbstractScopeAdapter) self).$parent$a(arg1, arg2);
        arg2 = api.B7.TypeIntersectionScope$c.e;
        arg1 = api.u7.n.a(arg1, arg2);
        return arg1;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.B7.AbstractScopeAdapter) self).$parent$c(arg1, arg2);
        arg2 = api.B7.TypeIntersectionScope$d.e;
        arg1 = api.u7.n.a(arg1, arg2);
        return arg1;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.B7.AbstractScopeAdapter) self).$parent$g(arg1, arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.DeclarationDescriptor.class);
                    i2 = (o2 instanceof api.R6.CallableDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) arg2).add(o1);
                    block = 1; continue;
                case 4:
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 5:
                    arg1 = api.m6.Tuples$n.$allocate();
                    ((api.m6.Tuples$n) arg1).$init(arg2, o0);
                    arg2 = ((api.m6.Tuples$n) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    arg1 = ((api.m6.Tuples$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    o0 = "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o0);
                    o0 = api.B7.TypeIntersectionScope$b.e;
                    arg2 = api.u7.n.a(arg2, o0);
                    arg1 = api.n6.q.H0(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** i()LB7/h; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B7.TypeIntersectionScope) self).c;
        return o0;
    }
}
