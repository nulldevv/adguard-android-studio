package lowered.e7;

/** LazyJavaScope.kt (e7.j$f) */
public final class LazyJavaScope$f {
    /** Le7/j; */
    public Object e;

    /** <init>(Le7/j;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.e7.LazyJavaScope$f) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lq7/f;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.e7.LazyJavaScope$f) self).e;
                    o0 = ((api.e7.LazyJavaScope) o0).B();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.e7.LazyJavaScope$f) self).e;
                    o0 = ((api.e7.LazyJavaScope) o0).B();
                    o0 = api.e7.LazyJavaScope.i(o0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.e7.LazyJavaScope$f) self).e;
                    o1 = ((api.e7.LazyJavaScope) o1).y();
                    o1 = ((api.B6.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.e7.DeclaredMemberIndex$b.class);
                    o1 = ((api.e7.DeclaredMemberIndex$b) o1).a(arg1);
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h7.r.class);
                    o3 = ((api.e7.LazyJavaScope$f) self).e;
                    o3 = ((api.e7.LazyJavaScope) o3).I(o2);
                    o4 = ((api.e7.LazyJavaScope$f) self).e;
                    i4 = ((api.e7.LazyJavaScope) o4).G(o3);
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    o4 = ((api.e7.LazyJavaScope$f) self).e;
                    o4 = ((api.e7.LazyJavaScope) o4).w();
                    o4 = ((api.d7.g) o4).a();
                    o4 = ((api.d7.b) o4).h();
                    ((api.b7.JavaResolverCache) o4).c(o2, o3);
                    ((api.java.util.List) o0).add(o3);
                    block = 3; continue;
                case 6:
                    o1 = ((api.e7.LazyJavaScope$f) self).e;
                    ((api.e7.LazyJavaScope) o1).o(o0, arg1);
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.q7.Name.class);
        arg1 = ((api.e7.LazyJavaScope$f) self).a(arg1);
        return arg1;
    }
}
