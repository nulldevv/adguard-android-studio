package lowered.androidx.startup;

/** AppInitializer.java (androidx.startup.AppInitializer) */
public final class AppInitializer {
    public static final String SECTION_NAME = "Startup";
    /** Landroidx/startup/AppInitializer; */
    public static volatile Object sInstance;
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/util/Set; */
    public Object mDiscovered;
    /** Ljava/util/Map; */
    public Object mInitialized;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.startup.AppInitializer.sLock = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.startup.AppInitializer) self).mContext = arg1;
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.androidx.startup.AppInitializer) self).mDiscovered = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.androidx.startup.AppInitializer) self).mInitialized = arg1;
        return;
    }

    /** doInitialize(Ljava/lang/Class;Ljava/util/Set;)Ljava/lang/Object; */
    public static Object doInitialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.tracing.Trace.isEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    try {
                        o0 = ((api.java.lang.Class) arg1).getSimpleName();
                        api.androidx.tracing.Trace.beginSection(o0);
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        i0 = ((api.java.util.Set) arg2).contains(arg1);
                        if (i0 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.startup.AppInitializer) self).mInitialized;
                        i0 = ((api.java.util.Map) o0).containsKey(arg1);
                        if (i0 != 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Set) arg2).add(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    try {
                        o1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(o0);
                        o0 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o0 = bridge.Runtime.cast(o0, api.androidx.startup.Initializer.class);
                        o1 = ((api.androidx.startup.Initializer) o0).dependencies();
                        i2 = ((api.java.util.List) o1).isEmpty();
                        if (i2 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Class.class);
                        o3 = ((api.androidx.startup.AppInitializer) self).mInitialized;
                        i3 = ((api.java.util.Map) o3).containsKey(o2);
                        if (i3 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        ((api.androidx.startup.AppInitializer) self).doInitialize(o2, arg2);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o1 = ((api.androidx.startup.AppInitializer) self).mContext;
                        o0 = ((api.androidx.startup.Initializer) o0).create(o1);
                        ((api.java.util.Set) arg2).remove(arg1);
                        arg2 = ((api.androidx.startup.AppInitializer) self).mInitialized;
                        ((api.java.util.Map) arg2).put(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    try {
                        arg2 = api.androidx.startup.StartupException.$allocate();
                        ((api.androidx.startup.StartupException) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 16:
                    try {
                        arg2 = ((api.androidx.startup.AppInitializer) self).mInitialized;
                        o0 = ((api.java.util.Map) arg2).get(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 17:
                    api.androidx.tracing.Trace.endSection();
                    return o0;
                case 18:
                    try {
                        arg2 = "Cannot initialize %s. Cycle detected.";
                        arg1 = ((api.java.lang.Class) arg1).getName();
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        arg1 = api.java.lang.String.format(arg2, arg1);
                        arg2 = api.java.lang.IllegalStateException.$allocate();
                        ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 19:
                    api.androidx.tracing.Trace.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getInstance(Landroid/content/Context;)Landroidx/startup/AppInitializer; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.startup.AppInitializer.sInstance;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.startup.AppInitializer.sLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.androidx.startup.AppInitializer.sInstance;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.startup.AppInitializer.$allocate();
                        ((api.androidx.startup.AppInitializer) o1).$init(arg1);
                        api.androidx.startup.AppInitializer.sInstance = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.androidx.startup.AppInitializer.sInstance;
                    return arg1;
            }
        }
    }

    /** setDelegate(Landroidx/startup/AppInitializer;)V */
    public static void setDelegate(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.startup.AppInitializer.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.startup.AppInitializer.sInstance = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** discoverAndInitialize()V */
    public static void discoverAndInitialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "Startup";
                        api.androidx.tracing.Trace.beginSection(o0);
                        o0 = api.android.content.ComponentName.$allocate();
                        o1 = ((api.androidx.startup.AppInitializer) self).mContext;
                        o1 = ((api.android.content.Context) o1).getPackageName();
                        o2 = api.androidx.startup.InitializationProvider.class;
                        o2 = ((api.java.lang.Class) o2).getName();
                        ((api.android.content.ComponentName) o0).$init$3(o1, o2);
                        o1 = ((api.androidx.startup.AppInitializer) self).mContext;
                        o1 = ((api.android.content.Context) o1).getPackageManager();
                        i2 = 128;
                        o0 = ((api.android.content.pm.PackageManager) o1).getProviderInfo(o0, i2);
                        o0 = ((api.android.content.pm.ProviderInfo) o0).metaData;
                        ((api.androidx.startup.AppInitializer) self).discoverAndInitialize(o0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.androidx.tracing.Trace.endSection();
                    return;
                case 2:
                    o0 = caughtError;
                    block = 5; continue;
                case 3:
                    o0 = caughtError;
                case 4:
                    try {
                        o1 = api.androidx.startup.StartupException.$allocate();
                        ((api.androidx.startup.StartupException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    api.androidx.tracing.Trace.endSection();
                    throw (Throwable) o0;
            }
        }
    }

    /** discoverAndInitialize(Landroid/os/Bundle;)V */
    public static void discoverAndInitialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.startup.AppInitializer) self).mContext;
                    i1 = api.androidx.startup.R$string.androidx_startup;
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    try {
                        o1 = api.java.util.HashSet.$allocate();
                        ((api.java.util.HashSet) o1).$init();
                        o2 = ((api.android.os.BaseBundle) arg1).keySet();
                        o2 = ((api.java.util.Set) o2).iterator();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                        i4 = 0;
                        o4 = null;
                        o4 = ((api.android.os.BaseBundle) arg1).getString(o3, o4);
                        i4 = ((api.java.lang.String) o0).$equals(o4);
                        if (i4 == 0) { block = 2; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = api.java.lang.Class.forName(o3);
                        o4 = api.androidx.startup.Initializer.class;
                        i4 = ((api.java.lang.Class) o4).isAssignableFrom(o3);
                        if (i4 == 0) { block = 2; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o4 = ((api.androidx.startup.AppInitializer) self).mDiscovered;
                        ((api.java.util.Set) o4).add(o3);
                        block = 2; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.androidx.startup.AppInitializer) self).mDiscovered;
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i0 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i0 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.java.util.Iterator) arg1).next();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                        ((api.androidx.startup.AppInitializer) self).doInitialize(o0, o1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 8; continue;
                case 11:
                    o0 = api.androidx.startup.StartupException.$allocate();
                    ((api.androidx.startup.StartupException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 12:
                    return;
            }
        }
    }

    /** doInitialize(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object doInitialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.startup.AppInitializer.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.startup.AppInitializer) self).mInitialized;
                        o1 = ((api.java.util.Map) o1).get(arg1);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.java.util.HashSet.$allocate();
                        ((api.java.util.HashSet) o1).$init();
                        o1 = ((api.androidx.startup.AppInitializer) self).doInitialize(arg1, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** initializeComponent(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object initializeComponent(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.startup.AppInitializer) self).doInitialize(arg1);
        return arg1;
    }

    /** isEagerlyInitialized(Ljava/lang/Class;)Z */
    public static int isEagerlyInitialized(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.startup.AppInitializer) self).mDiscovered;
        iA1 = ((api.java.util.Set) o0).contains(arg1);
        return iA1;
    }
}
