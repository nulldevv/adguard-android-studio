package lowered.j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt (j3.c) */
public final class UserFileSystemAdapterBootstrapDecoratorCommonImpl {
    /** Lj3/c$c; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lt3/a; */
    public Object _adapter;
    /** Lp2/j; */
    public Object latch;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$c) o0).$init(o1);
        api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl.c = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl.d = o0;
        return;
    }

    /** <init>(Lt3/a;Li3/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object _adapter, Object bootstrapper, Object runBootstrap) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self)._adapter = _adapter;
        _adapter = api.p2.CountDownLatch.$allocate();
        i0 = 1;
        ((api.p2.CountDownLatch) _adapter).$init(i0);
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).latch = _adapter;
        _adapter = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$b.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$b) _adapter).$init(bootstrapper, self);
        ((api.kotlin.jvm.functions.Function1) runBootstrap).invoke(_adapter);
        return;
    }

    /** <init>(Lt3/a;Li3/a;Lp2/M;)V */
    public static void initialize$2(Object self, Object _adapter, Object bootstrapper, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "_adapter";
        api.kotlin.jvm.internal.Intrinsics.f(_adapter, o0);
        o0 = "bootstrapper";
        api.kotlin.jvm.internal.Intrinsics.f(bootstrapper, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$a.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$a) o0).$init(threading);
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).$init(_adapter, bootstrapper, o0);
        return;
    }

    /** u()LF2/n; */
    public static Object u() throws Throwable {
        Object o0 = null;
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl.d;
        return o0;
    }

    /** v(Lj3/c;)Lp2/j; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) arg1).latch;
        return arg1;
    }

    /** g(Lo3/c;)Ljava/lang/String; */
    public static Object g(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$i.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$i) o0).$init(self, url);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.java.lang.String.class);
        return url;
    }

    /** i(Lo3/c;)Lo3/c; */
    public static Object i(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$e.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$e) o0).$init(self, url);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.o3.Url.class);
        return url;
    }

    /** j(Ljava/lang/String;)Lo3/c; */
    public static Object j(Object self, Object absolutePath) throws Throwable {
        Object o0 = null;
        o0 = "absolutePath";
        api.kotlin.jvm.internal.Intrinsics.f(absolutePath, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$h.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$h) o0).$init(self, absolutePath);
        absolutePath = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        absolutePath = bridge.Runtime.cast(absolutePath, api.o3.Url.class);
        return absolutePath;
    }

    /** l(Lo3/c;Ljava/lang/String;)Z */
    public static int l(Object self, Object url, Object content) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = "content";
        api.kotlin.jvm.internal.Intrinsics.f(content, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$l.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$l) o0).$init(self, url, content);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** m(Lo3/c;)Z */
    public static int m(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$k.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$k) o0).$init(self, url);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** n(Lo3/c;)Lo3/c; */
    public static Object n(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$d.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$d) o0).$init(self, url);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.o3.Url.class);
        return url;
    }

    /** o(Lo3/c;[B)Z */
    public static int o(Object self, Object url, Object content) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = "content";
        api.kotlin.jvm.internal.Intrinsics.f(content, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$m.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$m) o0).$init(self, url, content);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** p(Lo3/c;)Ljava/util/List; */
    public static Object p(Object self, Object url) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$j.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$j) o0).$init(self, url);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.java.util.List.class);
        return url;
    }

    /** q()Lo3/c; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$g.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$g) o0).$init(self);
        o0 = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        o0 = bridge.Runtime.cast(o0, api.o3.Url.class);
        return o0;
    }

    /** r(Lo3/c;)Z */
    public static int r(Object self, Object url) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$f.$allocate();
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl$f) o0).$init(self, url);
        url = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).w(o0);
        url = bridge.Runtime.cast(url, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) url).booleanValue();
        return iA1;
    }

    /** w(LB6/a;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self).latch;
        ((api.p2.CountDownLatch) o0).a();
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        return arg1;
    }

    /** x()Lt3/a; */
    public static Object get_adapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j3.UserFileSystemAdapterBootstrapDecoratorCommonImpl) self)._adapter;
        return o0;
    }
}
