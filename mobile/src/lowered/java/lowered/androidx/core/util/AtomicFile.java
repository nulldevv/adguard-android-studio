package lowered.androidx.core.util;

/** AtomicFile.java (androidx.core.util.AtomicFile) */
public final class AtomicFile {
    public static final String LOG_TAG = "AtomicFile";
    /** Ljava/io/File; */
    public Object mBaseName;
    /** Ljava/io/File; */
    public Object mLegacyBackupName;
    /** Ljava/io/File; */
    public Object mNewName;

    /** <init>(Ljava/io/File;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.util.AtomicFile) self).mBaseName = arg1;
        o0 = api.java.io.File.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ((api.java.io.File) arg1).getPath();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ".new";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.File) o0).$init(o1);
        ((api.androidx.core.util.AtomicFile) self).mNewName = o0;
        o0 = api.java.io.File.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        arg1 = ((api.java.io.File) arg1).getPath();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ".bak";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.File) o0).$init(arg1);
        ((api.androidx.core.util.AtomicFile) self).mLegacyBackupName = o0;
        return;
    }

    /** rename(Ljava/io/File;Ljava/io/File;)V */
    public static void rename(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.File) arg2).isDirectory();
                    o1 = "AtomicFile";
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.io.File) arg2).delete();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to delete file which is a directory ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                case 3:
                    i0 = ((api.java.io.File) arg1).renameTo(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to rename ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = " to ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, arg1);
                case 5:
                    return;
            }
        }
    }

    /** sync(Ljava/io/FileOutputStream;)Z */
    public static int sync(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.io.FileOutputStream) arg1).getFD();
                        ((api.java.io.FileDescriptor) arg1).sync();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** delete()V */
    public static void delete(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
        ((api.java.io.File) o0).delete();
        o0 = ((api.androidx.core.util.AtomicFile) self).mNewName;
        ((api.java.io.File) o0).delete();
        o0 = ((api.androidx.core.util.AtomicFile) self).mLegacyBackupName;
        ((api.java.io.File) o0).delete();
        return;
    }

    /** failWrite(Ljava/io/FileOutputStream;)V */
    public static void failWrite(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.androidx.core.util.AtomicFile.sync(arg1);
                    o1 = "AtomicFile";
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "Failed to sync file output stream";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                case 4:
                    try {
                        ((api.java.io.FileOutputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    o0 = "Failed to close file output stream";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                case 7:
                    arg1 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    iA1 = ((api.java.io.File) arg1).delete();
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Failed to delete new file ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, arg1);
                case 9:
                    return;
            }
        }
    }

    /** finishWrite(Ljava/io/FileOutputStream;)V */
    public static void finishWrite(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.androidx.core.util.AtomicFile.sync(arg1);
                    o1 = "AtomicFile";
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "Failed to sync file output stream";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                case 4:
                    try {
                        ((api.java.io.FileOutputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    o0 = "Failed to close file output stream";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                case 7:
                    arg1 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    o0 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
                    api.androidx.core.util.AtomicFile.rename(arg1, o0);
                    return;
            }
        }
    }

    /** getBaseFile()Ljava/io/File; */
    public static Object getBaseFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
        return o0;
    }

    /** openRead()Ljava/io/FileInputStream; */
    public static Object openRead(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mLegacyBackupName;
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mLegacyBackupName;
                    o1 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
                    api.androidx.core.util.AtomicFile.rename(o0, o1);
                case 2:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    i0 = ((api.java.io.File) o0).delete();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to delete outdated new file ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "AtomicFile";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                case 6:
                    o0 = api.java.io.FileInputStream.$allocate();
                    o1 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
                    ((api.java.io.FileInputStream) o0).$init(o1);
                    o0 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o0, o1);
                    return o0;
            }
        }
    }

    /** readFully()[B */
    public static Object readFully(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.util.AtomicFile) self).openRead();
                case 1:
                    try {
                        i1 = ((api.java.io.FileInputStream) o0).available();
                        o1 = new byte[i1];
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i4 = java.lang.reflect.Array.getLength(o1);
                        i4 = i4 - i3;
                        i4 = ((api.java.io.FileInputStream) o0).read(o1, i3, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    if (i4 > 0) { block = 5; continue; }
                case 4:
                    ((api.java.io.FileInputStream) o0).close();
                    return o1;
                case 5:
                    i3 = i3 + i4;
                case 6:
                    try {
                        i4 = ((api.java.io.FileInputStream) o0).available();
                        i5 = java.lang.reflect.Array.getLength(o1);
                        i5 = i5 - i3;
                        if (i4 <= i5) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        i4 = i4 + i3;
                        o4 = new byte[i4];
                        api.java.lang.System.arraycopy(o1, i2, o4, i2, i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    o1 = o4;
                    block = 2; continue;
                case 9:
                    o1 = caughtError;
                    ((api.java.io.FileInputStream) o0).close();
                    throw (Throwable) o1;
            }
        }
    }

    /** startWrite()Ljava/io/FileOutputStream; */
    public static Object startWrite(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mLegacyBackupName;
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mLegacyBackupName;
                    o1 = ((api.androidx.core.util.AtomicFile) self).mBaseName;
                    api.androidx.core.util.AtomicFile.rename(o0, o1);
                case 2:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        o1 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                        ((api.java.io.FileOutputStream) o0).$init(o1);
                        o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o0, o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    o0 = ((api.java.io.File) o0).getParentFile();
                    i0 = ((api.java.io.File) o0).mkdirs();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        o1 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                        ((api.java.io.FileOutputStream) o0).$init(o1);
                        o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o0, o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return o0;
                case 7:
                    o0 = caughtError;
                    o1 = api.java.io.IOException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to create new file ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.IOException) o1).$init(o2, o0);
                    throw (Throwable) o1;
                case 8:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to create directory for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.core.util.AtomicFile) self).mNewName;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
