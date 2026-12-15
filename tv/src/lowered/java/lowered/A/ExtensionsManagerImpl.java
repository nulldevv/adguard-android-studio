package lowered.A;

/** ExtensionsManagerImpl.kt (A.h) */
public final class ExtensionsManagerImpl {
    /** LA/h$c; */
    public static Object s;
    /** LF2/n; */
    public static Object t;
    /** Landroid/content/Context; */
    public Object context;
    /** Lt1/n; */
    public Object storage;
    /** LI2/e; */
    public Object connectivityManager;
    /** Lt3/a; */
    public Object fsAdapter;
    /** Lp2/e; */
    public Object bus;
    /** LM/b; */
    public Object converter;
    /** LT2/a; */
    public Object httpClient;
    /** La3/c; */
    public Object jsonSerializer;
    /** Lp2/M; */
    public Object threading;
    /** Lm6/g; */
    public Object assistant;
    /** Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser; */
    public Object parser;
    /** Ljava/util/HashMap; */
    public Object downloadRulesTaskNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A.ExtensionsManagerImpl$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A.ExtensionsManagerImpl$c) o0).$init(o1);
        api.A.ExtensionsManagerImpl.s = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.A.ExtensionsManager$f.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.A.ExtensionsManagerImpl.t = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/n;LI2/e;Lt3/a;Lp2/e;LM/b;LT2/a;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object storage, Object connectivityManager, Object fsAdapter, Object bus, Object converter, Object httpClient, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.Intrinsics.f(connectivityManager, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.f(converter, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.f(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "userscripts";
        ((api.P2.BaseUpdatableModule) self).$init(o0, threading);
        ((api.A.ExtensionsManagerImpl) self).context = context;
        ((api.A.ExtensionsManagerImpl) self).storage = storage;
        ((api.A.ExtensionsManagerImpl) self).connectivityManager = connectivityManager;
        ((api.A.ExtensionsManagerImpl) self).fsAdapter = fsAdapter;
        ((api.A.ExtensionsManagerImpl) self).bus = bus;
        ((api.A.ExtensionsManagerImpl) self).converter = converter;
        ((api.A.ExtensionsManagerImpl) self).httpClient = httpClient;
        ((api.A.ExtensionsManagerImpl) self).jsonSerializer = jsonSerializer;
        ((api.A.ExtensionsManagerImpl) self).threading = threading;
        context = api.A.ExtensionsManagerImpl$e.e;
        context = api.m6.h.a(context);
        ((api.A.ExtensionsManagerImpl) self).assistant = context;
        context = api.com.adguard.corelibs.proxy.userscripts.UserscriptParser.$allocate();
        storage = api.A.g.$allocate();
        ((api.A.g) storage).$init(self);
        ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) context).$init(storage);
        ((api.A.ExtensionsManagerImpl) self).parser = context;
        context = ((api.p2.Threading) threading).getBackground();
        storage = api.A.ExtensionsManagerImpl$a.e;
        ((api.p2.WorkExecutor$O) context).a(storage);
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.A.ExtensionsManagerImpl) self).downloadRulesTaskNames = context;
        return;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.A.ExtensionsManagerImpl.t;
        return o0;
    }

    /** V1(LA/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void V1(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.A.ExtensionsManagerImpl.g2(arg1, arg2, arg3);
        return;
    }

    /** W1(LA/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LA/b$c; */
    public static Object W1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.A.ExtensionsManagerImpl) arg1).Y1(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** a2(LA/h;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lp2/r; */
    public static Object a2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.A.ExtensionsManagerImpl) arg1).Z1(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** g2(LA/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void g2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.t4.Urlizer.a;
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    i0 = ((api.t4.Urlizer) o0).h(arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = api.android.net.Uri.parse(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    arg1 = ((api.A.ExtensionsManagerImpl) arg1).fsAdapter;
                    arg1 = ((api.o3.FileSystemAdapter) arg1).d(o0);
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(arg3);
                        iA1 = 0;
                        arg2 = null;
                        i0 = 2;
                        api.y6.IOStreams.b(arg1, arg3, iA1, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.y6.Closeable.a(arg1, o1);
                    block = 14; continue;
                case 5:
                    arg2 = caughtError;
                case 6:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    arg3 = caughtError;
                    api.y6.Closeable.a(arg1, arg2);
                    throw (Throwable) arg3;
                case 8:
                    arg1 = api.java.io.IOException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to open local url ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.io.IOException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to parse local url ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    o2 = ((api.A.ExtensionsManagerImpl) arg1).httpClient;
                    o4 = api.T2.OutputStreamHttpResponseSink.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(arg3);
                    ((api.T2.OutputStreamHttpResponseSink) o4).$init(arg3);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = arg2;
                    arg1 = api.T2.HttpClient$a.d(o2, o3, o4, o5, i6, o7);
                    iA2 = ((api.T2.HttpResponse) arg1).c();
                    i0 = 200;
                    if (iA2 != i0) { block = 12; continue; }
                case 11:
                    o1 = arg1;
                case 12:
                    if (o1 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.T2.HttpResponse) o1).b();
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = ((api.T2.HttpResponse) o1).b();
                    ((api.java.io.IOException) arg1).$init$2(arg2);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.io.IOException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to download extension content from ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A()Z */
    public static int getExtensionsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.ExtensionsManagerImpl) self).storage;
                    o0 = ((api.t1.ExtensionsSettingsStorage) o0).A();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.A.ExtensionsManagerImpl) self).getAssistant();
                    i0 = ((api.A.ExtensionsManagerImpl$b) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** I0()Ljava/util/List; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.ExtensionsManagerImpl) self).getExtensions();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.A.Extension.class);
                    i3 = ((api.A.Extension) o3).b();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.A.ExtensionsManagerImpl) self).getExtensions();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.A.Extension.class);
                    i5 = ((api.A.Extension) o4).b();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o4 = ((api.A.Extension) o4).d();
                    o4 = ((api.A.ExtensionMeta) o4).getUrlForUpdate();
                    if (o4 == null) { block = 1; continue; }
                case 4:
                    i4 = api.V7.o.y(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 7:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 20; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.A.Extension.class);
                    o4 = ((api.A.Extension) o3).d();
                    o4 = ((api.A.ExtensionMeta) o4).getName();
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    o6 = ((api.A.Extension) o3).d();
                    o6 = ((api.A.ExtensionMeta) o6).getVersion();
                    if (o6 != null) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o7 = ((api.A.Extension) o3).d();
                    o7 = ((api.A.ExtensionMeta) o7).getDownloadUrl();
                    if (o7 != null) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    o3 = ((api.A.Extension) o3).d();
                    o3 = ((api.A.ExtensionMeta) o3).getUrlForUpdate();
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = api.A.ExtensionsManagerImpl$d.$allocate();
                    ((api.A.ExtensionsManagerImpl$d) o5).$init(o4, o6, o7, o3);
                case 18:
                    if (o5 == null) { block = 8; continue; }
                case 19:
                    ((api.java.util.Collection) o1).add(o5);
                    block = 8; continue;
                case 20:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A.ExtensionsManagerImpl$d.class);
                    o4 = api.A.ExtensionsManagerImpl$g.$allocate();
                    ((api.A.ExtensionsManagerImpl$g) o4).$init(self, o3, o0);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 21; continue;
                case 23:
                    o1 = api.A.ExtensionsManagerImpl$h.$allocate();
                    ((api.A.ExtensionsManagerImpl$h) o1).$init(o0);
                    o0 = api.n6.q.I0(o2, o1);
                    return o0;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.ExtensionsManagerImpl) self).X1();
        return o0;
    }

    /** X1()LQ/c; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A.ExtensionsManagerImpl) self).getExtensionsEnabled();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = ((api.A.ExtensionsManagerImpl) self).getExtensions();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A.Extension.class);
                    i4 = 0;
                    o4 = null;
                case 3:
                    try {
                        o5 = ((api.A.Extension) o3).d();
                        o5 = ((api.A.ExtensionMeta) o5).getName();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o5 = o4;
                case 6:
                    if (o5 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o4 = api.m6.Tuples$t.a(o3, o5);
                case 9:
                    if (o4 == null) { block = 1; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 11:
                    o1 = ((api.A.ExtensionsManagerImpl) self).converter;
                    o1 = ((api.M.ImpExDataConverter) o1).c(o2);
                    o2 = api.Q.ExtensionsSettingsImpExData.$allocate();
                    ((api.Q.ExtensionsSettingsImpExData) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** Y1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LA/b$c; */
    public static Object Y1(Object self, Object version, Object urlForUpdate, Object downloadUrl, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.ExtensionsManagerImpl.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(name);
                    o2 = " downloading";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(o1);
                    o1 = ((api.A.ExtensionsManagerImpl) self).parser;
                    version = api.g.UserscriptParserExtensions.a(o1, version, urlForUpdate);
                    i1 = 0;
                    o1 = null;
                    if (version != null) { block = 2; continue; }
                case 1:
                    version = api.A.ExtensionDownloader$c.$allocate();
                    downloadUrl = api.A.ExtensionDownloader$b.FileNotDownloaded;
                    ((api.A.ExtensionDownloader$c) version).$init(o1, downloadUrl, urlForUpdate);
                    return version;
                case 2:
                    urlForUpdate = api.java.lang.Boolean.FALSE;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.a(version, urlForUpdate);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    version = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) version).$init();
                    urlForUpdate = "No updates available for extension ";
                    ((api.java.lang.StringBuilder) version).append(urlForUpdate);
                    ((api.java.lang.StringBuilder) version).append(name);
                    version = ((api.java.lang.StringBuilder) version).$toString();
                    ((api.F2.Logger) o0).debug(version);
                    return o1;
                case 4:
                    urlForUpdate = api.java.lang.Boolean.TRUE;
                    api.kotlin.jvm.internal.Intrinsics.a(version, urlForUpdate);
                    iA1 = 2;
                    version = api.A.ExtensionsManagerImpl.a2(self, downloadUrl, o1, iA1, o1);
                    version = ((api.p2.Future) version).c();
                    version = bridge.Runtime.cast(version, api.A.ExtensionDownloader$c.class);
                    urlForUpdate = ((api.A.ExtensionDownloader$c) version).c();
                    ((api.F2.Logger) o0).debug(urlForUpdate);
                    urlForUpdate = ((api.A.ExtensionDownloader$c) version).b();
                    if (urlForUpdate == null) { block = 12; continue; }
                case 5:
                    iA2 = api.V7.o.y(urlForUpdate);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    urlForUpdate = ((api.A.ExtensionsManagerImpl) self).parser;
                    name = ((api.A.ExtensionDownloader$c) version).b();
                    i2 = 1;
                    o8 = api.g.UserscriptParserExtensions.b(urlForUpdate, downloadUrl, name, i2, o1);
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    return version;
                case 9:
                    o3 = api.A.Extension.n;
                    o4 = ((api.A.ExtensionsManagerImpl) self).jsonSerializer;
                    o7 = ((api.A.ExtensionDownloader$c) version).b();
                    l9 = api.java.lang.System.currentTimeMillis();
                    i6 = 1;
                    o5 = downloadUrl;
                    urlForUpdate = ((api.A.Extension$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (urlForUpdate != null) { block = 11; continue; }
                case 10:
                    version = "Can\'t create an extension from parameters";
                    ((api.F2.Logger) o0).debug(version);
                    return o1;
                case 11:
                    downloadUrl = ((api.A.ExtensionsManagerImpl) self).storage;
                    ((api.t1.ExtensionsSettingsStorage) downloadUrl).c(urlForUpdate);
                case 12:
                    return version;
            }
        }
    }

    /** Z1(Ljava/lang/String;Ljava/lang/String;)Lp2/r; */
    public static Object Z1(Object self, Object url, Object fallbackDomain) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.A.ExtensionsManagerImpl) self).downloadRulesTaskNames;
                        o0 = ((api.java.util.HashMap) o0).remove(url);
                        o0 = bridge.Runtime.cast(o0, api.p2.Future.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 4:
                    try {
                        o0 = api.A.ExtensionDownloader.$allocate();
                        o2 = ((api.A.ExtensionsManagerImpl) self).context;
                        o5 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                        o6 = ((api.A.ExtensionsManagerImpl) self).httpClient;
                        o1 = o0;
                        o3 = url;
                        o4 = fallbackDomain;
                        ((api.A.ExtensionDownloader) o1).$init(o2, o3, o4, o5, o6);
                        fallbackDomain = ((api.A.ExtensionsManagerImpl) self).threading;
                        fallbackDomain = ((api.p2.Threading) fallbackDomain).getBackground();
                        o1 = api.A.ExtensionsManagerImpl$f.$allocate();
                        ((api.A.ExtensionsManagerImpl$f) o1).$init(o0);
                        fallbackDomain = api.p2.WorkExecutor$P.a(fallbackDomain, o1);
                        o0 = ((api.A.ExtensionsManagerImpl) self).downloadRulesTaskNames;
                        ((api.java.util.Map) o0).put(url, fallbackDomain);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return fallbackDomain;
                case 6:
                    url = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) url;
            }
        }
    }

    /** b(Z)LA/f$a; */
    public static Object b(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.ExtensionsManager$a.$allocate();
                    o1 = ((api.A.ExtensionsManagerImpl) self).I0();
                    ((api.A.ExtensionsManager$a) o0).$init(o1);
                    i1 = ((api.A.ExtensionsManagerImpl) self).getExtensionsEnabled();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (fullFunctionalityAvailable == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** b2(Ljava/lang/String;Ljava/lang/String;Z)LA/a; */
    public static Object b2(Object self, Object url, Object fileName, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    url = ((api.A.ExtensionsManagerImpl) self).f2(url, fileName, enabled);
                    if (url == null) { block = 6; continue; }
                case 1:
                    fileName = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    fileName = ((api.o3.FileSystemAdapter) fileName).q();
                    oA3 = "files";
                    fileName = ((api.o3.Url) fileName).b(oA3);
                    o0 = "userscripts";
                    fileName = ((api.o3.Url) fileName).b(o0);
                    o1 = ((api.A.Extension) url).d();
                    o1 = ((api.A.ExtensionMeta) o1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ".meta";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    fileName = ((api.o3.Url) fileName).b(o1);
                    o1 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    o1 = ((api.o3.FileSystemAdapter) o1).q();
                    oA3 = ((api.o3.Url) o1).b(oA3);
                    oA3 = ((api.o3.Url) oA3).b(o0);
                    o0 = ((api.A.Extension) url).d();
                    o0 = ((api.A.ExtensionMeta) o0).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ".source";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA3 = ((api.o3.Url) oA3).b(o0);
                    o0 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    i0 = ((api.o3.FileSystemAdapter) o0).r(fileName);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    ((api.o3.FileSystemAdapter) o0).i(fileName);
                case 3:
                    o0 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    i0 = ((api.o3.FileSystemAdapter) o0).r(oA3);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    ((api.o3.FileSystemAdapter) o0).i(oA3);
                case 5:
                    o0 = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    o1 = ((api.A.Extension) url).e();
                    ((api.o3.FileSystemAdapter) o0).l(fileName, o1);
                    fileName = ((api.A.ExtensionsManagerImpl) self).fsAdapter;
                    o0 = ((api.A.Extension) url).f();
                    ((api.o3.FileSystemAdapter) fileName).l(oA3, o0);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    url = null;
                case 7:
                    return url;
            }
        }
    }

    /** c2()Ljava/util/List; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "adguard-extra";
        i1 = 1;
        o2 = "https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js";
        o0 = ((api.A.ExtensionsManagerImpl) self).b2(o2, o0, i1);
        o1 = "disable-amp";
        i2 = 0;
        o2 = null;
        o3 = "https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js";
        o1 = ((api.A.ExtensionsManagerImpl) self).b2(o3, o1, i2);
        o0 = new api.A.Extension[] {(api.A.Extension) o0, (api.A.Extension) o1};
        o0 = api.n6.q.r(o0);
        return o0;
    }

    /** d2()LA/h$b; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.ExtensionsManagerImpl) self).assistant;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.A.ExtensionsManagerImpl$b.class);
        return o0;
    }

    /** e2()Ljava/util/List; */
    public static Object getExtensions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.ExtensionsManagerImpl) self).storage;
                    o0 = ((api.t1.ExtensionsSettingsStorage) o0).b();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.A.ExtensionsManagerImpl) self).c2();
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.A.Extension.class);
                    o3 = ((api.A.ExtensionsManagerImpl) self).storage;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.t1.ExtensionsSettingsStorage$a.a(o3, o2, i6, i4, o5);
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** f2(Ljava/lang/String;Ljava/lang/String;Z)LA/a; */
    public static Object f2(Object self, Object url, Object fileName, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA3 = null;
        int i1 = 0, i6 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/preset/userscripts/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(fileName);
                    o3 = ".meta";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o8 = ((api.t4.AssetsProvider) o0).d(o1);
                    i1 = 0;
                    o1 = null;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    url = api.A.ExtensionsManagerImpl.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read meta for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(fileName);
                    fileName = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.Logger) url).warn(fileName);
                    return o1;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(fileName);
                    o2 = ".source";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o7 = ((api.t4.AssetsProvider) o0).d(o2);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    url = api.A.ExtensionsManagerImpl.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read source for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(fileName);
                    fileName = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.Logger) url).warn(fileName);
                    return o1;
                case 4:
                    o3 = api.A.Extension.n;
                    o4 = ((api.A.ExtensionsManagerImpl) self).jsonSerializer;
                    l9 = api.java.lang.System.currentTimeMillis();
                    o5 = url;
                    i6 = enabled;
                    url = ((api.A.Extension$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (url != null) { block = 6; continue; }
                case 5:
                    oA3 = api.A.ExtensionsManagerImpl.t;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to initialize preset extension \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(fileName);
                    fileName = "\'";
                    ((api.java.lang.StringBuilder) o0).append(fileName);
                    fileName = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) oA3).warn(fileName);
                case 6:
                    return url;
            }
        }
    }
}
