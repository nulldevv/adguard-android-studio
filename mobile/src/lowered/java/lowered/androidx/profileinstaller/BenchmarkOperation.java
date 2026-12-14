package lowered.androidx.profileinstaller;

/** androidx.profileinstaller.BenchmarkOperation */
public final class BenchmarkOperation {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** deleteFilesRecursively(Ljava/io/File;)Z */
    public static int deleteFilesRecursively(Object arg1) throws Throwable {
        Object o0 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.File) arg1).isDirectory();
                    i1 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    arg1 = ((api.java.io.File) arg1).listFiles();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i0;
                    i4 = i1;
                case 4:
                    if (i3 >= i2) { block = 10; continue; }
                case 5:
                    o5 = ((Object[]) arg1)[i3];
                    i5 = api.androidx.profileinstaller.BenchmarkOperation.deleteFilesRecursively(o5);
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = i1;
                    block = 9; continue;
                case 8:
                    i4 = i0;
                case 9:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 10:
                    return i4;
                case 11:
                    ((api.java.io.File) arg1).delete();
                    return i1;
            }
        }
    }

    /** dropShaderCache(Landroid/content/Context;Landroidx/profileinstaller/ProfileInstallReceiver$ResultDiagnostics;)V */
    public static void dropShaderCache(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.profileinstaller.BenchmarkOperation$Api24ContextHelper.getDeviceProtectedCodeCacheDir(arg1);
                    iA0 = api.androidx.profileinstaller.BenchmarkOperation.deleteFilesRecursively(arg1);
                    i0 = 0;
                    o0 = null;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 14;
                    ((api.androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics) arg2).onResultReceived(iA0, o0);
                    block = 3; continue;
                case 2:
                    iA0 = 15;
                    ((api.androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics) arg2).onResultReceived(iA0, o0);
                case 3:
                    return;
            }
        }
    }
}
