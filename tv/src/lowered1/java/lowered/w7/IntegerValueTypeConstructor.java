package lowered.w7;

/** IntegerValueTypeConstructor.kt (w7.p) */
public final class IntegerValueTypeConstructor {
    public long a;
    /** LR6/H; */
    public Object b;
    /** Ljava/util/ArrayList; */
    public Object c;

    /** c()Ljava/lang/Void; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        return o0;
    }

    /** n()LO6/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerValueTypeConstructor) self).b;
        o0 = ((api.R6.ModuleDescriptor) o0).n();
        return o0;
    }

    /** o()Ljava/util/Collection; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerValueTypeConstructor) self).c;
        return o0;
    }

    /** p(LJ7/g;)LI7/h0; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return self;
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerValueTypeConstructor) self).c();
        o0 = bridge.Runtime.cast(o0, api.R6.ClassifierDescriptor.class);
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "IntegerValueType(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.w7.IntegerValueTypeConstructor) self).a;
        ((api.java.lang.StringBuilder) o0).append(l1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
