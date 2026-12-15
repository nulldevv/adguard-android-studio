package lowered.androidx.profileinstaller;

/** ProfileInstaller.java (androidx.profileinstaller.ProfileInstaller) */
public final class ProfileInstaller {
    public static final int DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST = 2;
    public static final int DIAGNOSTIC_CURRENT_PROFILE_EXISTS = 1;
    public static final int DIAGNOSTIC_PROFILE_IS_COMPRESSED = 5;
    public static final int DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST = 4;
    public static final int DIAGNOSTIC_REF_PROFILE_EXISTS = 3;
    /** Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback; */
    public static Object EMPTY_DIAGNOSTICS;
    /** Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback; */
    public static Object LOG_DIAGNOSTICS;
    public static final String PROFILE_BASE_DIR = "/data/misc/profiles/cur/0";
    public static final String PROFILE_FILE = "primary.prof";
    public static final String PROFILE_INSTALLER_SKIP_FILE_NAME = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
    public static final String PROFILE_META_LOCATION = "dexopt/baseline.profm";
    public static final String PROFILE_SOURCE_LOCATION = "dexopt/baseline.prof";
    public static final int RESULT_ALREADY_INSTALLED = 2;
    public static final int RESULT_BASELINE_PROFILE_NOT_FOUND = 6;
    public static final int RESULT_BENCHMARK_OPERATION_FAILURE = 15;
    public static final int RESULT_BENCHMARK_OPERATION_SUCCESS = 14;
    public static final int RESULT_BENCHMARK_OPERATION_UNKNOWN = 16;
    public static final int RESULT_DELETE_SKIP_FILE_SUCCESS = 11;
    public static final int RESULT_DESIRED_FORMAT_UNSUPPORTED = 5;
    public static final int RESULT_INSTALL_SKIP_FILE_SUCCESS = 10;
    public static final int RESULT_INSTALL_SUCCESS = 1;
    public static final int RESULT_IO_EXCEPTION = 7;
    public static final int RESULT_META_FILE_REQUIRED_BUT_NOT_FOUND = 9;
    public static final int RESULT_NOT_WRITABLE = 4;
    public static final int RESULT_PARSE_EXCEPTION = 8;
    public static final int RESULT_SAVE_PROFILE_SIGNALLED = 12;
    public static final int RESULT_SAVE_PROFILE_SKIPPED = 13;
    public static final int RESULT_UNSUPPORTED_ART_VERSION = 3;
    public static final String TAG = "ProfileInstaller";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.ProfileInstaller$1.$allocate();
        ((api.androidx.profileinstaller.ProfileInstaller$1) o0).$init();
        api.androidx.profileinstaller.ProfileInstaller.EMPTY_DIAGNOSTICS = o0;
        o0 = api.androidx.profileinstaller.ProfileInstaller$2.$allocate();
        ((api.androidx.profileinstaller.ProfileInstaller$2) o0).$init();
        api.androidx.profileinstaller.ProfileInstaller.LOG_DIAGNOSTICS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;ILjava/lang/Object;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.androidx.profileinstaller.ProfileInstaller.lambda$result$0(arg1, arg2, arg3);
        return;
    }

    /** b(Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;ILjava/lang/Object;)V */
    public static void b(Object arg1, int arg2, Object arg3) throws Throwable {
        api.androidx.profileinstaller.ProfileInstaller.lambda$diagnostic$1(arg1, arg2, arg3);
        return;
    }

    /** deleteProfileWrittenFor(Ljava/io/File;)Z */
    public static int deleteProfileWrittenFor(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.java.io.File.$allocate();
        o1 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
        ((api.java.io.File) o0).$init(arg1, o1);
        iA0 = ((api.java.io.File) o0).delete();
        return iA0;
    }

    /** deleteSkipFile(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;)V */
    public static void deleteSkipFile(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        arg1 = ((api.android.content.Context) arg1).getFilesDir();
        api.androidx.profileinstaller.ProfileInstaller.deleteProfileWrittenFor(arg1);
        iA0 = 11;
        i0 = 0;
        o0 = null;
        api.androidx.profileinstaller.ProfileInstaller.result(arg2, arg3, iA0, o0);
        return;
    }

    /** diagnostic(Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;ILjava/lang/Object;)V */
    public static void diagnostic(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.d.$allocate();
        ((api.androidx.profileinstaller.d) o0).$init(arg2, arg3, arg4);
        ((api.java.util.concurrent.Executor) arg1).execute(o0);
        return;
    }

    /** hasAlreadyWrittenProfileForThisInstall(Landroid/content/pm/PackageInfo;Ljava/io/File;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;)Z */
    public static int hasAlreadyWrittenProfileForThisInstall(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        long l2 = 0L, lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
                    ((api.java.io.File) o0).$init(arg2, o1);
                    iA1 = ((api.java.io.File) o0).exists();
                    i1 = 0;
                    o1 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    try {
                        arg2 = api.java.io.DataInputStream.$allocate();
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(o0);
                        o0 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o2, o0);
                        ((api.java.io.DataInputStream) arg2).$init(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 3:
                    try {
                        l2 = ((api.java.io.DataInputStream) arg2).readLong();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        ((api.java.io.InputStream) arg2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 5:
                    lA0 = ((api.android.content.pm.PackageInfo) arg1).lastUpdateTime;
                    iA0 = Long.compare(l2, lA0);
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    iA0 = 2;
                    iA1 = 0;
                    arg2 = null;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg3).onResultReceived(iA0, arg2);
                case 9:
                    return i1;
                case 10:
                    arg1 = caughtError;
                case 11:
                    try {
                        ((api.java.io.InputStream) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 15; continue;
                case 13:
                    arg2 = caughtError;
                case 14:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    return i1;
            }
        }
    }

    /** lambda$diagnostic$1(Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;ILjava/lang/Object;)V */
    public static void lambda$diagnostic$1(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg1).onDiagnosticReceived(arg2, arg3);
        return;
    }

    /** lambda$result$0(Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;ILjava/lang/Object;)V */
    public static void lambda$result$0(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg1).onResultReceived(arg2, arg3);
        return;
    }

    /** noteProfileWrittenFor(Landroid/content/pm/PackageInfo;Ljava/io/File;)V */
    public static void noteProfileWrittenFor(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
                    ((api.java.io.File) o0).$init(arg2, o1);
                case 1:
                    try {
                        arg2 = api.java.io.DataOutputStream.$allocate();
                        o1 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o1).$init(o0);
                        o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o1, o0);
                        ((api.java.io.DataOutputStream) arg2).$init(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        l0 = ((api.android.content.pm.PackageInfo) arg1).lastUpdateTime;
                        ((api.java.io.DataOutputStream) arg2).writeLong(l0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.OutputStream) arg2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    block = 11; continue;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        ((api.java.io.OutputStream) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    arg2 = caughtError;
                case 9:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    return;
            }
        }
    }

    /** result(Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;ILjava/lang/Object;)V */
    public static void result(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.c.$allocate();
        ((api.androidx.profileinstaller.c) o0).$init(arg2, arg3, arg4);
        ((api.java.util.concurrent.Executor) arg1).execute(o0);
        return;
    }

    /** transcodeAndWrite(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/pm/PackageInfo;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;)Z */
    public static int transcodeAndWrite(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.java.io.File.$allocate();
                    o0 = api.java.io.File.$allocate();
                    o1 = "/data/misc/profiles/cur/0";
                    ((api.java.io.File) o0).$init$2(o1, arg2);
                    arg2 = "primary.prof";
                    ((api.java.io.File) o7).$init(o0, arg2);
                    arg2 = api.androidx.profileinstaller.DeviceProfileWriter.$allocate();
                    o5 = "dexopt/baseline.prof";
                    o6 = "dexopt/baseline.profm";
                    o0 = arg2;
                    o1 = arg1;
                    o2 = arg6;
                    o3 = arg7;
                    o4 = arg5;
                    ((api.androidx.profileinstaller.DeviceProfileWriter) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    iA0 = ((api.androidx.profileinstaller.DeviceProfileWriter) arg2).deviceAllowsProfileInstallerAotWrites();
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg1 = ((api.androidx.profileinstaller.DeviceProfileWriter) arg2).read();
                    arg1 = ((api.androidx.profileinstaller.DeviceProfileWriter) arg1).transcodeIfNeeded();
                    iA0 = ((api.androidx.profileinstaller.DeviceProfileWriter) arg1).write();
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    api.androidx.profileinstaller.ProfileInstaller.noteProfileWrittenFor(arg3, arg4);
                case 4:
                    return iA0;
            }
        }
    }

    /** writeProfile(Landroid/content/Context;)V */
    public static void writeProfile(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.profileinstaller.b.$allocate();
        ((api.androidx.profileinstaller.b) o0).$init();
        o1 = api.androidx.profileinstaller.ProfileInstaller.EMPTY_DIAGNOSTICS;
        api.androidx.profileinstaller.ProfileInstaller.writeProfile(arg1, o0, o1);
        return;
    }

    /** writeProfile(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;)V */
    public static void writeProfile$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.profileinstaller.ProfileInstaller.writeProfile(arg1, arg2, arg3, i0);
        return;
    }

    /** writeProfile(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;Z)V */
    public static void writeProfile$3(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i6 = 0, i8 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    o2 = ((api.android.content.Context) o0).getPackageName();
                    o1 = ((api.android.content.Context) o0).getApplicationInfo();
                    o0 = ((api.android.content.Context) o0).getAssets();
                    o3 = api.java.io.File.$allocate();
                    o1 = ((api.android.content.pm.ApplicationInfo) o1).sourceDir;
                    ((api.java.io.File) o3).$init(o1);
                    o5 = ((api.java.io.File) o3).getName();
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    i8 = 0;
                    o8 = null;
                case 1:
                    try {
                        o3 = ((api.android.content.pm.PackageManager) o1).getPackageInfo(o2, i8);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    o4 = ((api.android.content.Context) arg1).getFilesDir();
                    o1 = "ProfileInstaller";
                    if (arg4 != 0) { block = 6; continue; }
                case 3:
                    i6 = api.androidx.profileinstaller.ProfileInstaller.hasAlreadyWrittenProfileForThisInstall(o3, o4, arg3);
                    if (i6 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Skipping profile installation for ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    api.android.util.Log.d(o1, arg2);
                    api.androidx.profileinstaller.ProfileVerifier.writeProfileVerification(arg1, i8);
                    block = 10; continue;
                case 6:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Installing profile for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o7 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    api.android.util.Log.d(o1, o6);
                    o1 = o0;
                    o6 = arg2;
                    o7 = arg3;
                    iA1 = api.androidx.profileinstaller.ProfileInstaller.transcodeAndWrite(o1, o2, o3, o4, o5, o6, o7);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    if (arg4 == 0) { block = 9; continue; }
                case 8:
                    i8 = 1;
                case 9:
                    api.androidx.profileinstaller.ProfileVerifier.writeProfileVerification(arg1, i8);
                case 10:
                    return;
                case 11:
                    arg2 = caughtError;
                    arg4 = 7;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg3).onResultReceived(arg4, arg2);
                    api.androidx.profileinstaller.ProfileVerifier.writeProfileVerification(arg1, i8);
                    return;
            }
        }
    }

    /** writeSkipFile(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;)V */
    public static void writeSkipFile(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    o0 = ((api.android.content.Context) o0).getPackageName();
                    o1 = ((api.android.content.Context) arg1).getPackageManager();
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o0 = ((api.android.content.pm.PackageManager) o1).getPackageInfo(o0, i2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getFilesDir();
                    api.androidx.profileinstaller.ProfileInstaller.noteProfileWrittenFor(o0, arg1);
                    iA0 = 10;
                    i0 = 0;
                    o0 = null;
                    api.androidx.profileinstaller.ProfileInstaller.result(arg2, arg3, iA0, o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    i0 = 7;
                    api.androidx.profileinstaller.ProfileInstaller.result(arg2, arg3, i0, arg1);
                    return;
            }
        }
    }
}
