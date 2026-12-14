package lowered.androidx.core.content;

/** androidx.core.content.PackageManagerCompat */
public final class PackageManagerCompat {
    public static final String ACTION_PERMISSION_REVOCATION_SETTINGS = "android.intent.action.AUTO_REVOKE_PERMISSIONS";
    public static final String LOG_TAG = "PackageManagerCompat";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** areUnusedAppRestrictionsAvailable(Landroid/content/pm/PackageManager;)Z */
    public static int areUnusedAppRestrictionsAvailable(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 30;
                    if (i0 < i3) { block = 2; continue; }
                case 1:
                    i4 = i2;
                    block = 3; continue;
                case 2:
                    i4 = i1;
                case 3:
                    if (i0 >= i3) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    arg1 = api.androidx.core.content.PackageManagerCompat.getPermissionRevocationVerifierApp(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA0 = i2;
                    block = 9; continue;
                case 8:
                    iA0 = i1;
                case 9:
                    if (i4 != 0) { block = 12; continue; }
                case 10:
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    if (iA0 == 0) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    return i1;
            }
        }
    }

    /** getPermissionRevocationVerifierApp(Landroid/content/pm/PackageManager;)Ljava/lang/String; */
    public static Object getPermissionRevocationVerifierApp(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.AUTO_REVOKE_PERMISSIONS";
                    ((api.android.content.Intent) o0).$init(o1);
                    o1 = "package";
                    o2 = "com.example";
                    i3 = 0;
                    o3 = null;
                    o1 = api.android.net.Uri.fromParts(o1, o2, o3);
                    o0 = ((api.android.content.Intent) o0).setData(o1);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.content.pm.PackageManager) arg1).queryIntentActivities(o0, i1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.content.pm.ResolveInfo.class);
                    o1 = ((api.android.content.pm.ResolveInfo) o1).activityInfo;
                    o1 = ((api.android.content.pm.ActivityInfo) o1).packageName;
                    o2 = "android.permission.PACKAGE_VERIFICATION_AGENT";
                    i2 = ((api.android.content.pm.PackageManager) arg1).checkPermission(o2, o1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    o3 = o1;
                    block = 1; continue;
                case 7:
                    return o3;
            }
        }
    }

    /** getUnusedAppRestrictionsStatus(Landroid/content/Context;)LW4/a; */
    public static Object getUnusedAppRestrictionsStatus(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.concurrent.futures.ResolvableFuture.create();
                    i1 = api.androidx.core.os.UserManagerCompat.isUserUnlocked(arg1);
                    o2 = "PackageManagerCompat";
                    i3 = 0;
                    o3 = null;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(o3);
                    arg1 = "User is in locked direct boot mode";
                    api.io.sentry.android.core.w0.d(o2, arg1);
                    return o0;
                case 2:
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    i1 = api.androidx.core.content.PackageManagerCompat.areUnusedAppRestrictionsAvailable(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(arg1);
                    return o0;
                case 4:
                    o1 = ((api.android.content.Context) arg1).getApplicationInfo();
                    i1 = ((api.android.content.pm.ApplicationInfo) o1).targetSdkVersion;
                    i4 = 30;
                    if (i1 >= i4) { block = 6; continue; }
                case 5:
                    ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(o3);
                    arg1 = "Target SDK version below API 30";
                    api.io.sentry.android.core.w0.d(o2, arg1);
                    return o0;
                case 6:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 2;
                    i5 = 4;
                    i6 = 31;
                    if (i2 < i6) { block = 13; continue; }
                case 7:
                    iA0 = api.androidx.core.content.PackageManagerCompat$Api30Impl.areUnusedAppRestrictionsEnabled(arg1);
                    if (iA0 == 0) { block = 11; continue; }
                case 8:
                    if (i1 < i6) { block = 10; continue; }
                case 9:
                    i5 = 5;
                case 10:
                    arg1 = api.java.lang.Integer.valueOf(i5);
                    ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(arg1);
                    block = 12; continue;
                case 11:
                    arg1 = api.java.lang.Integer.valueOf(i3);
                    ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(arg1);
                case 12:
                    return o0;
                case 13:
                    if (i2 != i4) { block = 17; continue; }
                case 14:
                    iA0 = api.androidx.core.content.PackageManagerCompat$Api30Impl.areUnusedAppRestrictionsEnabled(arg1);
                    if (iA0 == 0) { block = 16; continue; }
                case 15:
                    i3 = i5;
                case 16:
                    arg1 = api.java.lang.Integer.valueOf(i3);
                    ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(arg1);
                    return o0;
                case 17:
                    o1 = api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.$allocate();
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) o1).$init(arg1);
                    arg1 = api.androidx.core.content.v.$allocate();
                    ((api.androidx.core.content.v) arg1).$init(o1);
                    o2 = api.java.util.concurrent.Executors.newSingleThreadExecutor();
                    ((api.androidx.concurrent.futures.AbstractResolvableFuture) o0).addListener(arg1, o2);
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) o1).connectAndFetchResult(o0);
                    return o0;
            }
        }
    }
}
