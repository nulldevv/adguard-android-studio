package lowered.o;

/** AndroidPermissionManagerImpl.kt (o.c) */
public final class AndroidPermissionManagerImpl {
    /** Lo/c$a; */
    public static Object b;
    /** LC3/a; */
    public static Object c;
    /** Landroid/content/Context; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.o.AndroidPermissionManagerImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o.AndroidPermissionManagerImpl$a) o0).$init(o1);
        api.o.AndroidPermissionManagerImpl.b = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.o.AndroidPermissionManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.o.AndroidPermissionManagerImpl.c = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o.AndroidPermissionManagerImpl) self).context = context;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    o0 = ((api.o.AndroidPermissionManagerImpl) self).context;
                    o1 = api.android.app.AlarmManager.class;
                    o0 = api.androidx.core.content.ContextCompat.getSystemService(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.app.AlarmManager.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.o.AndroidPermissionManagerImpl.c;
                    o1 = "Cannot get AlarmManager";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    i0 = api.o.b.a(o0);
                    return i0;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o.AndroidPermissionManagerImpl) self).context;
                    o1 = api.android.os.PowerManager.class;
                    o0 = api.androidx.core.content.ContextCompat.getSystemService(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.android.os.PowerManager.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = ((api.o.AndroidPermissionManagerImpl) self).c();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.o.AndroidPermissionManagerImpl) self).context;
                    o2 = ((api.android.content.Context) o2).getPackageName();
                    i0 = ((api.android.os.PowerManager) o0).isIgnoringBatteryOptimizations(o2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS";
                    ((api.android.content.Intent) o0).$init(o1);
                    o1 = ((api.o.AndroidPermissionManagerImpl) self).context;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.pm.PackageManager) o1).queryIntentActivities(o0, i2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i2 ^ 1;
                    return i0;
            }
        }
    }
}
