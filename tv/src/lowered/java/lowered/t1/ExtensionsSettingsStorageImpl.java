package lowered.t1;

/** ExtensionsSettingsStorageImpl.kt (t1.o) */
public final class ExtensionsSettingsStorageImpl {
    /** Lt1/o$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** Lr3/b; */
    public Object prefsAdapter;
    /** La3/c; */
    public Object jsonSerializer;
    /** Lo3/a; */
    public Object fsAdapter;
    public String sourceExt;
    public String metaExt;
    /** Ljava/lang/Boolean; */
    public Object extensionsEnabled;
    /** Ljava/util/List; */
    public Object extensionInfos;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.ExtensionsSettingsStorageImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.ExtensionsSettingsStorageImpl$a) o0).$init(o1);
        api.t1.ExtensionsSettingsStorageImpl.h = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.t1.ExtensionsSettingsStorage.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.t1.ExtensionsSettingsStorageImpl.i = o0;
        return;
    }

    /** <init>(Lr3/b;La3/c;Lo3/a;)V */
    public static void initialize(Object self, Object prefsAdapter, Object jsonSerializer, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(prefsAdapter, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.ExtensionsSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.t1.ExtensionsSettingsStorageImpl) self).jsonSerializer = jsonSerializer;
        ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter = fsAdapter;
        prefsAdapter = ".source";
        ((api.t1.ExtensionsSettingsStorageImpl) self).sourceExt = prefsAdapter;
        prefsAdapter = ".meta";
        ((api.t1.ExtensionsSettingsStorageImpl) self).metaExt = prefsAdapter;
        return;
    }

    /** d(Lt1/o;)La3/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.t1.ExtensionsSettingsStorageImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** A()Ljava/lang/Boolean; */
    public static Object getExtensionsEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.ExtensionsEnabled;
        o2 = ((api.t1.ExtensionsSettingsStorageImpl) self).extensionsEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** a(LA/a;I)V */
    public static void a(Object self, Object extension, int idx) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.Intrinsics.f(extension, o0);
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o1 = ((api.o3.FileSystemAdapter) o0).q();
                    o2 = "files";
                    o1 = ((api.o3.Url) o1).b(o2);
                    o3 = "userscripts";
                    o1 = ((api.o3.Url) o1).b(o3);
                    o4 = ((api.A.Extension) extension).d();
                    o4 = ((api.A.ExtensionMeta) o4).getName();
                    o5 = ((api.t1.ExtensionsSettingsStorageImpl) self).sourceExt;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    o1 = ((api.o3.Url) o1).b(o4);
                    o4 = ((api.A.Extension) extension).f();
                    ((api.o3.FileSystemAdapter) o0).l(o1, o4);
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o1 = ((api.o3.FileSystemAdapter) o0).q();
                    o1 = ((api.o3.Url) o1).b(o2);
                    o1 = ((api.o3.Url) o1).b(o3);
                    o2 = ((api.A.Extension) extension).d();
                    o2 = ((api.A.ExtensionMeta) o2).getName();
                    o3 = ((api.t1.ExtensionsSettingsStorageImpl) self).metaExt;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    o1 = ((api.o3.Url) o1).b(o2);
                    o2 = ((api.A.Extension) extension).e();
                    ((api.o3.FileSystemAdapter) o0).l(o1, o2);
                    extension = ((api.t1.ExtensionsSettingsStorageImpl) self).h(extension);
                    if (extension == null) { block = 2; continue; }
                case 1:
                    o0 = api.t1.ExtensionsSettingsStorageImpl$b.$allocate();
                    ((api.t1.ExtensionsSettingsStorageImpl$b) o0).$init(idx, extension);
                    ((api.t1.ExtensionsSettingsStorageImpl) self).i(o0);
                case 2:
                    return;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object getList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).getExtensionInfos();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.ExtensionInfo.class);
                    o2 = ((api.t1.ExtensionsSettingsStorageImpl) self).g(o2);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 2; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return o1;
            }
        }
    }

    /** c(LA/a;)V */
    public static void c(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.Intrinsics.f(extension, o0);
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o1 = ((api.o3.FileSystemAdapter) o0).q();
                    o2 = "files";
                    o1 = ((api.o3.Url) o1).b(o2);
                    o3 = "userscripts";
                    o1 = ((api.o3.Url) o1).b(o3);
                    o4 = ((api.A.Extension) extension).d();
                    o4 = ((api.A.ExtensionMeta) o4).getName();
                    o5 = ((api.t1.ExtensionsSettingsStorageImpl) self).sourceExt;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    o1 = ((api.o3.Url) o1).b(o4);
                    o4 = ((api.A.Extension) extension).f();
                    ((api.o3.FileSystemAdapter) o0).l(o1, o4);
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o1 = ((api.o3.FileSystemAdapter) o0).q();
                    o1 = ((api.o3.Url) o1).b(o2);
                    o1 = ((api.o3.Url) o1).b(o3);
                    o2 = ((api.A.Extension) extension).d();
                    o2 = ((api.A.ExtensionMeta) o2).getName();
                    o3 = ((api.t1.ExtensionsSettingsStorageImpl) self).metaExt;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    o1 = ((api.o3.Url) o1).b(o2);
                    o2 = ((api.A.Extension) extension).e();
                    ((api.o3.FileSystemAdapter) o0).l(o1, o2);
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).h(extension);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.t1.ExtensionsSettingsStorageImpl$e.$allocate();
                    ((api.t1.ExtensionsSettingsStorageImpl$e) o1).$init(extension, o0);
                    ((api.t1.ExtensionsSettingsStorageImpl) self).i(o1);
                case 2:
                    return;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object getExtensionInfos(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.ExtensionInfos;
        o2 = ((api.t1.ExtensionsSettingsStorageImpl) self).extensionInfos;
        o3 = api.t1.ExtensionsSettingsStorageImpl$c.$allocate();
        ((api.t1.ExtensionsSettingsStorageImpl$c) o3).$init(self);
        o0 = ((api.r3.PreferencesAdapter) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** f(Ljava/util/List;)V */
    public static void setExtensionInfos(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.ExtensionInfos;
        o2 = api.t1.ExtensionsSettingsStorageImpl$d.$allocate();
        ((api.t1.ExtensionsSettingsStorageImpl$d) o2).$init(self);
        ((api.r3.PreferencesAdapter) o0).s(o1, arg1, o2);
        return;
    }

    /** g(Lo1/g;)LA/a; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i6 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o0 = ((api.o3.FileSystemAdapter) o0).q();
                    o1 = "files";
                    o0 = ((api.o3.Url) o0).b(o1);
                    o2 = ((api.o1.ExtensionInfo) arg1).c();
                    o0 = ((api.o3.Url) o0).b(o2);
                    o2 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o2 = ((api.o3.FileSystemAdapter) o2).q();
                    o1 = ((api.o3.Url) o2).b(o1);
                    o2 = ((api.o1.ExtensionInfo) arg1).e();
                    o1 = ((api.o3.Url) o1).b(o2);
                    o2 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o7 = ((api.o3.FileSystemAdapter) o2).g(o1);
                    i1 = 0;
                    o1 = null;
                    if (o7 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.t1.ExtensionsSettingsStorageImpl.i;
                    o0 = "Can\'t convert to extension, source hasn\'t been provided";
                    ((api.F2.Logger) arg1).warn(o0);
                    return o1;
                case 2:
                    o2 = ((api.t1.ExtensionsSettingsStorageImpl) self).fsAdapter;
                    o8 = ((api.o3.FileSystemAdapter) o2).g(o0);
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.t1.ExtensionsSettingsStorageImpl.i;
                    o0 = "Can\'t convert to extension, meta hasn\'t been provided";
                    ((api.F2.Logger) arg1).warn(o0);
                    return o1;
                case 4:
                    o3 = api.A.Extension.n;
                    o4 = ((api.t1.ExtensionsSettingsStorageImpl) self).jsonSerializer;
                    o5 = ((api.o1.ExtensionInfo) arg1).f();
                    i6 = ((api.o1.ExtensionInfo) arg1).a();
                    l9 = ((api.o1.ExtensionInfo) arg1).b();
                    arg1 = ((api.A.Extension$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    o0 = api.t1.ExtensionsSettingsStorageImpl.i;
                    o1 = "Failed to convert ExtensionInfo to Extension";
                    ((api.F2.Logger) o0).warn(o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** h(LA/a;)Lo1/g; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i6 = 0, i9 = 0;
        long l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "/userscripts/";
                case 1:
                    try {
                        o9 = api.o1.ExtensionInfo.$allocate();
                        o1 = ((api.A.Extension) arg1).d();
                        o2 = ((api.A.ExtensionMeta) o1).getName();
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
                        o3 = ((api.A.Extension) arg1).g();
                        o1 = ((api.A.Extension) arg1).d();
                        o1 = ((api.A.ExtensionMeta) o1).getName();
                        o4 = ((api.t1.ExtensionsSettingsStorageImpl) self).sourceExt;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        ((api.java.lang.StringBuilder) o5).append(o1);
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                        o1 = ((api.A.Extension) arg1).d();
                        o1 = ((api.A.ExtensionMeta) o1).getName();
                        o5 = ((api.t1.ExtensionsSettingsStorageImpl) self).metaExt;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        ((api.java.lang.StringBuilder) o6).append(o0);
                        ((api.java.lang.StringBuilder) o6).append(o1);
                        ((api.java.lang.StringBuilder) o6).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o6).$toString();
                        i6 = ((api.A.Extension) arg1).b();
                        l7 = ((api.A.Extension) arg1).c();
                        o1 = o9;
                        ((api.o1.ExtensionInfo) o1).$init(o2, o3, o4, o5, i6, l7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.t1.ExtensionsSettingsStorageImpl.i;
                    o1 = "Failed to convert Extension to ExtensionInfo";
                    ((api.F2.Logger) o0).warn(o1, arg1);
                    i9 = 0;
                    o9 = null;
                case 4:
                    return o9;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object extensionInfosApplier) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.ExtensionsSettingsStorageImpl) self).getExtensionInfos();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.b1(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 3:
                    ((api.kotlin.jvm.functions.Function1) extensionInfosApplier).invoke(o0);
                    ((api.t1.ExtensionsSettingsStorageImpl) self).setExtensionInfos(o0);
                    return;
            }
        }
    }
}
