package lowered.androidx.work.impl.utils;

/** PackageManagerHelper.java (androidx.work.impl.utils.PackageManagerHelper) */
public final class PackageManagerHelper {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "PackageManagerHelper";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.utils.PackageManagerHelper.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getComponentEnabledSetting(Landroid/content/Context;Ljava/lang/String;)I */
    public static int getComponentEnabledSetting(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = ((api.android.content.Context) arg1).getPackageManager();
        o1 = api.android.content.ComponentName.$allocate();
        ((api.android.content.ComponentName) o1).$init$2(arg1, arg2);
        iA0 = ((api.android.content.pm.PackageManager) o0).getComponentEnabledSetting(o1);
        return iA0;
    }

    /** isComponentEnabled(IZ)Z */
    public static int isComponentEnabled(int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg2 = 1;
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = 0;
                    oA1 = null;
                case 5:
                    return arg2;
            }
        }
    }

    /** isComponentExplicitlyEnabled(Landroid/content/Context;Ljava/lang/Class;)Z */
    public static int isComponentExplicitlyEnabled(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0, iA1 = 0;
        arg2 = ((api.java.lang.Class) arg2).getName();
        iA0 = api.androidx.work.impl.utils.PackageManagerHelper.getComponentEnabledSetting(arg1, arg2);
        iA1 = 0;
        arg2 = null;
        iA0 = api.androidx.work.impl.utils.PackageManagerHelper.isComponentEnabled(iA0, iA1);
        return iA0;
    }

    /** isComponentExplicitlyEnabled(Landroid/content/Context;Ljava/lang/String;)Z */
    public static int isComponentExplicitlyEnabled$2(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.androidx.work.impl.utils.PackageManagerHelper.getComponentEnabledSetting(arg1, arg2);
                    iA1 = 1;
                    if (iA0 != iA1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** setComponentEnabled(Landroid/content/Context;Ljava/lang/Class;Z)V */
    public static void setComponentEnabled(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "disabled";
                    o1 = "enabled";
                case 1:
                    try {
                        o2 = ((api.java.lang.Class) arg2).getName();
                        i2 = api.androidx.work.impl.utils.PackageManagerHelper.getComponentEnabledSetting(arg1, o2);
                        i3 = 0;
                        o3 = null;
                        i2 = api.androidx.work.impl.utils.PackageManagerHelper.isComponentEnabled(i2, i3);
                        if (arg3 != i2) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.utils.PackageManagerHelper.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Skipping component enablement for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ((api.java.lang.Class) arg2).getName();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) arg1).debug(o2, o3);
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.android.content.Context) arg1).getPackageManager();
                        o3 = api.android.content.ComponentName.$allocate();
                        o4 = ((api.java.lang.Class) arg2).getName();
                        ((api.android.content.ComponentName) o3).$init$2(arg1, o4);
                        iA0 = 1;
                        if (arg3 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i4 = iA0;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        i4 = 2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.android.content.pm.PackageManager) o2).setComponentEnabledSetting(o3, i4, iA0);
                        arg1 = api.androidx.work.Logger.get();
                        o2 = api.androidx.work.impl.utils.PackageManagerHelper.TAG;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.java.lang.Class) arg2).getName();
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = " ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        if (arg3 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o4 = o1;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o4 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.androidx.work.Logger) arg1).debug(o2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    block = 15; continue;
                case 12:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.utils.PackageManagerHelper.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    arg2 = "could not be ";
                    ((api.java.lang.StringBuilder) o4).append(arg2);
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    o0 = o1;
                case 14:
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).debug(o3, arg2, arg1);
                case 15:
                    return;
            }
        }
    }
}
