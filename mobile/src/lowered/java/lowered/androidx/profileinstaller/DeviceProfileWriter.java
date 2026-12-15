package lowered.androidx.profileinstaller;

/** DeviceProfileWriter.java (androidx.profileinstaller.DeviceProfileWriter) */
public final class DeviceProfileWriter {
    public String mApkName;
    /** Landroid/content/res/AssetManager; */
    public Object mAssetManager;
    /** Ljava/io/File; */
    public Object mCurProfile;
    /** [B */
    public byte[] mDesiredVersion;
    public boolean mDeviceSupportsAotProfile;
    /** Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback; */
    public Object mDiagnostics;
    /** Ljava/util/concurrent/Executor; */
    public Object mExecutor;
    /** [Landroidx/profileinstaller/DexProfileData; */
    public Object[] mProfile;
    public String mProfileMetaSourceLocation;
    public String mProfileSourceLocation;
    /** [B */
    public byte[] mTranscodedProfile;

    /** <init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/ProfileInstaller$DiagnosticsCallback;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDeviceSupportsAotProfile = i0;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mAssetManager = arg1;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mExecutor = arg2;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics = arg3;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mApkName = arg4;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfileSourceLocation = arg5;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfileMetaSourceLocation = arg6;
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mCurProfile = arg7;
        arg1 = api.androidx.profileinstaller.DeviceProfileWriter.desiredVersion();
        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDesiredVersion = arg1;
        return;
    }

    /** a(Landroidx/profileinstaller/DeviceProfileWriter;ILjava/lang/Object;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.profileinstaller.DeviceProfileWriter) arg1).lambda$result$0(arg2, arg3);
        return;
    }

    /** addMetadata([Landroidx/profileinstaller/DexProfileData;[B)Landroidx/profileinstaller/DeviceProfileWriter; */
    public static Object addMetadata(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mAssetManager;
                        o2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfileMetaSourceLocation;
                        o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).openStreamFromAssets(o1, o2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o1 == null) { block = 15; continue; }
                case 3:
                    try {
                        o2 = api.androidx.profileinstaller.ProfileTranscoder.MAGIC_PROFM;
                        o2 = api.androidx.profileinstaller.ProfileTranscoder.readHeader(o1, o2);
                        arg1 = api.androidx.profileinstaller.ProfileTranscoder.readMeta(o1, o2, arg2, arg1);
                        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return self;
                case 6:
                    arg1 = caughtError;
                    block = 18; continue;
                case 7:
                    arg1 = caughtError;
                    block = 19; continue;
                case 8:
                    arg1 = caughtError;
                    block = 20; continue;
                case 9:
                    arg1 = caughtError;
                case 10:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    arg2 = caughtError;
                case 13:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        if (o1 == null) { block = 21; continue; }
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    block = 21; continue;
                case 18:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o0;
                    arg2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i1 = 8;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg2).onResultReceived(i1, arg1);
                    block = 21; continue;
                case 19:
                    arg2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i1 = 7;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg2).onResultReceived(i1, arg1);
                    block = 21; continue;
                case 20:
                    arg2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i1 = 9;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg2).onResultReceived(i1, arg1);
                case 21:
                    return o0;
            }
        }
    }

    /** assertDeviceAllowsProfileInstallerAotWritesCalled()V */
    public static void assertDeviceAllowsProfileInstallerAotWritesCalled(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDeviceSupportsAotProfile;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** desiredVersion()[B */
    public static Object desiredVersion() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    switch (i0) {
                        case 28: block = 5; continue;
                        case 29: block = 5; continue;
                        case 30: block = 5; continue;
                        case 31: block = 4; continue;
                        case 32: block = 4; continue;
                        case 33: block = 4; continue;
                        case 34: block = 4; continue;
                    }
                case 3:
                    return o2;
                case 4:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V015_S;
                    return o0;
                case 5:
                    o0 = api.androidx.profileinstaller.ProfileVersion.V010_P;
                    return o0;
            }
        }
    }

    /** getProfileInputStream(Landroid/content/res/AssetManager;)Ljava/io/InputStream; */
    public static Object getProfileInputStream(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfileSourceLocation;
                        arg1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).openStreamFromAssets(arg1, o0);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 7; continue;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i1 = 7;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o0).onResultReceived(i1, arg1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i1 = 6;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o0).onResultReceived(i1, arg1);
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** lambda$result$0(ILjava/lang/Object;)V */
    public static void lambda$result$0(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
        ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o0).onResultReceived(arg1, arg2);
        return;
    }

    /** openStreamFromAssets(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/InputStream; */
    public static Object openStreamFromAssets(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.res.AssetManager) arg1).openFd(arg2);
                        arg1 = ((api.android.content.res.AssetFileDescriptor) arg1).createInputStream();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 6; continue;
                case 2:
                    arg1 = caughtError;
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = "compressed";
                    iA1 = ((api.java.lang.String) arg1).contains(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i0 = 5;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) arg1).onDiagnosticReceived(i0, arg2);
                case 5:
                    arg1 = arg2;
                case 6:
                    return arg1;
            }
        }
    }

    /** readProfileInternal(Ljava/io/InputStream;)[Landroidx/profileinstaller/DexProfileData; */
    public static Object readProfileInternal(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                case 1:
                    try {
                        o1 = api.androidx.profileinstaller.ProfileTranscoder.MAGIC_PROF;
                        o1 = api.androidx.profileinstaller.ProfileTranscoder.readHeader(arg1, o1);
                        o2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mApkName;
                        o1 = api.androidx.profileinstaller.ProfileTranscoder.readProfile(arg1, o1, o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 15; continue;
                case 4:
                    arg1 = caughtError;
                    o2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o2).onResultReceived(i0, arg1);
                    block = 15; continue;
                case 5:
                    o1 = caughtError;
                    block = 16; continue;
                case 6:
                    o1 = caughtError;
                    block = 8; continue;
                case 7:
                    o1 = caughtError;
                    block = 12; continue;
                case 8:
                    try {
                        o2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                        i3 = 8;
                        ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o2).onResultReceived(i3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 14; continue;
                case 11:
                    arg1 = caughtError;
                    o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o1).onResultReceived(i0, arg1);
                    block = 14; continue;
                case 12:
                    try {
                        o2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                        ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o2).onResultReceived(i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    i1 = 0;
                    o1 = null;
                case 15:
                    return o1;
                case 16:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 19; continue;
                case 18:
                    arg1 = caughtError;
                    o2 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o2).onResultReceived(i0, arg1);
                case 19:
                    throw (Throwable) o1;
            }
        }
    }

    /** requiresMetadata()Z */
    public static int requiresMetadata() throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    switch (i0) {
                        case 31: block = 4; continue;
                        case 32: block = 4; continue;
                        case 33: block = 4; continue;
                        case 34: block = 4; continue;
                    }
                case 3:
                    return i2;
                case 4:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** result(ILjava/lang/Object;)V */
    public static void result(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mExecutor;
        o1 = api.androidx.profileinstaller.a.$allocate();
        ((api.androidx.profileinstaller.a) o1).$init(self, arg1, arg2);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        return;
    }

    /** deviceAllowsProfileInstallerAotWrites()Z */
    public static int deviceAllowsProfileInstallerAotWrites(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDesiredVersion;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = 3;
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).result(i2, o0);
                    return i1;
                case 2:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mCurProfile;
                    i0 = ((api.java.io.File) o0).exists();
                    i2 = 0;
                    o2 = null;
                    i3 = 4;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mCurProfile;
                    i0 = ((api.java.io.File) o0).canWrite();
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).result(i3, o2);
                    return i1;
                case 5:
                    try {
                        o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mCurProfile;
                        ((api.java.io.File) o0).createNewFile();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    i0 = 1;
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDeviceSupportsAotProfile = i0;
                    return i0;
                case 7:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).result(i3, o2);
                    return i1;
            }
        }
    }

    /** read()Landroidx/profileinstaller/DeviceProfileWriter; */
    public static Object read(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).assertDeviceAllowsProfileInstallerAotWritesCalled();
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDesiredVersion;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mAssetManager;
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).getProfileInputStream(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).readProfileInternal(o0);
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o0;
                case 4:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i1 = api.androidx.profileinstaller.DeviceProfileWriter.requiresMetadata();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDesiredVersion;
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).addMetadata(o0, o1);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    return self;
            }
        }
    }

    /** transcodeIfNeeded()Landroidx/profileinstaller/DeviceProfileWriter; */
    public static Object transcodeIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile;
                    o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDesiredVersion;
                    if (o0 == null) { block = 23; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 23; continue;
                case 3:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).assertDeviceAllowsProfileInstallerAotWritesCalled();
                    i2 = 0;
                    o2 = null;
                case 4:
                    try {
                        o3 = api.java.io.ByteArrayOutputStream.$allocate();
                        ((api.java.io.ByteArrayOutputStream) o3).$init();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        api.androidx.profileinstaller.ProfileTranscoder.writeHeader(o3, o1);
                        i0 = api.androidx.profileinstaller.ProfileTranscoder.transcodeAndWriteBody(o3, o1, o0);
                        if (i0 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                        i1 = 5;
                        ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o0).onResultReceived(i1, o2);
                        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return self;
                case 9:
                    o0 = caughtError;
                    block = 20; continue;
                case 10:
                    o0 = caughtError;
                    block = 21; continue;
                case 11:
                    o0 = caughtError;
                    block = 15; continue;
                case 12:
                    try {
                        o0 = ((api.java.io.ByteArrayOutputStream) o3).toByteArray();
                        ((api.androidx.profileinstaller.DeviceProfileWriter) self).mTranscodedProfile = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    block = 22; continue;
                case 15:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 19; continue;
                case 17:
                    o1 = caughtError;
                case 18:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i3 = 8;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o1).onResultReceived(i3, o0);
                    block = 22; continue;
                case 21:
                    o1 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mDiagnostics;
                    i3 = 7;
                    ((api.androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) o1).onResultReceived(i3, o0);
                case 22:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o2;
                case 23:
                    return self;
            }
        }
    }

    /** write()Z */
    public static int write(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mTranscodedProfile;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).assertDeviceAllowsProfileInstallerAotWritesCalled();
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        o3 = api.java.io.ByteArrayInputStream.$allocate();
                        ((api.java.io.ByteArrayInputStream) o3).$init(o0);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        o4 = ((api.androidx.profileinstaller.DeviceProfileWriter) self).mCurProfile;
                        ((api.java.io.FileOutputStream) o0).$init(o4);
                        o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o0, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        api.androidx.profileinstaller.Encoding.writeAll(o3, o0);
                        i4 = 1;
                        ((api.androidx.profileinstaller.DeviceProfileWriter) self).result(i4, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mTranscodedProfile = o2;
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o2;
                    return i4;
                case 9:
                    o0 = caughtError;
                    block = 31; continue;
                case 10:
                    o0 = caughtError;
                    block = 24; continue;
                case 11:
                    o0 = caughtError;
                    block = 27; continue;
                case 12:
                    o0 = caughtError;
                    block = 19; continue;
                case 13:
                    o4 = caughtError;
                case 14:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    o0 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) o4).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 23; continue;
                case 21:
                    o3 = caughtError;
                case 22:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(o3);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        throw (Throwable) o0;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    i3 = 7;
                case 25:
                    try {
                        ((api.androidx.profileinstaller.DeviceProfileWriter) self).result(i3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 26:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mTranscodedProfile = o2;
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o2;
                    block = 30; continue;
                case 27:
                    i3 = 6;
                case 28:
                    try {
                        ((api.androidx.profileinstaller.DeviceProfileWriter) self).result(i3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 29:
                    block = 26; continue;
                case 30:
                    return i1;
                case 31:
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mTranscodedProfile = o2;
                    ((api.androidx.profileinstaller.DeviceProfileWriter) self).mProfile = o2;
                    throw (Throwable) o0;
            }
        }
    }
}
