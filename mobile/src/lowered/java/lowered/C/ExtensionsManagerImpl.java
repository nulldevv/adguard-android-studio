package lowered.C;

/** ExtensionsManagerImpl.kt (C.h) */
public final class ExtensionsManagerImpl {
    /** LC/h$c; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/n; */
    public Object storage;
    /** LF3/e; */
    public Object connectivityManager;
    /** Lq4/a; */
    public Object fsAdapter;
    /** Lm3/e; */
    public Object bus;
    /** LQ/b; */
    public Object converter;
    /** LQ3/a; */
    public Object httpClient;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/N; */
    public Object threading;
    /** Le7/g; */
    public Object assistant;
    /** Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser; */
    public Object parser;
    /** Ljava/util/HashMap; */
    public Object downloadRulesTaskNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C.ExtensionsManagerImpl$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C.ExtensionsManagerImpl$c) o0).$init(o1);
        api.C.ExtensionsManagerImpl.s = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.C.d.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.C.ExtensionsManagerImpl.t = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/n;LF3/e;Lq4/a;Lm3/e;LQ/b;LQ3/a;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object storage, Object connectivityManager, Object fsAdapter, Object bus, Object converter, Object httpClient, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.Intrinsics.g(connectivityManager, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.Intrinsics.g(converter, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "userscripts";
        ((api.M3.BaseUpdatableModule) self).$init(o0, threading);
        ((api.C.ExtensionsManagerImpl) self).context = context;
        ((api.C.ExtensionsManagerImpl) self).storage = storage;
        ((api.C.ExtensionsManagerImpl) self).connectivityManager = connectivityManager;
        ((api.C.ExtensionsManagerImpl) self).fsAdapter = fsAdapter;
        ((api.C.ExtensionsManagerImpl) self).bus = bus;
        ((api.C.ExtensionsManagerImpl) self).converter = converter;
        ((api.C.ExtensionsManagerImpl) self).httpClient = httpClient;
        ((api.C.ExtensionsManagerImpl) self).jsonSerializer = jsonSerializer;
        ((api.C.ExtensionsManagerImpl) self).threading = threading;
        context = api.C.ExtensionsManagerImpl$e.e;
        context = api.e7.h.b(context);
        ((api.C.ExtensionsManagerImpl) self).assistant = context;
        context = api.com.adguard.corelibs.proxy.userscripts.UserscriptParser.$allocate();
        storage = api.C.g.$allocate();
        ((api.C.g) storage).$init(self);
        ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) context).$init(storage);
        ((api.C.ExtensionsManagerImpl) self).parser = context;
        context = ((api.m3.Threading) threading).getBackground();
        storage = api.C.ExtensionsManagerImpl$a.e;
        ((api.m3.WorkExecutor$P) context).d(storage);
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.C.ExtensionsManagerImpl) self).downloadRulesTaskNames = context;
        return;
    }

    /** C7(LC/h;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lm3/s; */
    public static Object C7(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    arg1 = ((api.C.ExtensionsManagerImpl) arg1).o7(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** O2(LC/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/b$c; */
    public static Object O2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.C.ExtensionsManagerImpl) arg1).N6(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** S2(LC/h;)Lm3/e; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.C.ExtensionsManagerImpl) arg1).bus;
        return arg1;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.C.ExtensionsManagerImpl.t;
        return o0;
    }

    /** e2(LC/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void e2(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.C.ExtensionsManagerImpl.zb(arg1, arg2, arg3);
        return;
    }

    /** zb(LC/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void zb(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.x5.Urlizer.a;
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    i0 = ((api.x5.Urlizer) o0).h(arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = api.android.net.Uri.parse(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    arg1 = ((api.C.ExtensionsManagerImpl) arg1).fsAdapter;
                    arg1 = ((api.l4.FileSystemAdapter) arg1).c(o0);
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(arg3);
                        iA1 = 0;
                        arg2 = null;
                        i0 = 2;
                        api.q7.IOStreams.b(arg1, arg3, iA1, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.Closeable.a(arg1, o1);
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
                    api.q7.Closeable.a(arg1, arg2);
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
                    o2 = ((api.C.ExtensionsManagerImpl) arg1).httpClient;
                    o4 = api.Q3.OutputStreamHttpResponseSink.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.Q3.OutputStreamHttpResponseSink) o4).$init(arg3);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = arg2;
                    arg1 = api.Q3.HttpClient$a.d(o2, o3, o4, o5, i6, o7);
                    iA2 = ((api.Q3.HttpResponse) arg1).c();
                    i0 = 200;
                    if (iA2 != i0) { block = 12; continue; }
                case 11:
                    o1 = arg1;
                case 12:
                    if (o1 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.Q3.HttpResponse) o1).b();
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = ((api.Q3.HttpResponse) o1).b();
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

    /** A5(LU/c;)V */
    public static void A5(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.U.ExtensionsSettingsImpExData) params).getExtensionsEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.C.ExtensionsManagerImpl) self).getExtensionsEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.C.ExtensionsManagerImpl) self).setExtensionsEnabled(i0);
                case 3:
                    params = ((api.U.ExtensionsSettingsImpExData) params).getExtensions();
                    if (params == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o0 = api.f7.q.Z0(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    ((api.C.ExtensionsManagerImpl) self).Ab(o1);
                    block = 5; continue;
                case 7:
                    params = ((api.java.lang.Iterable) params).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) params).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) params).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.C.Extension.class);
                    o1 = ((api.C.ExtensionsManagerImpl) self).storage;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.E1.ExtensionsSettingsStorage$a.a(o1, o0, i4, i2, o3);
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** Aa(LC/i;)V */
    public static void Aa(Object self, Object extensionsSettingsFromLink) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extensionsSettingsFromLink";
                    api.kotlin.jvm.internal.Intrinsics.g(extensionsSettingsFromLink, o0);
                    o0 = ((api.C.ExtensionsSettingsFromLink) extensionsSettingsFromLink).b();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.C.ExtensionsManagerImpl) self).getExtensionsEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.C.ExtensionsManagerImpl) self).setExtensionsEnabled(i0);
                case 3:
                    extensionsSettingsFromLink = ((api.C.ExtensionsSettingsFromLink) extensionsSettingsFromLink).a();
                    if (extensionsSettingsFromLink == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o0 = api.f7.q.Z0(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    ((api.C.ExtensionsManagerImpl) self).Ab(o1);
                    block = 5; continue;
                case 7:
                    extensionsSettingsFromLink = ((api.java.lang.Iterable) extensionsSettingsFromLink).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) extensionsSettingsFromLink).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) extensionsSettingsFromLink).next();
                    o0 = bridge.Runtime.cast(o0, api.C.Extension.class);
                    o1 = ((api.C.ExtensionsManagerImpl) self).storage;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.E1.ExtensionsSettingsStorage$a.a(o1, o0, i4, i2, o3);
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** Ab(LC/a;)V */
    public static void Ab(Object self, Object extension) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.ExtensionsManagerImpl) self).storage;
        ((api.E1.ExtensionsSettingsStorage) o0).g0(extension);
        extension = ((api.C.Extension) extension).d();
        extension = ((api.C.ExtensionMeta) extension).getName();
        api.com.adguard.corelibs.proxy.userscripts.GmStorage.deleteValues(extension);
        return;
    }

    /** Bb()V */
    public static void Bb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C.ExtensionsManagerImpl) self).getAssistant();
        i0 = ((api.C.ExtensionsManagerImpl$b) o0).a();
        ((api.C.ExtensionsManagerImpl) self).setExtensionsEnabled(i0);
        return;
    }

    /** E4(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/d$c; */
    public static Object E4(Object self, Object arg1, Object downloadUrl, Object oldMetaJson) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.C.ExtensionsManagerImpl.t;
                    o1 = "Request \'process extension source\' received";
                    ((api.C3.Logger) o0).info(o1);
                case 1:
                    try {
                        o0 = ((api.C.ExtensionsManagerImpl) self).parser;
                        if (downloadUrl == null) { block = 3; continue; }
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        block = 4; continue;
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o7 = ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) o0).makeMetaJson(downloadUrl, arg1, oldMetaJson, i1);
                        o2 = api.C.Extension.n;
                        o3 = ((api.C.ExtensionsManagerImpl) self).jsonSerializer;
                        api.kotlin.jvm.internal.Intrinsics.d(o7);
                        l8 = api.java.lang.System.currentTimeMillis();
                        i4 = 0;
                        o4 = null;
                        i5 = 1;
                        o6 = arg1;
                        arg1 = ((api.C.Extension$a) o2).b(o3, o4, i5, o6, o7, l8);
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    downloadUrl = api.C.ExtensionsManagerImpl.t;
                    oldMetaJson = "Exception while trying to parse an extension from source";
                    ((api.C3.Logger) downloadUrl).warn(oldMetaJson, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = api.C.ExtensionsManager$c$b.a;
                    return arg1;
                case 9:
                    downloadUrl = ((api.C.Extension) arg1).d();
                    downloadUrl = ((api.C.ExtensionMeta) downloadUrl).getName();
                    if (downloadUrl != null) { block = 11; continue; }
                case 10:
                    downloadUrl = "";
                case 11:
                    oldMetaJson = api.N8.Charsets.b;
                    downloadUrl = ((api.java.lang.String) downloadUrl).getBytes(oldMetaJson);
                    oldMetaJson = "getBytes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(downloadUrl, oldMetaJson);
                    iA2 = java.lang.reflect.Array.getLength(downloadUrl);
                    iA3 = 240;
                    if (iA2 <= iA3) { block = 13; continue; }
                case 12:
                    arg1 = api.C.ExtensionsManager$c$a.a;
                    return arg1;
                case 13:
                    downloadUrl = api.C.ExtensionsManager$c$c.$allocate();
                    ((api.C.ExtensionsManager$c$c) downloadUrl).$init(arg1);
                    return downloadUrl;
                case 14:
                    arg1 = api.C.ExtensionsManagerImpl.t;
                    downloadUrl = "Unsupported user style found";
                    ((api.C3.Logger) arg1).info(downloadUrl);
                    arg1 = api.C.ExtensionsManager$c$d.a;
                    return arg1;
            }
        }
    }

    /** I7()Ljava/util/List; */
    public static Object I7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "adguard-extra";
        i1 = 1;
        o2 = "https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js";
        o0 = ((api.C.ExtensionsManagerImpl) self).xb(o2, o0, i1);
        o1 = "disable-amp";
        i2 = 0;
        o2 = null;
        o3 = "https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js";
        o1 = ((api.C.ExtensionsManagerImpl) self).xb(o3, o1, i2);
        o0 = new api.C.Extension[] {(api.C.Extension) o0, (api.C.Extension) o1};
        o0 = api.f7.q.r(o0);
        return o0;
    }

    /** Ka()V */
    public static void Ka(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    o1 = ((api.C.Extension) o1).d();
                    o1 = ((api.C.ExtensionMeta) o1).getName();
                    api.com.adguard.corelibs.proxy.userscripts.GmStorage.deleteValues(o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.C.ExtensionsManagerImpl) self).storage;
                    ((api.E1.ExtensionsSettingsStorage) o0).a();
                    ((api.C.ExtensionsManagerImpl) self).Bb();
                    return;
            }
        }
    }

    /** M0(LC/a;Z)V */
    public static void M0(Object self, Object extension, int enabled) throws Throwable {
        Object o0 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.C.ExtensionsManagerImpl) self).storage;
        ((api.E1.ExtensionsSettingsStorage) o0).M0(extension, enabled);
        return;
    }

    /** M8(Z)V */
    public static void setExtensionsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.C.ExtensionsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.ExtensionsSettingsStorage) o0).e(oA1);
        return;
    }

    /** N6(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/b$c; */
    public static Object N6(Object self, Object version, Object urlForUpdate, Object downloadUrl, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C.ExtensionsManagerImpl.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(name);
                    o2 = " downloading";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o1 = ((api.C.ExtensionsManagerImpl) self).parser;
                    version = api.g.UserscriptParserExtensions.a(o1, version, urlForUpdate);
                    i1 = 0;
                    o1 = null;
                    if (version != null) { block = 2; continue; }
                case 1:
                    version = api.C.ExtensionDownloader$c.$allocate();
                    downloadUrl = api.C.ExtensionDownloader$b.FileNotDownloaded;
                    ((api.C.ExtensionDownloader$c) version).$init(o1, downloadUrl, urlForUpdate);
                    return version;
                case 2:
                    urlForUpdate = api.java.lang.Boolean.FALSE;
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(version, urlForUpdate);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    version = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) version).$init();
                    urlForUpdate = "No updates available for extension ";
                    ((api.java.lang.StringBuilder) version).append(urlForUpdate);
                    ((api.java.lang.StringBuilder) version).append(name);
                    version = ((api.java.lang.StringBuilder) version).$toString();
                    ((api.C3.Logger) o0).debug(version);
                    return o1;
                case 4:
                    urlForUpdate = api.java.lang.Boolean.TRUE;
                    api.kotlin.jvm.internal.Intrinsics.b(version, urlForUpdate);
                    iA1 = 2;
                    version = api.C.ExtensionsManagerImpl.C7(self, downloadUrl, o1, iA1, o1);
                    version = ((api.m3.Future) version).c();
                    version = bridge.Runtime.cast(version, api.C.ExtensionDownloader$c.class);
                    urlForUpdate = ((api.C.ExtensionDownloader$c) version).c();
                    ((api.C3.Logger) o0).debug(urlForUpdate);
                    urlForUpdate = ((api.C.ExtensionDownloader$c) version).b();
                    if (urlForUpdate == null) { block = 12; continue; }
                case 5:
                    iA2 = api.N8.o.y(urlForUpdate);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    urlForUpdate = ((api.C.ExtensionsManagerImpl) self).parser;
                    name = ((api.C.ExtensionDownloader$c) version).b();
                    i2 = 1;
                    o8 = api.g.UserscriptParserExtensions.b(urlForUpdate, downloadUrl, name, i2, o1);
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    return version;
                case 9:
                    o3 = api.C.Extension.n;
                    o4 = ((api.C.ExtensionsManagerImpl) self).jsonSerializer;
                    o7 = ((api.C.ExtensionDownloader$c) version).b();
                    l9 = api.java.lang.System.currentTimeMillis();
                    i6 = 1;
                    o5 = downloadUrl;
                    urlForUpdate = ((api.C.Extension$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (urlForUpdate != null) { block = 11; continue; }
                case 10:
                    version = "Can\'t create an extension from parameters";
                    ((api.C3.Logger) o0).debug(version);
                    return o1;
                case 11:
                    downloadUrl = ((api.C.ExtensionsManagerImpl) self).storage;
                    ((api.E1.ExtensionsSettingsStorage) downloadUrl).o1(urlForUpdate);
                case 12:
                    return version;
            }
        }
    }

    /** O3(LC/a;I)V */
    public static void O3(Object self, Object extension, int idx) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = -1;
                    if (idx == i1) { block = 2; continue; }
                case 1:
                    if (i0 > idx) { block = 3; continue; }
                case 2:
                    idx = i0;
                case 3:
                    o0 = ((api.C.ExtensionsManagerImpl) self).storage;
                    ((api.E1.ExtensionsSettingsStorage) o0).c(extension, idx);
                    return;
            }
        }
    }

    /** R8(Ljava/lang/String;)Z */
    public static int R8(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    o2 = ((api.C.Extension) o2).d();
                    o2 = ((api.C.ExtensionMeta) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, name);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    name = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** T9(Ljava/lang/String;Ljava/lang/String;Z)LC/a; */
    public static Object T9(Object self, Object url, Object fileName, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    url = ((api.C.ExtensionsManagerImpl) self).xb(url, fileName, enabled);
                    if (url == null) { block = 6; continue; }
                case 1:
                    fileName = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    fileName = ((api.l4.FileSystemAdapter) fileName).s();
                    oA3 = "files";
                    fileName = ((api.l4.Url) fileName).b(oA3);
                    o0 = "userscripts";
                    fileName = ((api.l4.Url) fileName).b(o0);
                    o1 = ((api.C.Extension) url).d();
                    o1 = ((api.C.ExtensionMeta) o1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ".meta";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    fileName = ((api.l4.Url) fileName).b(o1);
                    o1 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    o1 = ((api.l4.FileSystemAdapter) o1).s();
                    oA3 = ((api.l4.Url) o1).b(oA3);
                    oA3 = ((api.l4.Url) oA3).b(o0);
                    o0 = ((api.C.Extension) url).d();
                    o0 = ((api.C.ExtensionMeta) o0).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ".source";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA3 = ((api.l4.Url) oA3).b(o0);
                    o0 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    i0 = ((api.l4.FileSystemAdapter) o0).o(fileName);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) o0).g(fileName);
                case 3:
                    o0 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    i0 = ((api.l4.FileSystemAdapter) o0).o(oA3);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    ((api.l4.FileSystemAdapter) o0).g(oA3);
                case 5:
                    o0 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    o1 = ((api.C.Extension) url).e();
                    ((api.l4.FileSystemAdapter) o0).j(fileName, o1);
                    fileName = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                    o0 = ((api.C.Extension) url).f();
                    ((api.l4.FileSystemAdapter) fileName).j(oA3, o0);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    url = null;
                case 7:
                    return url;
            }
        }
    }

    /** U8()Ljava/util/List; */
    public static Object getExtensions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.ExtensionsManagerImpl) self).storage;
                    o0 = ((api.E1.ExtensionsSettingsStorage) o0).b();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.C.ExtensionsManagerImpl) self).fa();
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    o3 = ((api.C.ExtensionsManagerImpl) self).storage;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.E1.ExtensionsSettingsStorage$a.a(o3, o2, i6, i4, o5);
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** V0()Z */
    public static int getExtensionsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.ExtensionsManagerImpl) self).storage;
                    o0 = ((api.E1.ExtensionsSettingsStorage) o0).V0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C.ExtensionsManagerImpl) self).getAssistant();
                    i0 = ((api.C.ExtensionsManagerImpl$b) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** X9(LC/a;)V */
    public static void X9(Object self, Object extension) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.C.ExtensionsManagerImpl) self).storage;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.E1.ExtensionsSettingsStorage$a.a(o0, extension, i3, i1, o2);
        return;
    }

    /** b(Z)LC/d$d; */
    public static Object b(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C.ExtensionsManager$d.$allocate();
                    o1 = ((api.C.ExtensionsManagerImpl) self).z5();
                    ((api.C.ExtensionsManager$d) o0).$init(o1);
                    i1 = ((api.C.ExtensionsManagerImpl) self).getExtensionsEnabled();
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

    /** fa()Ljava/util/List; */
    public static Object fa(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "adguard-extra";
        i1 = 1;
        o2 = "https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js";
        o0 = ((api.C.ExtensionsManagerImpl) self).T9(o2, o0, i1);
        o1 = "disable-amp";
        i2 = 0;
        o2 = null;
        o3 = "https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js";
        o1 = ((api.C.ExtensionsManagerImpl) self).T9(o3, o1, i2);
        o0 = new api.C.Extension[] {(api.C.Extension) o0, (api.C.Extension) o1};
        o0 = api.f7.q.r(o0);
        return o0;
    }

    /** g0(LC/a;)I */
    public static int g0(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    o2 = ((api.C.Extension) o2).d();
                    o2 = ((api.C.ExtensionMeta) o2).getName();
                    o3 = ((api.C.Extension) extension).d();
                    o3 = ((api.C.ExtensionMeta) o3).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = -1;
                case 6:
                    ((api.C.ExtensionsManagerImpl) self).Ab(extension);
                    return i1;
            }
        }
    }

    /** i4(LC/a;)V */
    public static void i4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.C.ExtensionsManagerImpl.t;
                    o1 = "Request \'reinstall extension\' received";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = ((api.C.ExtensionsManagerImpl) self).connectivityManager;
                    o1 = ((api.F3.ConnectivityManager) o1).getConnectivityState();
                    o1 = ((api.F3.ConnectivityState$f) o1).a();
                    o2 = api.F3.InternetState.Available;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    arg1 = ((api.C.ExtensionsManagerImpl) self).bus;
                    o1 = api.C.ExtensionsManager$b.a;
                    o2 = api.C.ExtensionsManager$b.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) arg1).a(o2, o1);
                    arg1 = "No internet, skipping reinstall extension";
                    ((api.C3.Logger) o0).info(arg1);
                    return;
                case 2:
                    o1 = ((api.C.Extension) arg1).d();
                    o1 = ((api.C.ExtensionMeta) o1).getName();
                    api.com.adguard.corelibs.proxy.userscripts.GmStorage.deleteValues(o1);
                    arg1 = ((api.C.Extension) arg1).d();
                    arg1 = ((api.C.ExtensionMeta) arg1).getDownloadUrl();
                    if (arg1 == null) { block = 17; continue; }
                case 3:
                    i1 = api.android.webkit.URLUtil.isNetworkUrl(arg1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    arg1 = ((api.C.ExtensionsManagerImpl) self).y9(arg1);
                    i1 = (arg1 instanceof api.C.ExtensionsManager$a$b ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o1 = api.C.ExtensionsManager$a$a.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o1);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = api.C.ExtensionsManager$a$d.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = "Failed to reinstall the extension";
                    ((api.C3.Logger) o0).warn(arg1);
                    block = 16; continue;
                case 14:
                    i1 = (arg1 instanceof api.C.ExtensionsManager$a$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = "Extension successfully reinstalled";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.C.ExtensionsManagerImpl) self).storage;
                    arg1 = bridge.Runtime.cast(arg1, api.C.ExtensionsManager$a$c.class);
                    arg1 = ((api.C.ExtensionsManager$a$c) arg1).a();
                    ((api.E1.ExtensionsSettingsStorage) o0).o1(arg1);
                case 16:
                    return;
                case 17:
                    arg1 = "No download url, skipping download";
                    ((api.C3.Logger) o0).info(arg1);
                    return;
            }
        }
    }

    /** m9(Ljava/lang/String;)V */
    public static void m9(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.C.ExtensionsManagerImpl) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.C.ExtensionsManagerImpl$i.$allocate();
        ((api.C.ExtensionsManagerImpl$i) o1).$init(self, url);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.U.ExtensionsSettingsImpExData.class);
        ((api.C.ExtensionsManagerImpl) self).A5(arg1);
        return;
    }

    /** o1(LC/a;)V */
    public static void o1(Object self, Object extension) throws Throwable {
        Object o0 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.C.ExtensionsManagerImpl) self).storage;
        ((api.E1.ExtensionsSettingsStorage) o0).o1(extension);
        return;
    }

    /** o7(Ljava/lang/String;Ljava/lang/String;)Lm3/s; */
    public static Object o7(Object self, Object url, Object fallbackDomain) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.C.ExtensionsManagerImpl) self).downloadRulesTaskNames;
                        o0 = ((api.java.util.HashMap) o0).remove(url);
                        o0 = bridge.Runtime.cast(o0, api.m3.Future.class);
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
                        o0 = api.C.ExtensionDownloader.$allocate();
                        o2 = ((api.C.ExtensionsManagerImpl) self).context;
                        o5 = ((api.C.ExtensionsManagerImpl) self).fsAdapter;
                        o6 = ((api.C.ExtensionsManagerImpl) self).httpClient;
                        o1 = o0;
                        o3 = url;
                        o4 = fallbackDomain;
                        ((api.C.ExtensionDownloader) o1).$init(o2, o3, o4, o5, o6);
                        fallbackDomain = ((api.C.ExtensionsManagerImpl) self).threading;
                        fallbackDomain = ((api.m3.Threading) fallbackDomain).getBackground();
                        o1 = api.C.ExtensionsManagerImpl$f.$allocate();
                        ((api.C.ExtensionsManagerImpl$f) o1).$init(o0);
                        fallbackDomain = api.m3.WorkExecutor$Q.a(fallbackDomain, o1);
                        o0 = ((api.C.ExtensionsManagerImpl) self).downloadRulesTaskNames;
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

    /** s6()LU/c; */
    public static Object s6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C.ExtensionsManagerImpl) self).getExtensionsEnabled();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    i4 = 0;
                    o4 = null;
                case 3:
                    try {
                        o5 = ((api.C.Extension) o3).d();
                        o5 = ((api.C.ExtensionMeta) o5).getName();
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
                    o4 = api.e7.Tuples$t.a(o3, o5);
                case 9:
                    if (o4 == null) { block = 1; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 11:
                    o1 = ((api.C.ExtensionsManagerImpl) self).converter;
                    o1 = ((api.Q.ImpExDataConverter) o1).d(o2);
                    o2 = api.U.ExtensionsSettingsImpExData.$allocate();
                    ((api.U.ExtensionsSettingsImpExData) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.ExtensionsManagerImpl) self).s6();
        return o0;
    }

    /** wb()LC/h$b; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.ExtensionsManagerImpl) self).assistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C.ExtensionsManagerImpl$b.class);
        return o0;
    }

    /** xb(Ljava/lang/String;Ljava/lang/String;Z)LC/a; */
    public static Object xb(Object self, Object url, Object fileName, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA3 = null;
        int i1 = 0, i6 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/preset/userscripts/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(fileName);
                    o3 = ".meta";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o8 = ((api.x5.AssetsProvider) o0).d(o1);
                    i1 = 0;
                    o1 = null;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    url = api.C.ExtensionsManagerImpl.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read meta for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(fileName);
                    fileName = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.Logger) url).warn(fileName);
                    return o1;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(fileName);
                    o2 = ".source";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o7 = ((api.x5.AssetsProvider) o0).d(o2);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    url = api.C.ExtensionsManagerImpl.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read source for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(fileName);
                    fileName = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.Logger) url).warn(fileName);
                    return o1;
                case 4:
                    o3 = api.C.Extension.n;
                    o4 = ((api.C.ExtensionsManagerImpl) self).jsonSerializer;
                    l9 = api.java.lang.System.currentTimeMillis();
                    o5 = url;
                    i6 = enabled;
                    url = ((api.C.Extension$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (url != null) { block = 6; continue; }
                case 5:
                    oA3 = api.C.ExtensionsManagerImpl.t;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to initialize preset extension \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(fileName);
                    fileName = "\'";
                    ((api.java.lang.StringBuilder) o0).append(fileName);
                    fileName = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) oA3).warn(fileName);
                case 6:
                    return url;
            }
        }
    }

    /** y9(Ljava/lang/String;)LC/d$a; */
    public static Object y9(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o0 = api.C.ExtensionsManagerImpl.C7(self, url, o1, i0, o1);
                    o0 = ((api.m3.Future) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.C.ExtensionDownloader$c.class);
                    o2 = api.C.ExtensionsManagerImpl.t;
                    o3 = api.C.ExtensionsManagerImpl$j.$allocate();
                    ((api.C.ExtensionsManagerImpl$j) o3).$init(o0);
                    ((api.C3.Logger) o2).o(o3);
                    o2 = ((api.C.ExtensionDownloader$c) o0).b();
                    if (o2 == null) { block = 4; continue; }
                case 1:
                    i2 = api.N8.o.y(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.C.ExtensionDownloader$c) o0).b();
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    ((api.C.ExtensionsManagerImpl) self).yb(url);
                    o6 = o1;
                case 5:
                    if (o6 == null) { block = 12; continue; }
                case 6:
                    try {
                        o0 = ((api.C.ExtensionsManagerImpl) self).parser;
                        i2 = 1;
                        o7 = ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) o0).makeMetaJson(url, o6, o1, i2);
                        if (o7 != null) { block = 8; continue; }
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        block = 12; continue;
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o7);
                        o2 = api.C.Extension.n;
                        o3 = ((api.C.ExtensionsManagerImpl) self).jsonSerializer;
                        l8 = api.java.lang.System.currentTimeMillis();
                        i5 = 1;
                        o4 = url;
                        o1 = ((api.C.Extension$a) o2).b(o3, o4, i5, o6, o7, l8);
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    o0 = caughtError;
                    o1 = api.C.ExtensionsManagerImpl.t;
                    o2 = "Exception while trying to parse an extension";
                    ((api.C3.Logger) o1).warn(o2, o0);
                    ((api.C.ExtensionsManagerImpl) self).yb(url);
                    url = api.C.ExtensionsManager$a$a.a;
                    return url;
                case 11:
                    o0 = api.C.ExtensionsManagerImpl.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported user style for extension at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(url);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    ((api.C.ExtensionsManagerImpl) self).yb(url);
                    url = api.C.ExtensionsManager$a$d.a;
                    return url;
                case 12:
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    ((api.C.ExtensionsManagerImpl) self).yb(url);
                    url = api.C.ExtensionsManager$a$a.a;
                    return url;
                case 14:
                    url = ((api.C.Extension) o1).d();
                    url = ((api.C.ExtensionMeta) url).getName();
                    if (url != null) { block = 16; continue; }
                case 15:
                    url = "";
                case 16:
                    o0 = api.N8.Charsets.b;
                    url = ((api.java.lang.String) url).getBytes(o0);
                    o0 = "getBytes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    iA1 = java.lang.reflect.Array.getLength(url);
                    i0 = 240;
                    if (iA1 <= i0) { block = 18; continue; }
                case 17:
                    url = api.C.ExtensionsManager$a$b.a;
                    return url;
                case 18:
                    url = api.C.ExtensionsManager$a$c.$allocate();
                    ((api.C.ExtensionsManager$a$c) url).$init(o1);
                    return url;
            }
        }
    }

    /** yb(Ljava/lang/String;)V */
    public static void yb(Object self, Object url) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.C.ExtensionsManagerImpl) self).downloadRulesTaskNames;
                        ((api.java.util.HashMap) o0).remove(url);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    url = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) url;
            }
        }
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.C.Extension.class);
                    i5 = ((api.C.Extension) o4).b();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o4 = ((api.C.Extension) o4).d();
                    o4 = ((api.C.ExtensionMeta) o4).getUrlForUpdate();
                    if (o4 == null) { block = 1; continue; }
                case 4:
                    i4 = api.N8.o.y(o4);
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
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    o4 = ((api.C.Extension) o3).d();
                    o4 = ((api.C.ExtensionMeta) o4).getName();
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    o6 = ((api.C.Extension) o3).d();
                    o6 = ((api.C.ExtensionMeta) o6).getVersion();
                    if (o6 != null) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o7 = ((api.C.Extension) o3).d();
                    o7 = ((api.C.ExtensionMeta) o7).getDownloadUrl();
                    if (o7 != null) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    o3 = ((api.C.Extension) o3).d();
                    o3 = ((api.C.ExtensionMeta) o3).getUrlForUpdate();
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = api.C.ExtensionsManagerImpl$d.$allocate();
                    ((api.C.ExtensionsManagerImpl$d) o5).$init(o4, o6, o7, o3);
                case 18:
                    if (o5 == null) { block = 8; continue; }
                case 19:
                    ((api.java.util.Collection) o1).add(o5);
                    block = 8; continue;
                case 20:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C.ExtensionsManagerImpl$d.class);
                    o4 = api.C.ExtensionsManagerImpl$g.$allocate();
                    ((api.C.ExtensionsManagerImpl$g) o4).$init(self, o3, o0);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 21; continue;
                case 23:
                    o1 = api.C.ExtensionsManagerImpl$h.$allocate();
                    ((api.C.ExtensionsManagerImpl$h) o1).$init(o0);
                    o0 = api.f7.q.I0(o2, o1);
                    return o0;
            }
        }
    }

    /** z5()Ljava/util/List; */
    public static Object z5(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.ExtensionsManagerImpl) self).getExtensions();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    i3 = ((api.C.Extension) o3).b();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }
}
