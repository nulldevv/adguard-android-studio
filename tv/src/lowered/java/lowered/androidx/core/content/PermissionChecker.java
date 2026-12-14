package lowered.androidx.core.content;

/** androidx.core.content.PermissionChecker */
public final class PermissionChecker {
    public static final int PERMISSION_DENIED = -1;
    public static final int PERMISSION_DENIED_APP_OP = -2;
    public static int PERMISSION_GRANTED;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkCallingOrSelfPermission(Landroid/content/Context;Ljava/lang/String;)I */
    public static int checkCallingOrSelfPermission(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Binder.getCallingPid();
                    i1 = api.android.os.Process.myPid();
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Context) arg1).getPackageName();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = api.android.os.Binder.getCallingPid();
                    i2 = api.android.os.Binder.getCallingUid();
                    iA0 = api.androidx.core.content.PermissionChecker.checkPermission(arg1, arg2, i1, i2, o0);
                    return iA0;
            }
        }
    }

    /** checkCallingPermission(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I */
    public static int checkCallingPermission(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Binder.getCallingPid();
                    i1 = api.android.os.Process.myPid();
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA0 = -1;
                    return iA0;
                case 2:
                    i0 = api.android.os.Binder.getCallingPid();
                    i1 = api.android.os.Binder.getCallingUid();
                    iA0 = api.androidx.core.content.PermissionChecker.checkPermission(arg1, arg2, i0, i1, arg3);
                    return iA0;
            }
        }
    }

    /** checkPermission(Landroid/content/Context;Ljava/lang/String;IILjava/lang/String;)I */
    public static int checkPermission(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.android.content.Context) arg1).checkPermission(arg2, arg3, arg4);
                    i0 = -1;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = api.androidx.core.app.AppOpsManagerCompat.permissionToOp(arg2);
                    arg3 = 0;
                    oA2 = null;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    if (arg5 != null) { block = 10; continue; }
                case 5:
                    arg5 = ((api.android.content.Context) arg1).getPackageManager();
                    arg5 = ((api.android.content.pm.PackageManager) arg5).getPackagesForUid(arg4);
                    if (arg5 == null) { block = 9; continue; }
                case 6:
                    i1 = java.lang.reflect.Array.getLength(arg5);
                    if (i1 > 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg5 = ((Object[]) arg5)[arg3];
                    block = 10; continue;
                case 9:
                    return i0;
                case 10:
                    i0 = api.android.os.Process.myUid();
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    if (i0 != arg4) { block = 13; continue; }
                case 11:
                    i0 = api.androidx.core.util.ObjectsCompat.$equals(o1, arg5);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    iA0 = api.androidx.core.app.AppOpsManagerCompat.checkOrNoteProxyOp(arg1, arg4, arg2, arg5);
                    block = 14; continue;
                case 13:
                    iA0 = api.androidx.core.app.AppOpsManagerCompat.noteProxyOpNoThrow(arg1, arg2, arg5);
                case 14:
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg3 = -2;
                case 17:
                    return arg3;
            }
        }
    }

    /** checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I */
    public static int checkSelfPermission(Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = api.android.os.Process.myPid();
        i1 = api.android.os.Process.myUid();
        o2 = ((api.android.content.Context) arg1).getPackageName();
        iA0 = api.androidx.core.content.PermissionChecker.checkPermission(arg1, arg2, i0, i1, o2);
        return iA0;
    }
}
