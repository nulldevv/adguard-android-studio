package lowered.androidx.profileinstaller;

/** ProfileVerifier.java (androidx.profileinstaller.ProfileVerifier) */
public final class ProfileVerifier {
    public static final String CUR_PROFILES_BASE_DIR = "/data/misc/profiles/cur/0/";
    public static final String PROFILE_FILE_NAME = "primary.prof";
    public static final String PROFILE_INSTALLED_CACHE_FILE_NAME = "profileInstalled";
    public static final String REF_PROFILES_BASE_DIR = "/data/misc/profiles/ref/";
    /** Ljava/lang/Object; */
    public static Object SYNC_OBJ;
    public static final String TAG = "ProfileVerifier";
    /** Landroidx/profileinstaller/ProfileVerifier$CompilationStatus; */
    public static Object sCompilationStatus;
    /** Landroidx/concurrent/futures/ResolvableFuture; */
    public static Object sFuture;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.androidx.concurrent.futures.ResolvableFuture.create();
        api.androidx.profileinstaller.ProfileVerifier.sFuture = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.profileinstaller.ProfileVerifier.SYNC_OBJ = o0;
        i0 = 0;
        o0 = null;
        api.androidx.profileinstaller.ProfileVerifier.sCompilationStatus = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getCompilationStatusAsync()LW4/a; */
    public static Object getCompilationStatusAsync() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.ProfileVerifier.sFuture;
        return o0;
    }

    /** getPackageLastUpdateTime(Landroid/content/Context;)J */
    public static long getPackageLastUpdateTime(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 33;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.profileinstaller.ProfileVerifier$Api33Impl.getPackageInfo(o0, arg1);
                    l0 = ((api.android.content.pm.PackageInfo) arg1).lastUpdateTime;
                    return l0;
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.android.content.pm.PackageManager) o0).getPackageInfo(arg1, i1);
                    l0 = ((api.android.content.pm.PackageInfo) arg1).lastUpdateTime;
                    return l0;
            }
        }
    }

    /** setCompilationStatus(IZZ)Landroidx/profileinstaller/ProfileVerifier$CompilationStatus; */
    public static Object setCompilationStatus(int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.profileinstaller.ProfileVerifier$CompilationStatus.$allocate();
        ((api.androidx.profileinstaller.ProfileVerifier$CompilationStatus) o0).$init(arg1, arg2, arg3);
        api.androidx.profileinstaller.ProfileVerifier.sCompilationStatus = o0;
        oA0 = api.androidx.profileinstaller.ProfileVerifier.sFuture;
        ((api.androidx.concurrent.futures.ResolvableFuture) oA0).set(o0);
        oA0 = api.androidx.profileinstaller.ProfileVerifier.sCompilationStatus;
        return oA0;
    }

    /** writeProfileVerification(Landroid/content/Context;)Landroidx/profileinstaller/ProfileVerifier$CompilationStatus; */
    public static Object writeProfileVerification(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.profileinstaller.ProfileVerifier.writeProfileVerification(arg1, i0);
        return arg1;
    }

    /** writeProfileVerification(Landroid/content/Context;Z)Landroidx/profileinstaller/ProfileVerifier$CompilationStatus; */
    public static Object writeProfileVerification$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0;
        long l4 = 0L, l6 = 0L, l9 = 0L, l10 = 0L, l14 = 0L, l16 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.profileinstaller.ProfileVerifier.sCompilationStatus;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o1 = api.androidx.profileinstaller.ProfileVerifier.SYNC_OBJ;
                    bridge.Runtime.lock(o1);
                    if (arg2 != 0) { block = 7; continue; }
                case 4:
                    try {
                        o0 = api.androidx.profileinstaller.ProfileVerifier.sCompilationStatus;
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 52; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        i0 = api.android.os.Build$VERSION.SDK_INT;
                        i2 = 30;
                        i3 = 0;
                        o3 = null;
                        if (i0 != i2) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i0 = 0x40000;
                        o0 = api.androidx.profileinstaller.ProfileVerifier.setCompilationStatus(i0, i3, i3);
                        bridge.Runtime.unlock(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = api.java.io.File.$allocate();
                        o2 = api.java.io.File.$allocate();
                        o4 = "/data/misc/profiles/ref/";
                        o5 = ((api.android.content.Context) arg1).getPackageName();
                        ((api.java.io.File) o2).$init$2(o4, o5);
                        o4 = "primary.prof";
                        ((api.java.io.File) o0).$init(o2, o4);
                        l4 = ((api.java.io.File) o0).length();
                        i0 = ((api.java.io.File) o0).exists();
                        l6 = 0L;
                        i2 = 1;
                        if (i0 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        i0 = Long.compare(l4, l6);
                        if (i0 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        i0 = i2;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        i0 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o8 = api.java.io.File.$allocate();
                        o9 = api.java.io.File.$allocate();
                        o10 = "/data/misc/profiles/cur/0/";
                        o11 = ((api.android.content.Context) arg1).getPackageName();
                        ((api.java.io.File) o9).$init$2(o10, o11);
                        o10 = "primary.prof";
                        ((api.java.io.File) o8).$init(o9, o10);
                        l16 = ((api.java.io.File) o8).length();
                        i8 = ((api.java.io.File) o8).exists();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    if (i8 == 0) { block = 17; continue; }
                case 15:
                    i6 = Long.compare(l16, l6);
                    if (i6 <= 0) { block = 17; continue; }
                case 16:
                    i6 = i2;
                    block = 18; continue;
                case 17:
                    i6 = i3;
                case 18:
                    try {
                        l14 = api.androidx.profileinstaller.ProfileVerifier.getPackageLastUpdateTime(arg1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 51; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    try {
                        o7 = api.java.io.File.$allocate();
                        o8 = ((api.android.content.Context) arg1).getFilesDir();
                        o9 = "profileInstalled";
                        ((api.java.io.File) o7).$init(o8, o9);
                        i8 = ((api.java.io.File) o7).exists();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 20:
                    if (i8 == 0) { block = 25; continue; }
                case 21:
                    try {
                        o8 = api.androidx.profileinstaller.ProfileVerifier$Cache.readFromFile(o7);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 22:
                    block = 26; continue;
                case 23:
                    i2 = 0x20000;
                case 24:
                    try {
                        o0 = api.androidx.profileinstaller.ProfileVerifier.setCompilationStatus(i2, i0, i6);
                        bridge.Runtime.unlock(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 25:
                    try {
                        i8 = 0;
                        o8 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 26:
                    try {
                        i9 = 2;
                        if (o8 == null) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 27:
                    try {
                        l10 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) o8).mPackageLastUpdateTime;
                        i10 = Long.compare(l10, l14);
                        if (i10 != 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 28:
                    try {
                        i10 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) o8).mResultCode;
                        if (i10 != i9) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 29:
                    try {
                        block = 31; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 30:
                    try {
                        i3 = i10;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 31:
                    try {
                        if (i0 == 0) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 32:
                    try {
                        i3 = i2;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 33:
                    try {
                        if (i6 == 0) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 34:
                    try {
                        i3 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 35:
                    try {
                        if (arg2 == 0) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 36:
                    try {
                        if (i6 == 0) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 37:
                    try {
                        if (i3 == i2) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 38:
                    try {
                        i3 = i9;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 39:
                    try {
                        if (o8 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 40:
                    try {
                        i10 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) o8).mResultCode;
                        if (i10 != i9) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 41:
                    try {
                        if (i3 != i2) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 42:
                    try {
                        l9 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) o8).mInstalledCurrentProfileSize;
                        i2 = Long.compare(l4, l9);
                        if (i2 >= 0) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 43:
                    try {
                        i3 = 3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 44:
                    try {
                        o2 = api.androidx.profileinstaller.ProfileVerifier$Cache.$allocate();
                        i12 = 1;
                        o11 = o2;
                        i13 = i3;
                        ((api.androidx.profileinstaller.ProfileVerifier$Cache) o11).$init(i12, i13, l14, l16);
                        if (o8 == null) { block = 47; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 45:
                    try {
                        i4 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) o8).$equals(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 46:
                    if (i4 != 0) { block = 50; continue; }
                case 47:
                    try {
                        ((api.androidx.profileinstaller.ProfileVerifier$Cache) o2).writeOnFile(o7);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 48:
                    block = 50; continue;
                case 49:
                    i3 = 0x30000;
                case 50:
                    try {
                        o0 = api.androidx.profileinstaller.ProfileVerifier.setCompilationStatus(i3, i0, i6);
                        bridge.Runtime.unlock(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 51:
                    try {
                        i2 = 0x10000;
                        o0 = api.androidx.profileinstaller.ProfileVerifier.setCompilationStatus(i2, i0, i6);
                        bridge.Runtime.unlock(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 52:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 53:
                    throw (Throwable) o0;
            }
        }
    }
}
