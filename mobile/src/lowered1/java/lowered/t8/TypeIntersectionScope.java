package lowered.t8;

/** TypeIntersectionScope.kt (t8.n) */
public final class TypeIntersectionScope {
    /** Lt8/n$a; */
    public static Object d;
    public String b;
    /** Lt8/h; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t8.TypeIntersectionScope$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t8.TypeIntersectionScope$a) o0).$init(o1);
        api.t8.TypeIntersectionScope.d = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lt8/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.t8.AbstractScopeAdapter) self).$init();
        ((api.t8.TypeIntersectionScope) self).b = arg1;
        ((api.t8.TypeIntersectionScope) self).c = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Lt8/h;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.t8.TypeIntersectionScope) self).$init(arg1, arg2);
        return;
    }

    /** j(Ljava/lang/String;Ljava/util/Collection;)Lt8/h; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.t8.TypeIntersectionScope.d;
        arg1 = ((api.t8.TypeIntersectionScope$a) o0).a(arg1, arg2);
        return arg1;
    }

    /** a(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.t8.AbstractScopeAdapter) self).$parent$a(arg1, arg2);
        arg2 = api.t8.TypeIntersectionScope$d.e;
        arg1 = api.m8.n.a(arg1, arg2);
        return arg1;
    }

    /** c(Li8/f;LR7/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.t8.AbstractScopeAdapter) self).$parent$c(arg1, arg2);
        arg2 = api.t8.TypeIntersectionScope$c.e;
        arg1 = api.m8.n.a(arg1, arg2);
        return arg1;
    }

    /** g(Lt8/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kindFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.t8.AbstractScopeAdapter) self).$parent$g(arg1, arg2);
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
                    o2 = bridge.Runtime.cast(o2, api.J7.DeclarationDescriptor.class);
                    i2 = (o2 instanceof api.J7.CallableDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) arg2).add(o1);
                    block = 1; continue;
                case 4:
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 5:
                    arg1 = api.e7.Tuples$n.$allocate();
                    ((api.e7.Tuples$n) arg1).$init(arg2, o0);
                    arg2 = ((api.e7.Tuples$n) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    arg1 = ((api.e7.Tuples$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    o0 = "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    o0 = api.t8.TypeIntersectionScope$b.e;
                    arg2 = api.m8.n.a(arg2, o0);
                    arg1 = api.f7.q.H0(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** i()Lt8/h; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.TypeIntersectionScope) self).c;
        return o0;
    }
}
