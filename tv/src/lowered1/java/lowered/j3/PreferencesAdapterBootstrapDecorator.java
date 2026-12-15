package lowered.j3;

/** PreferencesAdapterBootstrapDecorator.kt (j3.a) */
public final class PreferencesAdapterBootstrapDecorator {
    /** Lj3/a$c; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lr3/b; */
    public Object adapter;
    /** Lp2/j; */
    public Object latch;
    /** Lkotlin/jvm/functions/Function1; */
    public Object storageChangedBlock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j3.PreferencesAdapterBootstrapDecorator$c) o0).$init(o1);
        api.j3.PreferencesAdapterBootstrapDecorator.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.j3.PreferencesAdapterBootstrapDecorator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.j3.PreferencesAdapterBootstrapDecorator.e = o0;
        return;
    }

    /** <init>(Lr3/b;Li3/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object adapter, Object bootstrapper, Object runBootstrap) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).adapter = adapter;
        o0 = api.p2.CountDownLatch.$allocate();
        i1 = 1;
        ((api.p2.CountDownLatch) o0).$init(i1);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).latch = o0;
        adapter = ((api.r3.PreferencesAdapter) adapter).h();
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).storageChangedBlock = adapter;
        adapter = api.j3.PreferencesAdapterBootstrapDecorator$b.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$b) adapter).$init(bootstrapper, self);
        ((api.kotlin.jvm.functions.Function1) runBootstrap).invoke(adapter);
        return;
    }

    /** <init>(Lr3/b;Li3/a;Lp2/M;)V */
    public static void initialize$2(Object self, Object adapter, Object bootstrapper, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "adapter";
        api.kotlin.jvm.internal.Intrinsics.f(adapter, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.Intrinsics.f(bootstrapper, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$a.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$a) o0).$init(threading);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).$init$2(adapter, bootstrapper, o0);
        return;
    }

    /** u(Lj3/a;)Lr3/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.j3.PreferencesAdapterBootstrapDecorator) arg1).adapter;
        return arg1;
    }

    /** v()LF2/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.j3.PreferencesAdapterBootstrapDecorator.e;
        return o0;
    }

    /** w(Lj3/a;)Lp2/j; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.j3.PreferencesAdapterBootstrapDecorator) arg1).latch;
        return arg1;
    }

    /** a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$e.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$e) o0).$init(self, key, defaultValue);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Boolean.class);
        return key;
    }

    /** b(Lh3/c;)Z */
    public static int b(Object self, Object key) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$d.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$d) o0).$init(self, key);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) key).booleanValue();
        return iA1;
    }

    /** c(Lh3/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$k.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$k) o0).$init(self, key, defaultValue);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.String.class);
        return key;
    }

    /** d(Lh3/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object d(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$l.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$l) o0).$init(self, key, defaultValue);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.util.Set.class);
        return key;
    }

    /** e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object e(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$j.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$j) o0).$init(self, key, defaultValue);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Long.class);
        return key;
    }

    /** f(Lh3/c;Ljava/util/Set;)V */
    public static void f(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$s.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$s) o0).$init(self, key, value);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** g(Lh3/c;Ljava/lang/Long;)V */
    public static void g(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$q.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$q) o0).$init(self, key, value);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** h()Lkotlin/jvm/functions/Function1; */
    public static Object getStorageChangedBlock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j3.PreferencesAdapterBootstrapDecorator) self).storageChangedBlock;
        return o0;
    }

    /** i(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e; */
    public static Object i(Object self, Object key, Object defaultValue, Object converter) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.f(converter, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$f.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$f) o0).$init(self, key, defaultValue, converter);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.t4.Countable.class);
        return key;
    }

    /** j(Lh3/c;Lt4/e$a;)Lt4/e; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.PreferencesAdapter$a.a(self, arg1, arg2);
        return arg1;
    }

    /** k(Lh3/c;Lt4/e$a;)Lh3/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.PreferencesAdapter$a.c(self, arg1, arg2);
        return arg1;
    }

    /** l()Ljava/util/Set; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$i.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$i) o0).$init(self);
        o0 = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** m(Lh3/c;Lkotlin/jvm/functions/Function1;)Lh3/a; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.r3.PreferencesAdapter$a.b(self, arg1, arg2);
        return arg1;
    }

    /** n(Lh3/c;Ljava/lang/Integer;)V */
    public static void n(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$o.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$o) o0).$init(self, key, value);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object o(Object self, Object key, Object defaultValue, Object deserializer) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = "deserializer";
        api.kotlin.jvm.internal.Intrinsics.f(deserializer, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$h.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$h) o0).$init(self, key, defaultValue, deserializer);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return key;
    }

    /** p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object p(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$g.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$g) o0).$init(self, key, defaultValue);
        key = ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Integer.class);
        return key;
    }

    /** q(Lh3/c;Ljava/lang/Boolean;)V */
    public static void q(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$m.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$m) o0).$init(self, key, value);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** r(Lh3/c;Ljava/lang/String;)V */
    public static void r(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$r.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$r) o0).$init(self, key, value);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void s(Object self, Object key, Object value, Object serializer) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = "serializer";
        api.kotlin.jvm.internal.Intrinsics.f(serializer, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$p.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$p) o0).$init(self, key, value, serializer);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** t(Lh3/c;Lt4/e;)V */
    public static void t(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator$n.$allocate();
        ((api.j3.PreferencesAdapterBootstrapDecorator$n) o0).$init(self, key, value);
        ((api.j3.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** x(LB6/a;)Ljava/lang/Object; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.j3.PreferencesAdapterBootstrapDecorator) self).latch;
        ((api.p2.CountDownLatch) o0).a();
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        return arg1;
    }
}
