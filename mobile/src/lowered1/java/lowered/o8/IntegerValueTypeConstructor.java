package lowered.o8;

/** IntegerValueTypeConstructor.kt (o8.p) */
public final class IntegerValueTypeConstructor {
    public long a;
    /** LJ7/H; */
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
        o0 = api.f7.q.m();
        return o0;
    }

    /** o()LG7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.IntegerValueTypeConstructor) self).b;
        o0 = ((api.J7.ModuleDescriptor) o0).o();
        return o0;
    }

    /** p()Ljava/util/Collection; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.IntegerValueTypeConstructor) self).c;
        return o0;
    }

    /** q(LB8/g;)LA8/h0; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        return self;
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.IntegerValueTypeConstructor) self).c();
        o0 = bridge.Runtime.cast(o0, api.J7.ClassifierDescriptor.class);
        return o0;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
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
        l1 = ((api.o8.IntegerValueTypeConstructor) self).a;
        ((api.java.lang.StringBuilder) o0).append(l1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
