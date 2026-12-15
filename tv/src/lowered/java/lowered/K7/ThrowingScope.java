package lowered.K7;

/** ThrowingScope.kt (K7.l) */
public final class ThrowingScope {

    /** <init>(LK7/g;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "kind";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "formatParams";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = java.lang.reflect.Array.getLength(arg2);
        arg2 = api.java.util.Arrays.copyOf$2(arg2, i0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        ((api.K7.ErrorScope) self).$init(arg1, arg2);
        return;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K7.ThrowingScope) self).h(arg1, arg2);
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init();
        throw (Throwable) o0;
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.K7.ThrowingScope) self).i(arg1, arg2);
        return arg1;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init();
        throw (Throwable) o0;
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.java.lang.IllegalStateException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.K7.ErrorScope) self).j();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", required name: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalStateException) arg2).$init(arg1);
        throw (Throwable) arg2;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init();
        throw (Throwable) o0;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        arg2 = ((api.K7.ErrorScope) self).j();
        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** h(Lq7/f;LZ6/b;)Ljava/util/Set; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.java.lang.IllegalStateException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.K7.ErrorScope) self).j();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", required name: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalStateException) arg2).$init(arg1);
        throw (Throwable) arg2;
    }

    /** i(Lq7/f;LZ6/b;)Ljava/util/Set; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.java.lang.IllegalStateException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.K7.ErrorScope) self).j();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", required name: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalStateException) arg2).$init(arg1);
        throw (Throwable) arg2;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ThrowingScope{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.K7.ErrorScope) self).j();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
