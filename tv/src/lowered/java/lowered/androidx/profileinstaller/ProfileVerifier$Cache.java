package lowered.androidx.profileinstaller;

/** ProfileVerifier.java (androidx.profileinstaller.ProfileVerifier$Cache) */
public final class ProfileVerifier$Cache {
    public static final int SCHEMA = 1;
    public long mInstalledCurrentProfileSize;
    public long mPackageLastUpdateTime;
    public int mResultCode;
    public int mSchema;

    /** <init>(IIJJ)V */
    public static void initialize(Object self, int arg1, int arg2, long arg3, long arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mSchema = arg1;
        ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mResultCode = arg2;
        ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mPackageLastUpdateTime = arg3;
        ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mInstalledCurrentProfileSize = arg4;
        return;
    }

    /** readFromFile(Ljava/io/File;)Landroidx/profileinstaller/ProfileVerifier$Cache; */
    public static Object readFromFile(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.DataInputStream.$allocate();
                    o1 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) o1).$init(arg1);
                    arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o1, arg1);
                    ((api.java.io.DataInputStream) o0).$init(arg1);
                case 1:
                    try {
                        arg1 = api.androidx.profileinstaller.ProfileVerifier$Cache.$allocate();
                        i2 = ((api.java.io.DataInputStream) o0).readInt();
                        i3 = ((api.java.io.DataInputStream) o0).readInt();
                        l4 = ((api.java.io.DataInputStream) o0).readLong();
                        l6 = ((api.java.io.DataInputStream) o0).readLong();
                        o1 = arg1;
                        ((api.androidx.profileinstaller.ProfileVerifier$Cache) o1).$init(i2, i3, l4, l6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.InputStream) o0).close();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.java.io.InputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 3:
                    i2 = (arg1 instanceof api.androidx.profileinstaller.ProfileVerifier$Cache ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.profileinstaller.ProfileVerifier$Cache.class);
                    i2 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mResultCode;
                    i3 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) arg1).mResultCode;
                    if (i2 != i3) { block = 10; continue; }
                case 6:
                    l2 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mPackageLastUpdateTime;
                    l4 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) arg1).mPackageLastUpdateTime;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 10; continue; }
                case 7:
                    i2 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mSchema;
                    i3 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) arg1).mSchema;
                    if (i2 != i3) { block = 10; continue; }
                case 8:
                    l2 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mInstalledCurrentProfileSize;
                    l4 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) arg1).mInstalledCurrentProfileSize;
                    iA1 = Long.compare(l2, l4);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    return i0;
                case 12:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        i0 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mResultCode;
        o0 = api.java.lang.Integer.valueOf(i0);
        l1 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mPackageLastUpdateTime;
        o1 = api.java.lang.Long.valueOf(l1);
        i2 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mSchema;
        o2 = api.java.lang.Integer.valueOf(i2);
        l3 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mInstalledCurrentProfileSize;
        o3 = api.java.lang.Long.valueOf(l3);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
        i0 = api.java.util.Objects.hash(o0);
        return i0;
    }

    /** writeOnFile(Ljava/io/File;)V */
    public static void writeOnFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.File) arg1).delete();
                    o0 = api.java.io.DataOutputStream.$allocate();
                    o1 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o1).$init(arg1);
                    arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o1, arg1);
                    ((api.java.io.DataOutputStream) o0).$init(arg1);
                case 1:
                    try {
                        iA1 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mSchema;
                        ((api.java.io.DataOutputStream) o0).writeInt(iA1);
                        iA1 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mResultCode;
                        ((api.java.io.DataOutputStream) o0).writeInt(iA1);
                        l1 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mPackageLastUpdateTime;
                        ((api.java.io.DataOutputStream) o0).writeLong(l1);
                        l1 = ((api.androidx.profileinstaller.ProfileVerifier$Cache) self).mInstalledCurrentProfileSize;
                        ((api.java.io.DataOutputStream) o0).writeLong(l1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.OutputStream) o0).close();
                    return;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }
}
