package androidx.profileinstaller;

import android.content.Context;
import androidx.profileinstaller.BenchmarkOperation$Api24ContextHelper;
import androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics;
import java.io.File;

class BenchmarkOperation {
    private BenchmarkOperation() {
    }

    public static boolean deleteFilesRecursively(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        } else {
            File[] values = file.listFiles();
            if (values == null) {
                return false;
            } else {
                int number = values.length;
                int number2 = 0;

                boolean flag;
                for (flag = true; number2 < number; number2++) {
                    flag = deleteFilesRecursively(values[number2]) && flag;
                }

                return flag;
            }
        }
    }

    public static void dropShaderCache(Context context, ProfileInstallReceiver$ResultDiagnostics resultDiagnostics) {
        if (deleteFilesRecursively(BenchmarkOperation$Api24ContextHelper.getDeviceProtectedCodeCacheDir(context))) {
            resultDiagnostics.onResultReceived(14, null);
        } else {
            resultDiagnostics.onResultReceived(15, null);
        }
    }
}
