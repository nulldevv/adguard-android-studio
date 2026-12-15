package lowered.Z2;

/** AndroidRespawnConfigurator.kt (Z2.b) */
public final class AndroidRespawnConfigurator {
    /** LZ2/b$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z2.AndroidRespawnConfigurator$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z2.AndroidRespawnConfigurator$a) o0).$init(o1);
        api.Z2.AndroidRespawnConfigurator.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.Z2.AndroidRespawnConfigurator.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.Z2.AndroidRespawnConfigurator.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ly2/g;Lp2/M;)V */
    public static void initialize(Object self, Object name, Object requisite, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.Z2.CommonRespawnConfigurator) self).$init(name, requisite, threading);
        return;
    }

    /** x(Ls3/a;)Ljava/util/List; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = api.Z2.AndroidRespawnConfigurator.y(arg1);
        return arg1;
    }

    /** y(Ls3/a;)Ljava/util/List; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.F2.Slf4jInternalLogger.$allocate();
        arg1 = ((api.s3.LoggerConfiguratorStorage) arg1).a();
        arg1 = ((api.o3.Url) arg1).a();
        ((api.F2.Slf4jInternalLogger) o0).$init(arg1);
        arg1 = api.n6.q.e(o0);
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.Z2.CommonRespawnConfigurator) self).$parent$b();
        o0 = api.y2.d.a;
        o1 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.Z2.AndroidRespawnConfigurator$b.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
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
                    ((api.Z2.CommonRespawnConfigurator) self).$parent$d();
                    o0 = api.b3.JsonerNativeLoader.a;
                    o0 = ((api.b3.JsonerNativeLoader) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.Z2.AndroidRespawnConfigurator.f;
                    o2 = "The error occurred while loading \'jsoner_jni\' lib";
                    ((api.F2.Logger) o1).error(o2, o0);
                case 2:
                    o3 = api.y2.d.a;
                    o4 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
                    o7 = api.Z2.AndroidRespawnConfigurator$c.$allocate();
                    ((api.Z2.AndroidRespawnConfigurator$c) o7).$init(self);
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    api.y2.d.h(o3, o4, o5, i6, o7, i8, o9);
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.Z2.CommonRespawnConfigurator) self).$parent$e();
        o0 = api.y2.d.a;
        o1 = api.y2.DIRequisite.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.y2.d) o0).f(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.y2.DIRequisite.class);
        o1 = ((api.y2.DIRequisite) o1).a();
        api.B5.AndroidThreeTen.a(o1);
        o1 = api.Q3.SymbioteCommander.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.y2.d) o0).f(o1, o2);
        o1 = api.T2.HttpRequestExecutor.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.y2.d) o0).f(o1, o2);
        return;
    }

    /** j(Ly2/e;Ly2/g;)Lo3/a; */
    public static Object j(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        bundle = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, bundle);
        bundle = api.o3.FileSystemAdapterImpl.$allocate();
        requisite = ((api.y2.DIRequisite) requisite).a();
        ((api.o3.FileSystemAdapterImpl) bundle).$init(requisite);
        return bundle;
    }

    /** k()LF2/f; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z2.a.$allocate();
        ((api.Z2.a) o0).$init();
        return o0;
    }

    /** l(Ly2/e;Ly2/g;)Lp3/a; */
    public static Object l(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        requisite = api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl.$allocate();
        o0 = ((api.Z2.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.o3.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o1, o0);
        bundle = bridge.Runtime.cast(bundle, api.o3.FileSystemAdapter.class);
        ((api.com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl) requisite).$init(bundle);
        return requisite;
    }

    /** m()LB4/d; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.B4.DefaultLocaleConnector.$allocate();
        o1 = ((api.Z2.CommonRespawnConfigurator) self).getRequisite();
        o1 = ((api.y2.DIRequisite) o1).a();
        ((api.B4.DefaultLocaleConnector) o0).$init(o1);
        return o0;
    }

    /** n(Ly2/e;Ly2/g;)Ls3/a; */
    public static Object n(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        requisite = api.s3.LoggerConfiguratorStorageAndroidImpl.$allocate();
        o0 = api.s3.ProcessFileSystemAdapter.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o0, o1);
        bundle = bridge.Runtime.cast(bundle, api.s3.ProcessFileSystemAdapter.class);
        ((api.s3.LoggerConfiguratorStorageAndroidImpl) requisite).$init(bundle);
        return requisite;
    }

    /** o(Ly2/e;Ly2/g;)Lq3/g; */
    public static Object o(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        requisite = api.q3.AndroidPlatformMigrationAdapterFactoryImpl.$allocate();
        o0 = ((api.Z2.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.o3.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.y2.DIDependencyBundle) bundle).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.o3.FileSystemAdapter.class);
        o1 = api.h3.SystemCallConfiguration.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.y2.DIDependencyBundle) bundle).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.h3.SystemCallConfiguration.class);
        o3 = api.p2.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o3, o2);
        bundle = bridge.Runtime.cast(bundle, api.p2.Threading.class);
        ((api.q3.AndroidPlatformMigrationAdapterFactoryImpl) requisite).$init(o0, o1, bundle);
        return requisite;
    }

    /** q(Ly2/e;Ly2/g;)Lq3/j; */
    public static Object q(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        requisite = api.q3.MigrationRequisite.$allocate();
        o0 = ((api.Z2.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.o3.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o1, o0);
        bundle = bridge.Runtime.cast(bundle, api.o3.FileSystemAdapter.class);
        ((api.q3.MigrationRequisite) requisite).$init(bundle);
        return requisite;
    }

    /** r(Ly2/e;Ly2/g;)Lr3/b; */
    public static Object r(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        o0 = api.p2.Bus.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.y2.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.p2.Bus.class);
        o2 = api.r3.PreferencesInfo$a.$allocate();
        o3 = ((api.y2.DIRequisite) requisite).b();
        requisite = ((api.y2.DIRequisite) requisite).a();
        ((api.r3.PreferencesInfo$a) o2).$init(o3, requisite);
        requisite = api.r3.SharedPreferencesAdapter.$allocate();
        o3 = api.Z2.AndroidRespawnConfigurator$d.$allocate();
        ((api.Z2.AndroidRespawnConfigurator$d) o3).$init(o0);
        ((api.r3.SharedPreferencesAdapter) requisite).$init(o2, o3);
        o0 = api.j3.PreferencesAdapterBootstrapDecorator.$allocate();
        o2 = api.i3.StorageBootstrapper.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.y2.DIDependencyBundle) bundle).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.i3.StorageBootstrapper.class);
        o3 = api.p2.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o3, o1);
        bundle = bridge.Runtime.cast(bundle, api.p2.Threading.class);
        ((api.j3.PreferencesAdapterBootstrapDecorator) o0).$init(requisite, o2, bundle);
        return o0;
    }

    /** s(Ly2/e;Ly2/g;)Ls3/d; */
    public static Object s(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        requisite = api.s3.ProcessFileSystemAdapterAndroidImpl.$allocate();
        o0 = ((api.Z2.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.o3.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o1, o0);
        bundle = bridge.Runtime.cast(bundle, api.o3.FileSystemAdapter.class);
        ((api.s3.ProcessFileSystemAdapterAndroidImpl) requisite).$init(bundle);
        return requisite;
    }

    /** t(Ly2/e;Ly2/g;)Lt3/a; */
    public static Object t(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.f(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.f(requisite, o0);
        requisite = api.t3.UserFileSystemAdapterAndroidImpl.$allocate();
        o0 = ((api.Z2.CommonRespawnConfigurator) self).get_bootScopeName();
        o1 = api.o3.FileSystemAdapter.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.y2.DIDependencyBundle) bundle).b(o1, o0);
        o0 = bridge.Runtime.cast(o0, api.o3.FileSystemAdapter.class);
        ((api.t3.UserFileSystemAdapterAndroidImpl) requisite).$init(o0);
        o0 = api.j3.UserFileSystemAdapterBootstrapDecoratorAndroidImpl.$allocate();
        o1 = api.i3.StorageBootstrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o1 = ((api.y2.DIDependencyBundle) bundle).b(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.i3.StorageBootstrapper.class);
        o3 = api.p2.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.y2.DIDependencyBundle) bundle).b(o3, o2);
        bundle = bridge.Runtime.cast(bundle, api.p2.Threading.class);
        ((api.j3.UserFileSystemAdapterBootstrapDecoratorAndroidImpl) o0).$init(requisite, o1, bundle);
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.y2.d.a;
        o1 = api.z4.HprofDumper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.y2.d) o0).f(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.z4.HprofDumper.class);
        ((api.Z2.AndroidRespawnConfigurator) self).z(o0);
        return;
    }

    /** z(Lz4/c;)V */
    public static void z(Object self, Object hprofDumper) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
        o1 = api.Z2.AndroidRespawnConfigurator$e.$allocate();
        ((api.Z2.AndroidRespawnConfigurator$e) o1).$init(o0, hprofDumper);
        api.p2.DefaultExceptionHandler.a(o1);
        return;
    }
}
