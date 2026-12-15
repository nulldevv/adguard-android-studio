package lowered.W3;

/** AndroidRespawnConfigurator.kt (W3.b) */
public final class AndroidRespawnConfigurator {
    /** LW3/b$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W3.AndroidRespawnConfigurator$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W3.AndroidRespawnConfigurator$a) o0).$init(o1);
        api.W3.AndroidRespawnConfigurator.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.W3.AndroidRespawnConfigurator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.W3.AndroidRespawnConfigurator.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lv3/g;Lm3/N;)V */
    public static void initialize(Object self, Object name, Object requisite, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.W3.CommonRespawnConfigurator) self).$init(name, requisite, threading);
        return;
    }

    /** x(Lp4/a;)Ljava/util/List; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = api.W3.AndroidRespawnConfigurator.y(arg1);
        return arg1;
    }

    /** y(Lp4/a;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.C3.Slf4jInternalLogger.$allocate();
        arg1 = ((api.p4.LoggerConfiguratorStorage) arg1).a();
        arg1 = ((api.l4.Url) arg1).a();
        ((api.C3.Slf4jInternalLogger) o0).$init(arg1);
        arg1 = api.f7.q.e(o0);
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.W3.CommonRespawnConfigurator) self).$parent$b();
        o0 = api.v3.d.a;
        o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.W3.AndroidRespawnConfigurator$b.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.W3.CommonRespawnConfigurator) self).$parent$d();
                    o0 = api.Y3.JsonerNativeLoader.a;
                    o0 = ((api.Y3.JsonerNativeLoader) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.W3.AndroidRespawnConfigurator.f;
                    o2 = "The error occurred while loading \'jsoner_jni\' lib";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 2:
                    o3 = api.v3.d.a;
                    o4 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
                    o7 = api.W3.AndroidRespawnConfigurator$c.$allocate();
                    ((api.W3.AndroidRespawnConfigurator$c) o7).$init(self);
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    api.v3.d.h(o3, o4, o5, i6, o7, i8, o9);
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.W3.CommonRespawnConfigurator) self).$parent$e();
        o0 = api.v3.d.a;
        o1 = api.v3.DIRequisite.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.v3.d) o0).f(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.v3.DIRequisite.class);
        o1 = ((api.v3.DIRequisite) o1).a();
        api.s6.AndroidThreeTen.a(o1);
        o1 = api.T4.SymbioteCommander.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.v3.d) o0).f(o1, o2);
        o1 = api.Q3.HttpRequestExecutor.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.v3.d) o0).f(o1, o2);
        return;
    }

    /** j(Lv3/e;Lv3/g;)Ll4/c; */
    public static Object j(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        bundle = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, bundle);
        bundle = api.l4.FileSystemAdapterImpl.$allocate();
        requisite = ((api.v3.DIRequisite) requisite).a();
        ((api.l4.FileSystemAdapterImpl) bundle).$init(requisite);
        return bundle;
    }

    /** k()LC3/f; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.W3.a.$allocate();
        ((api.W3.a) o0).$init();
        return o0;
    }

    /** l(Lv3/e;Lv3/g;)Lm4/a; */
    public static Object l(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.$allocate();
        o0 = ((api.W3.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.l4.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o1, o0);
        bundle = bridge.Runtime.cast(bundle, api.l4.FileSystemAdapter.class);
        ((api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl) requisite).$init(bundle);
        return requisite;
    }

    /** m()LF5/d; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F5.DefaultLocaleConnector.$allocate();
        o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o1 = ((api.v3.DIRequisite) o1).a();
        ((api.F5.DefaultLocaleConnector) o0).$init(o1);
        return o0;
    }

    /** n(Lv3/e;Lv3/g;)Lp4/a; */
    public static Object n(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.p4.LoggerConfiguratorStorageAndroidImpl.$allocate();
        o0 = api.p4.ProcessFileSystemAdapter.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        bundle = bridge.Runtime.cast(bundle, api.p4.ProcessFileSystemAdapter.class);
        ((api.p4.LoggerConfiguratorStorageAndroidImpl) requisite).$init(bundle);
        return requisite;
    }

    /** o(Lv3/e;Lv3/g;)Ln4/g; */
    public static Object o(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.n4.AndroidPlatformMigrationAdapterFactoryImpl.$allocate();
        o0 = ((api.W3.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.l4.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.l4.FileSystemAdapter.class);
        o1 = api.e4.SystemCallConfiguration.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.v3.DIDependencyBundle) bundle).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.e4.SystemCallConfiguration.class);
        o3 = api.m3.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o3, o2);
        bundle = bridge.Runtime.cast(bundle, api.m3.Threading.class);
        ((api.n4.AndroidPlatformMigrationAdapterFactoryImpl) requisite).$init(o0, o1, bundle);
        return requisite;
    }

    /** q(Lv3/e;Lv3/g;)Ln4/j; */
    public static Object q(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.n4.MigrationRequisite.$allocate();
        o0 = ((api.W3.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.l4.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o1, o0);
        bundle = bridge.Runtime.cast(bundle, api.l4.FileSystemAdapter.class);
        ((api.n4.MigrationRequisite) requisite).$init(bundle);
        return requisite;
    }

    /** r(Lv3/e;Lv3/g;)Lo4/b; */
    public static Object r(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = api.m3.Bus$e.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        o2 = api.o4.PreferencesInfo$a.$allocate();
        o3 = ((api.v3.DIRequisite) requisite).b();
        requisite = ((api.v3.DIRequisite) requisite).a();
        ((api.o4.PreferencesInfo$a) o2).$init(o3, requisite);
        requisite = api.o4.SharedPreferencesAdapter.$allocate();
        o3 = api.W3.AndroidRespawnConfigurator$d.$allocate();
        ((api.W3.AndroidRespawnConfigurator$d) o3).$init(o0);
        ((api.o4.SharedPreferencesAdapter) requisite).$init(o2, o3);
        o0 = api.g4.PreferencesAdapterBootstrapDecorator.$allocate();
        o2 = api.f4.StorageBootstrapper.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.v3.DIDependencyBundle) bundle).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.f4.StorageBootstrapper.class);
        o3 = api.m3.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        bundle = bridge.Runtime.cast(bundle, api.m3.Threading.class);
        ((api.g4.PreferencesAdapterBootstrapDecorator) o0).$init(requisite, o2, bundle);
        return o0;
    }

    /** s(Lv3/e;Lv3/g;)Lp4/d; */
    public static Object s(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.p4.ProcessFileSystemAdapterAndroidImpl.$allocate();
        o0 = ((api.W3.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.l4.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o1, o0);
        bundle = bridge.Runtime.cast(bundle, api.l4.FileSystemAdapter.class);
        ((api.p4.ProcessFileSystemAdapterAndroidImpl) requisite).$init(bundle);
        return requisite;
    }

    /** t(Lv3/e;Lv3/g;)Lq4/a; */
    public static Object t(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.q4.UserFileSystemAdapterAndroidImpl.$allocate();
        o0 = ((api.W3.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.l4.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.l4.FileSystemAdapter.class);
        ((api.q4.UserFileSystemAdapterAndroidImpl) requisite).$init(o0);
        o0 = api.g4.UserFileSystemAdapterBootstrapDecoratorAndroidImpl.$allocate();
        o1 = api.f4.StorageBootstrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.v3.DIDependencyBundle) bundle).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.f4.StorageBootstrapper.class);
        o3 = api.m3.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o3, o2);
        bundle = bridge.Runtime.cast(bundle, api.m3.Threading.class);
        ((api.g4.UserFileSystemAdapterBootstrapDecoratorAndroidImpl) o0).$init(requisite, o1, bundle);
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.v3.d.a;
        o1 = api.D5.HprofDumper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.v3.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.D5.HprofDumper.class);
        ((api.W3.AndroidRespawnConfigurator) self).z(o0);
        return;
    }

    /** z(LD5/c;)V */
    public static void z(Object self, Object hprofDumper) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
        o1 = api.W3.AndroidRespawnConfigurator$e.$allocate();
        ((api.W3.AndroidRespawnConfigurator$e) o1).$init(o0, hprofDumper);
        api.m3.DefaultExceptionHandler.a(o1);
        return;
    }
}
