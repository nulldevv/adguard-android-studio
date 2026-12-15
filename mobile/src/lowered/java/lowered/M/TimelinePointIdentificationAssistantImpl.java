package lowered.M;

/** TimelinePointIdentificationAssistantImpl.kt (M.h) */
public final class TimelinePointIdentificationAssistantImpl {
    /** LM/h$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Lr4/b; */
    public Object zipperFactory;
    /** LX3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M.TimelinePointIdentificationAssistantImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M.TimelinePointIdentificationAssistantImpl$a) o0).$init(o1);
        api.M.TimelinePointIdentificationAssistantImpl.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.M.TimelinePointIdentificationAssistantImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.M.TimelinePointIdentificationAssistantImpl.d = o0;
        return;
    }

    /** <init>(Lr4/b;LX3/c;)V */
    public static void initialize(Object self, Object zipperFactory, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.g(zipperFactory, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M.TimelinePointIdentificationAssistantImpl) self).zipperFactory = zipperFactory;
        ((api.M.TimelinePointIdentificationAssistantImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** b(LM/h;)LX3/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.M.TimelinePointIdentificationAssistantImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.M.TimelinePointIdentificationAssistantImpl.d;
        return o0;
    }

    /** d(LM/h;LN/a;Ljava/lang/String;Lk0/b;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.M.TimelinePointIdentificationAssistantImpl) arg1).e(arg2, arg3, arg4);
        return;
    }

    /** a(Ll4/c;Landroid/net/Uri;LQ/d;Ljava/util/List;)Ljava/lang/Integer; */
    public static Object a(Object self, Object fsAdapter, Object uri, Object extension, Object terminals) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fsAdapter";
                    api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
                    o0 = "uri";
                    api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
                    o0 = "extension";
                    api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
                    o0 = "terminals";
                    api.kotlin.jvm.internal.Intrinsics.g(terminals, o0);
                    o0 = api.M.TimelinePointIdentificationAssistantImpl$b.a;
                    iA3 = ((api.java.lang.Enum) extension).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA3 != i0) { block = 3; continue; }
                case 2:
                    extension = ((api.M.TimelinePointIdentificationAssistantImpl) self).zipperFactory;
                    fsAdapter = ((api.r4.AndroidZipperFactory) extension).a(fsAdapter);
                    extension = api.M.TimelinePointIdentificationAssistantImpl.d;
                    o0 = api.M.TimelinePointIdentificationAssistantImpl$d.$allocate();
                    ((api.M.TimelinePointIdentificationAssistantImpl$d) o0).$init(self, terminals);
                    fsAdapter = api.l0.ZipperExtensions.a(fsAdapter, extension, uri, o0);
                    fsAdapter = bridge.Runtime.cast(fsAdapter, api.java.lang.Integer.class);
                    block = 14; continue;
                case 3:
                    fsAdapter = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) fsAdapter).$init();
                    throw (Throwable) fsAdapter;
                case 4:
                    fsAdapter = ((api.l4.FileSystemAdapter) fsAdapter).c(uri);
                    iA2 = 0;
                    uri = null;
                    if (fsAdapter == null) { block = 13; continue; }
                case 5:
                    try {
                        extension = api.N8.Charsets.b;
                        terminals = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) terminals).$init(fsAdapter, extension);
                        extension = api.q7.ReadWrite$o.f(terminals);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    api.q7.Closeable.a(fsAdapter, uri);
                    if (extension == null) { block = 13; continue; }
                case 7:
                    fsAdapter = ((api.M.TimelinePointIdentificationAssistantImpl) self).jsonSerializer;
                    terminals = api.M.TimelinePointIdentificationAssistantImpl$c.e;
                    fsAdapter = ((api.X3.JsonSerializer) fsAdapter).a(extension, terminals);
                    fsAdapter = bridge.Runtime.cast(fsAdapter, api.java.lang.Integer.class);
                    if (fsAdapter == null) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    fsAdapter = api.M.TimelinePointIdentificationAssistantImpl.d;
                    extension = "SchemeVersion not found for given json";
                    ((api.C3.Logger) fsAdapter).error(extension);
                    block = 13; continue;
                case 10:
                    uri = caughtError;
                case 11:
                    try {
                        throw (Throwable) uri;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    extension = caughtError;
                    api.q7.Closeable.a(fsAdapter, uri);
                    throw (Throwable) extension;
                case 13:
                    fsAdapter = uri;
                case 14:
                    return fsAdapter;
            }
        }
    }

    /** e(LN/a;Ljava/lang/String;Lk0/b;)V */
    public static void e(Object self, Object manifest, Object arg2, Object terminal) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (manifest != null) { block = 2; continue; }
                case 1:
                    manifest = api.M.TimelinePointIdentificationAssistantImpl.d;
                    terminal = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) terminal).$init();
                    o0 = "Manifest V2 found but can\'t be deserialized, json:\n ";
                    ((api.java.lang.StringBuilder) terminal).append(o0);
                    ((api.java.lang.StringBuilder) terminal).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) terminal).$toString();
                    ((api.C3.Logger) manifest).warn(arg2);
                    return;
                case 2:
                    arg2 = "Name";
                    o0 = "Value";
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2, (api.java.lang.String) o0};
                    arg2 = api.f7.q.p(arg2);
                    o0 = api.M.TimelinePointIdentificationAssistantImpl$e.e;
                    o1 = api.M.TimelinePointIdentificationAssistantImpl$f.$allocate();
                    ((api.M.TimelinePointIdentificationAssistantImpl$f) o1).$init(terminal, manifest);
                    api.U3.TablePrinterPackager$f.a(arg2, o0, o1);
                    return;
            }
        }
    }
}
