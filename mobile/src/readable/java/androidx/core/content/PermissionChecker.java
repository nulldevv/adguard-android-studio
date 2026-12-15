package androidx.core.content;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.util.ObjectsCompat;

public final class PermissionChecker {
    public static final int PERMISSION_DENIED = -1;
    public static final int PERMISSION_DENIED_APP_OP = -2;
    public static final int PERMISSION_GRANTED = 0;

    private PermissionChecker() {
    }

    public static int checkCallingOrSelfPermission(Context context, String text) {
        String packageName;
        if (Binder.getCallingPid() == Process.myPid()) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }

        return checkPermission(context, text, Binder.getCallingPid(), Binder.getCallingUid(), packageName);
    }

    public static int checkCallingPermission(Context context, String text, String text2) {
        return Binder.getCallingPid() == Process.myPid() ? -1 : checkPermission(context, text, Binder.getCallingPid(), Binder.getCallingUid(), text2);
    }

    public static int checkPermission(Context context, String text, int number, int number2, String packageName) {
        if (context.checkPermission(text, number, number2) == -1) {
            return -1;
        } else {
            String text2 = AppOpsManagerCompat.permissionToOp(text);
            byte octet = 0;
            if (text2 == null) {
                return 0;
            } else {
                text = packageName;
                if (packageName == null) {
                    String[] packageManager = context.getPackageManager().getPackagesForUid(number2);
                    if (packageManager == null || packageManager.length <= 0) {
                        return -1;
                    }

                    text = packageManager[0];
                }

                number = Process.myUid();
                packageName = context.getPackageName();
                if (number == number2 && ObjectsCompat.equals(packageName, text)) {
                    number = AppOpsManagerCompat.checkOrNoteProxyOp(context, number2, text2, text);
                } else {
                    number = AppOpsManagerCompat.noteProxyOpNoThrow(context, text2, text);
                }

                byte octet2;
                if (number == 0) {
                    octet2 = octet;
                } else {
                    octet2 = -2;
                }

                return octet2;
            }
        }
    }

    public static int checkSelfPermission(Context context, String text) {
        return checkPermission(context, text, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
