package lowered.g4;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt (g4.c) */
public final class UserFileSystemAdapterBootstrapDecoratorCommonImpl {
    /** Lg4/c$c; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Lq4/a; */
    public Object _adapter;
    /** Lm3/k; */
    public Object latch;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$c) o0).$init(o1);
        api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl.d = o0;
        return;
    }

    /** <init>(Lq4/a;Lf4/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object _adapter, Object bootstrapper, Object runBootstrap) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self)._adapter = _adapter;
        _adapter = api.m3.CountDownLatch.$allocate();
        i0 = 1;
        ((api.m3.CountDownLatch) _adapter).$init(i0);
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).latch = _adapter;
        _adapter = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$b.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$b) _adapter).$init(bootstrapper, self);
        ((api.kotlin.jvm.functions.Function1) runBootstrap).invoke(_adapter);
        return;
    }

    /** <init>(Lq4/a;Lf4/a;Lm3/N;)V */
    public static void initialize$2(Object self, Object _adapter, Object bootstrapper, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "_adapter";
        api.kotlin.jvm.internal.Intrinsics.g(_adapter, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.Intrinsics.g(bootstrapper, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$a.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$a) o0).$init(threading);
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).$init(_adapter, bootstrapper, o0);
        return;
    }

    /** w()LC3/n; */
    public static Object w() throws Throwable {
        Object o0 = null;
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl.d;
        return o0;
    }

    /** x(Lg4/c;)Lm3/k; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) arg1).latch;
        return arg1;
    }

    /** f(Ll4/e;)Ll4/e; */
    public static Object f(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$d.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$d) o0).$init(self, url);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.l4.Url.class);
        return url;
    }

    /** g(Ll4/e;)Ll4/e; */
    public static Object g(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$e.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$e) o0).$init(self, url);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.l4.Url.class);
        return url;
    }

    /** h(Ll4/e;[B)Z */
    public static int h(Object self, Object url, Object content) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "content";
        api.kotlin.jvm.internal.Intrinsics.g(content, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$m.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$m) o0).$init(self, url, content);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** j(Ll4/e;Ljava/lang/String;)Z */
    public static int j(Object self, Object url, Object content) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "content";
        api.kotlin.jvm.internal.Intrinsics.g(content, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$l.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$l) o0).$init(self, url, content);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** k(Ljava/lang/String;)Ll4/e; */
    public static Object k(Object self, Object absolutePath) throws Throwable {
        Object o0 = null;
        o0 = "absolutePath";
        api.kotlin.jvm.internal.Intrinsics.g(absolutePath, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$h.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$h) o0).$init(self, absolutePath);
        absolutePath = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        absolutePath = bridge.Runtime.cast(absolutePath, api.l4.Url.class);
        return absolutePath;
    }

    /** m(Ll4/e;)Z */
    public static int m(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$k.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$k) o0).$init(self, url);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** o(Ll4/e;)Z */
    public static int o(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$f.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$f) o0).$init(self, url);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** p(Ll4/e;)Ljava/lang/String; */
    public static Object p(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$i.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$i) o0).$init(self, url);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.java.lang.String.class);
        return url;
    }

    /** s()Ll4/e; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$g.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$g) o0).$init(self);
        o0 = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        o0 = bridge.Runtime.cast(o0, api.l4.Url.class);
        return o0;
    }

    /** t(Ll4/e;)Ljava/util/List; */
    public static Object t(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$j.$allocate();
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl$j) o0).$init(self, url);
        url = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).y(o0);
        url = bridge.Runtime.cast(url, api.java.util.List.class);
        return url;
    }

    /** y(Lt7/a;)Ljava/lang/Object; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).latch;
        ((api.m3.CountDownLatch) o0).a();
        arg1 = ((api.t7.Functions$a) arg1).invoke();
        return arg1;
    }

    /** z()Lq4/a; */
    public static Object get_adapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g4.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self)._adapter;
        return o0;
    }
}
