package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.RenameUtil */
public final class RenameUtil {
    public static String RENAMING_ERROR_URL;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        return;
    }

    /** areOnDifferentVolumes(Ljava/io/File;Ljava/io/File;)Ljava/lang/Boolean; */
    public static Object areOnDifferentVolumes(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.EnvUtil.isJDK7OrHigher();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 2:
                    o0 = ((api.java.io.File) arg2).getAbsoluteFile();
                    o0 = ((api.java.io.File) o0).getParentFile();
                    o1 = "Parent of target file [";
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = "] is null";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return o2;
                case 4:
                    i3 = ((api.java.io.File) o0).exists();
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = "] does not exist";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return o2;
                case 6:
                    try {
                        iA1 = api.ch.qos.logback.core.rolling.helper.FileStoreUtil.areOnSameFileStore(arg1, o0);
                        iA1 = iA1 ^ 1;
                        arg1 = api.java.lang.Boolean.valueOf(iA1);
                    } catch (caught.api.ch.qos.logback.core.rolling.RolloverFailure error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    arg1 = caughtError;
                    arg2 = "Error while checking file store equality";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg2, arg1);
                    return o2;
            }
        }
    }

    /** createMissingTargetDirsIfNecessary(Ljava/io/File;)V */
    public static void createMissingTargetDirsIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.FileUtil.createMissingParentDirectories(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.ch.qos.logback.core.rolling.RolloverFailure.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to create parent directories for [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.rolling.RolloverFailure) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** rename(Ljava/lang/String;Ljava/lang/String;)V */
    public static void rename(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$equals(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Source and target files are the same [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "]. Skipping.";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return;
                case 2:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(arg2);
                    ((api.ch.qos.logback.core.rolling.helper.RenameUtil) self).createMissingTargetDirsIfNecessary(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Renaming file [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o3 = "] to [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o3 = "]";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o2);
                    i2 = ((api.java.io.File) o0).renameTo(o1);
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to rename file [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o3 = "] as [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o3 = "].";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o2);
                    o0 = ((api.ch.qos.logback.core.rolling.helper.RenameUtil) self).areOnDifferentVolumes(o0, o1);
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = ((api.java.lang.Boolean) o1).$equals(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Detected different file systems for source [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "] and target [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = "]. Attempting rename by copying.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    ((api.ch.qos.logback.core.rolling.helper.RenameUtil) self).renameByCopying(arg1, arg2);
                    return;
                case 6:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Please consider leaving the [file] option of ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = api.ch.qos.logback.core.rolling.RollingFileAppender.class;
                    arg2 = ((api.java.lang.Class) arg2).getSimpleName();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " empty.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "See also ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = api.ch.qos.logback.core.rolling.helper.RenameUtil.RENAMING_ERROR_URL;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                case 7:
                    return;
                case 8:
                    arg2 = api.ch.qos.logback.core.rolling.RolloverFailure.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "File [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "] does not exist.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.rolling.RolloverFailure) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** renameByCopying(Ljava/lang/String;Ljava/lang/String;)V */
    public static void renameByCopying(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.util.FileUtil.$allocate();
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    ((api.ch.qos.logback.core.util.FileUtil) o0).$init(o1);
                    ((api.ch.qos.logback.core.util.FileUtil) o0).copy(arg1, arg2);
                    arg2 = api.java.io.File.$allocate();
                    ((api.java.io.File) arg2).$init(arg1);
                    iA2 = ((api.java.io.File) arg2).delete();
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not delete ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "c.q.l.co.rolling.helper.RenameUtil";
        return o0;
    }
}
