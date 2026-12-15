package lowered.androidx.core.app;

/** NavUtils.java (androidx.core.app.NavUtils) */
public final class NavUtils {
    public static final String PARENT_ACTIVITY = "android.support.PARENT_ACTIVITY";
    public static final String TAG = "NavUtils";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getParentActivityIntent(Landroid/app/Activity;)Landroid/content/Intent; */
    public static Object getParentActivityIntent(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) arg1).getParentActivityIntent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.androidx.core.app.NavUtils.getParentActivityName(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o2 = api.android.content.ComponentName.$allocate();
                    ((api.android.content.ComponentName) o2).$init$2(arg1, o0);
                case 5:
                    try {
                        arg1 = api.androidx.core.app.NavUtils.getParentActivityName(arg1, o2);
                        if (arg1 != null) { block = 7; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        arg1 = api.android.content.Intent.makeMainActivity(o2);
                        block = 8; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        arg1 = api.android.content.Intent.$allocate();
                        ((api.android.content.Intent) arg1).$init();
                        arg1 = ((api.android.content.Intent) arg1).setComponent(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o2 = "getParentActivityIntent: bad parentActivityName \'";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "\' in manifest";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "NavUtils";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, arg1);
                    return o1;
            }
        }
    }

    /** getParentActivityIntent(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent; */
    public static Object getParentActivityIntent$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NavUtils.getParentActivityName(arg1, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = api.android.content.ComponentName.$allocate();
                    arg2 = ((api.android.content.ComponentName) arg2).getPackageName();
                    ((api.android.content.ComponentName) o1).$init$3(arg2, o0);
                    arg1 = api.androidx.core.app.NavUtils.getParentActivityName(arg1, o1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.android.content.Intent.makeMainActivity(o1);
                    block = 5; continue;
                case 4:
                    arg1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) arg1).$init();
                    arg1 = ((api.android.content.Intent) arg1).setComponent(o1);
                case 5:
                    return arg1;
            }
        }
    }

    /** getParentActivityIntent(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent; */
    public static Object getParentActivityIntent$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.ComponentName.$allocate();
                    ((api.android.content.ComponentName) o0).$init(arg1, arg2);
                    arg2 = api.androidx.core.app.NavUtils.getParentActivityName(arg1, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.android.content.ComponentName.$allocate();
                    ((api.android.content.ComponentName) o0).$init$2(arg1, arg2);
                    arg1 = api.androidx.core.app.NavUtils.getParentActivityName(arg1, o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.android.content.Intent.makeMainActivity(o0);
                    block = 5; continue;
                case 4:
                    arg1 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) arg1).$init();
                    arg1 = ((api.android.content.Intent) arg1).setComponent(o0);
                case 5:
                    return arg1;
            }
        }
    }

    /** getParentActivityName(Landroid/app/Activity;)Ljava/lang/String; */
    public static Object getParentActivityName(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.app.Activity) arg1).getComponentName();
                        arg1 = api.androidx.core.app.NavUtils.getParentActivityName(arg1, o0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getParentActivityName(Landroid/content/Context;Landroid/content/ComponentName;)Ljava/lang/String; */
    public static Object getParentActivityName$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getPackageManager();
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    i1 = 0x100c0280;
                    block = 3; continue;
                case 2:
                    i1 = 0xc0280;
                case 3:
                    arg2 = ((api.android.content.pm.PackageManager) o0).getActivityInfo(arg2, i1);
                    o0 = ((api.android.content.pm.ActivityInfo) arg2).parentActivityName;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    arg2 = ((api.android.content.pm.ActivityInfo) arg2).metaData;
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o1 = "android.support.PARENT_ACTIVITY";
                    arg2 = ((api.android.os.BaseBundle) arg2).getString(o1);
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg2).charAt(i0);
                    i1 = 46;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 11:
                    return arg2;
            }
        }
    }

    /** navigateUpFromSameTask(Landroid/app/Activity;)V */
    public static void navigateUpFromSameTask(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NavUtils.getParentActivityIntent(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.app.NavUtils.navigateUpTo(arg1, o0);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Activity ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " does not have a parent activity name specified. (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data>  element in your manifest?)";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** navigateUpTo(Landroid/app/Activity;Landroid/content/Intent;)V */
    public static void navigateUpTo(Object arg1, Object arg2) throws Throwable {
        ((api.android.app.Activity) arg1).navigateUpTo(arg2);
        return;
    }

    /** shouldUpRecreateTask(Landroid/app/Activity;Landroid/content/Intent;)Z */
    public static int shouldUpRecreateTask(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.app.Activity) arg1).shouldUpRecreateTask(arg2);
        return iA0;
    }
}
