package lowered.e7;

/** LazyJavaStaticClassScope.kt (e7.l$e) */
public final class LazyJavaStaticClassScope$e {
    /** LR6/e; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;

    /** <init>(LR6/e;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.e7.LazyJavaStaticClassScope$e) self).a = arg1;
        ((api.e7.LazyJavaStaticClassScope$e) self).b = arg2;
        ((api.e7.LazyJavaStaticClassScope$e) self).c = arg3;
        ((api.S7.DFS$b) self).$init();
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        ((api.e7.LazyJavaStaticClassScope$e) self).e();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
        iA1 = ((api.e7.LazyJavaStaticClassScope$e) self).d(arg1);
        return iA1;
    }

    /** d(LR6/e;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.e7.LazyJavaStaticClassScope$e) self).a;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = ((api.R6.ClassDescriptor) arg1).P();
                    o0 = "getStaticScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = (arg1 instanceof api.e7.LazyJavaStaticScope ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.e7.LazyJavaStaticClassScope$e) self).b;
                    o1 = ((api.e7.LazyJavaStaticClassScope$e) self).c;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Collection.class);
                    ((api.java.util.Set) o0).addAll(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    return i1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        return;
    }
}
