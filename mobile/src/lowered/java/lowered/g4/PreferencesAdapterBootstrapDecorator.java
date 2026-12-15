package lowered.g4;

/** PreferencesAdapterBootstrapDecorator.kt (g4.a) */
public final class PreferencesAdapterBootstrapDecorator {
    /** Lg4/a$c; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** Lo4/b; */
    public Object adapter;
    /** Lm3/k; */
    public Object latch;
    /** Lkotlin/jvm/functions/Function1; */
    public Object storageChangedBlock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g4.PreferencesAdapterBootstrapDecorator$c) o0).$init(o1);
        api.g4.PreferencesAdapterBootstrapDecorator.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.g4.PreferencesAdapterBootstrapDecorator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.g4.PreferencesAdapterBootstrapDecorator.e = o0;
        return;
    }

    /** <init>(Lo4/b;Lf4/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object adapter, Object bootstrapper, Object runBootstrap) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).adapter = adapter;
        o0 = api.m3.CountDownLatch.$allocate();
        i1 = 1;
        ((api.m3.CountDownLatch) o0).$init(i1);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).latch = o0;
        adapter = ((api.o4.PreferencesAdapter) adapter).e();
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).storageChangedBlock = adapter;
        adapter = api.g4.PreferencesAdapterBootstrapDecorator$b.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$b) adapter).$init(bootstrapper, self);
        ((api.kotlin.jvm.functions.Function1) runBootstrap).invoke(adapter);
        return;
    }

    /** <init>(Lo4/b;Lf4/a;Lm3/N;)V */
    public static void initialize$2(Object self, Object adapter, Object bootstrapper, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "adapter";
        api.kotlin.jvm.internal.Intrinsics.g(adapter, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.Intrinsics.g(bootstrapper, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$a.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$a) o0).$init(threading);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).$init$2(adapter, bootstrapper, o0);
        return;
    }

    /** u(Lg4/a;)Lo4/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.g4.PreferencesAdapterBootstrapDecorator) arg1).adapter;
        return arg1;
    }

    /** v()LC3/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.g4.PreferencesAdapterBootstrapDecorator.e;
        return o0;
    }

    /** w(Lg4/a;)Lm3/k; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.g4.PreferencesAdapterBootstrapDecorator) arg1).latch;
        return arg1;
    }

    /** a(Le4/c;Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$l.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$l) o0).$init(self, key, defaultValue);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.util.Set.class);
        return key;
    }

    /** b(Le4/c;Ljava/lang/Long;)V */
    public static void b(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$q.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$q) o0).$init(self, key, value);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object c(Object self, Object key, Object defaultValue, Object deserializer) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "deserializer";
        api.kotlin.jvm.internal.Intrinsics.g(deserializer, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$h.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$h) o0).$init(self, key, defaultValue, deserializer);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return key;
    }

    /** d(Le4/c;Lx5/e;)V */
    public static void d(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$n.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$n) o0).$init(self, key, value);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** e()Lkotlin/jvm/functions/Function1; */
    public static Object getStorageChangedBlock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g4.PreferencesAdapterBootstrapDecorator) self).storageChangedBlock;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$i.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$i) o0).$init(self);
        o0 = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
        return o0;
    }

    /** g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object g(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$j.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$j) o0).$init(self, key, defaultValue);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Long.class);
        return key;
    }

    /** h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object h(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$g.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$g) o0).$init(self, key, defaultValue);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Integer.class);
        return key;
    }

    /** i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object key, Object value, Object serializer) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "serializer";
        api.kotlin.jvm.internal.Intrinsics.g(serializer, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$p.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$p) o0).$init(self, key, value, serializer);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** j(Le4/c;Ljava/lang/String;)V */
    public static void j(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$r.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$r) o0).$init(self, key, value);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** k(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.b(self, arg1, arg2);
        return arg1;
    }

    /** l(Le4/c;)Z */
    public static int l(Object self, Object key) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$d.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$d) o0).$init(self, key);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) key).booleanValue();
        return iA1;
    }

    /** m(Le4/c;Ljava/lang/Boolean;)V */
    public static void m(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$m.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$m) o0).$init(self, key, value);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** n(Le4/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$k.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$k) o0).$init(self, key, defaultValue);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.String.class);
        return key;
    }

    /** o(Le4/c;Ljava/util/Set;)V */
    public static void o(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$s.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$s) o0).$init(self, key, value);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** p(Le4/c;Lx5/e$a;)Lx5/e; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.a(self, arg1, arg2);
        return arg1;
    }

    /** q(Le4/c;Lx5/e$a;)Le4/a; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.o4.PreferencesAdapter$a.c(self, arg1, arg2);
        return arg1;
    }

    /** r(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e; */
    public static Object r(Object self, Object key, Object defaultValue, Object converter) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$f.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$f) o0).$init(self, key, defaultValue, converter);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.x5.Countable.class);
        return key;
    }

    /** s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object s(Object self, Object key, Object defaultValue) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$e.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$e) o0).$init(self, key, defaultValue);
        key = ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        key = bridge.Runtime.cast(key, api.java.lang.Boolean.class);
        return key;
    }

    /** t(Le4/c;Ljava/lang/Integer;)V */
    public static void t(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator$o.$allocate();
        ((api.g4.PreferencesAdapterBootstrapDecorator$o) o0).$init(self, key, value);
        ((api.g4.PreferencesAdapterBootstrapDecorator) self).x(o0);
        return;
    }

    /** x(Lt7/a;)Ljava/lang/Object; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.g4.PreferencesAdapterBootstrapDecorator) self).latch;
        ((api.m3.CountDownLatch) o0).a();
        arg1 = ((api.t7.Functions$a) arg1).invoke();
        return arg1;
    }
}
