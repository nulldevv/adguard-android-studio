package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.Compressor */
public final class Compressor {
    public static final int BUFFER_SIZE = 8192;
    /** Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public Object compressionMode;

    /** <init>(Lch/qos/logback/core/rolling/helper/CompressionMode;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        ((api.ch.qos.logback.core.rolling.helper.Compressor) self).compressionMode = arg1;
        return;
    }

    /** computeFileNameStrWithoutCompSuffix(Ljava/lang/String;Lch/qos/logback/core/rolling/helper/CompressionMode;)Ljava/lang/String; */
    public static Object computeFileNameStrWithoutCompSuffix(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.ch.qos.logback.core.rolling.helper.Compressor$1.$SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    if (iA1 == i1) { block = 9; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 5; continue; }
                case 2:
                    if (iA1 != i3) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Execution should not reach this point";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg2 = ".zip";
                    iA1 = ((api.java.lang.String) arg1).endsWith(arg2);
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    i0 = i0 + -4;
                case 7:
                    arg1 = ((api.java.lang.String) arg1).substring(i2, i0);
                case 8:
                    return arg1;
                case 9:
                    arg2 = ".gz";
                    iA1 = ((api.java.lang.String) arg1).endsWith(arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i0 = i0 - i3;
                    block = 7; continue;
                case 11:
                    return arg1;
            }
        }
    }

    /** gzCompress(Ljava/lang/String;Ljava/lang/String;)V */
    public static void gzCompress(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i8 = 0, i9 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "].";
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(arg1);
                    i2 = ((api.java.io.File) o1).exists();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The file to compress named [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "] does not exist.";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) arg2).$init(arg1, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg2);
                    return;
                case 2:
                    o2 = ".gz";
                    i3 = ((api.java.lang.String) arg2).endsWith(o2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 4:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(arg2);
                    i3 = ((api.java.io.File) o2).exists();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "The target compressed file named [";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = "] exist already. Aborting file compression.";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return;
                case 6:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "GZ compressing [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o4 = "] as [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o5 = "]";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o3);
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) self).createMissingTargetDirsIfNecessary(o2);
                    i3 = 0;
                    o3 = null;
                case 7:
                    try {
                        o6 = api.java.io.BufferedInputStream.$allocate();
                        o7 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o7).$init$2(arg1);
                        o7 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(o7, arg1);
                        ((api.java.io.BufferedInputStream) o6).$init(o7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 8:
                    try {
                        o7 = api.java.util.zip.GZIPOutputStream.$allocate();
                        o8 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o8).$init$3(arg2);
                        o8 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.d(o8, arg2);
                        ((api.java.util.zip.GZIPOutputStream) o7).$init(o8);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 9:
                    i3 = 8192;
                case 10:
                    try {
                        o3 = new byte[i3];
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        i8 = ((api.java.io.InputStream) o6).read(o3);
                        i9 = -1;
                        if (i8 == i9) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        i9 = 0;
                        o9 = null;
                        ((api.java.util.zip.GZIPOutputStream) o7).write(o3, i9, i8);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o3 = o6;
                        block = 34; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o2 = caughtError;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o3 = o6;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o8 = "Done ZIP compressing [";
                        ((api.java.lang.StringBuilder) o3).append(o8);
                        ((api.java.lang.StringBuilder) o3).append$2(o1);
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        ((api.java.lang.StringBuilder) o3).append(o5);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        ((api.java.io.BufferedInputStream) o6).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        ((api.java.io.OutputStream) o7).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 20:
                    block = 30; continue;
                case 21:
                    arg1 = caughtError;
                    o7 = o3;
                    block = 14; continue;
                case 22:
                    o2 = caughtError;
                    o7 = o3;
                    block = 16; continue;
                case 23:
                    arg1 = caughtError;
                    o7 = o3;
                    block = 34; continue;
                case 24:
                    o2 = caughtError;
                    o7 = o3;
                case 25:
                    try {
                        o4 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Error occurred while compressing [";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(arg1);
                        o6 = "] into [";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(arg2);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        arg2 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.ch.qos.logback.core.status.ErrorStatus) o4).$init(arg2, self, o2);
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 33; continue;
                    }
                case 26:
                    if (o3 == null) { block = 28; continue; }
                case 27:
                    try {
                        ((api.java.io.BufferedInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    if (o7 == null) { block = 30; continue; }
                case 29:
                    block = 19; continue;
                case 30:
                    iA2 = ((api.java.io.File) o1).delete();
                    if (iA2 != 0) { block = 32; continue; }
                case 31:
                    arg2 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not delete [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) arg2).$init(arg1, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg2);
                case 32:
                    return;
                case 33:
                    arg1 = caughtError;
                case 34:
                    if (o3 == null) { block = 36; continue; }
                case 35:
                    try {
                        ((api.java.io.BufferedInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 36; continue;
                    }
                case 36:
                    if (o7 == null) { block = 38; continue; }
                case 37:
                    try {
                        ((api.java.io.OutputStream) o7).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 38:
                    throw (Throwable) arg1;
            }
        }
    }

    /** zipCompress(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void zipCompress(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "].";
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(arg1);
                    i2 = ((api.java.io.File) o1).exists();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "The file to compress named [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "] does not exist.";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) arg2).$init(arg1, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg2);
                    return;
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    arg2 = "The innerEntryName parameter cannot be null";
                    ((api.ch.qos.logback.core.status.WarnStatus) arg1).$init(arg2, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg1);
                    return;
                case 4:
                    o2 = ".zip";
                    i3 = ((api.java.lang.String) arg2).endsWith(o2);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                case 6:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(arg2);
                    i3 = ((api.java.io.File) o2).exists();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "The target compressed file named [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "] exist already.";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) arg1).$init(arg2, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg1);
                    return;
                case 8:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "ZIP compressing [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o4 = "] as [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o5 = "]";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o3);
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) self).createMissingTargetDirsIfNecessary(o2);
                    i3 = 0;
                    o3 = null;
                case 9:
                    try {
                        o6 = api.java.io.BufferedInputStream.$allocate();
                        o7 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o7).$init$2(arg1);
                        o7 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(o7, arg1);
                        ((api.java.io.BufferedInputStream) o6).$init(o7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 10:
                    try {
                        o7 = api.java.util.zip.ZipOutputStream.$allocate();
                        o8 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o8).$init$3(arg2);
                        o8 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.d(o8, arg2);
                        ((api.java.util.zip.ZipOutputStream) o7).$init(o8);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 11:
                    try {
                        arg3 = ((api.ch.qos.logback.core.rolling.helper.Compressor) self).computeZipEntry(arg3);
                        ((api.java.util.zip.ZipOutputStream) o7).putNextEntry(arg3);
                        iA3 = 8192;
                        arg3 = new byte[iA3];
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        i3 = ((api.java.io.InputStream) o6).read(arg3);
                        i8 = -1;
                        if (i3 == i8) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        i8 = 0;
                        o8 = null;
                        ((api.java.util.zip.ZipOutputStream) o7).write(arg3, i8, i3);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        arg1 = caughtError;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        o3 = o6;
                        block = 35; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        arg3 = caughtError;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        o3 = o6;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    try {
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o3 = "Done ZIP compressing [";
                        ((api.java.lang.StringBuilder) arg3).append(o3);
                        ((api.java.lang.StringBuilder) arg3).append$2(o1);
                        ((api.java.lang.StringBuilder) arg3).append(o4);
                        ((api.java.lang.StringBuilder) arg3).append$2(o2);
                        ((api.java.lang.StringBuilder) arg3).append(o5);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 19:
                    try {
                        ((api.java.io.BufferedInputStream) o6).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        ((api.java.util.zip.ZipOutputStream) o7).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 21:
                    block = 31; continue;
                case 22:
                    arg1 = caughtError;
                    o7 = o3;
                    block = 15; continue;
                case 23:
                    arg3 = caughtError;
                    o7 = o3;
                    block = 17; continue;
                case 24:
                    arg1 = caughtError;
                    o7 = o3;
                    block = 35; continue;
                case 25:
                    arg3 = caughtError;
                    o7 = o3;
                case 26:
                    try {
                        o2 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Error occurred while compressing [";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(arg1);
                        o5 = "] into [";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(arg2);
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        arg2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.ch.qos.logback.core.status.ErrorStatus) o2).$init(arg2, self, arg3);
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 27:
                    if (o3 == null) { block = 29; continue; }
                case 28:
                    try {
                        ((api.java.io.BufferedInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 29:
                    if (o7 == null) { block = 31; continue; }
                case 30:
                    block = 20; continue;
                case 31:
                    iA2 = ((api.java.io.File) o1).delete();
                    if (iA2 != 0) { block = 33; continue; }
                case 32:
                    arg2 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Could not delete [";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.status.WarnStatus) arg2).$init(arg1, self);
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addStatus(arg2);
                case 33:
                    return;
                case 34:
                    arg1 = caughtError;
                case 35:
                    if (o3 == null) { block = 37; continue; }
                case 36:
                    try {
                        ((api.java.io.BufferedInputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 37; continue;
                    }
                case 37:
                    if (o7 == null) { block = 39; continue; }
                case 38:
                    try {
                        ((api.java.util.zip.ZipOutputStream) o7).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 39:
                    throw (Throwable) arg1;
            }
        }
    }

    /** asyncCompress(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/Future; */
    public static Object asyncCompress(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.Compressor$CompressionRunnable.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.Compressor$CompressionRunnable) o0).$init(self, arg1, arg2, arg3);
        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        arg1 = ((api.ch.qos.logback.core.Context) arg1).getScheduledExecutorService();
        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit$2(o0);
        return arg1;
    }

    /** compress(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void compress(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.rolling.helper.Compressor$1.$SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.Compressor) self).compressionMode;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    iA1 = 3;
                    if (i0 == iA1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "compress method called in NONE compression mode";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) self).zipCompress(arg1, arg2, arg3);
                    block = 7; continue;
                case 6:
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) self).gzCompress(arg1, arg2);
                case 7:
                    return;
            }
        }
    }

    /** computeZipEntry(Ljava/io/File;)Ljava/util/zip/ZipEntry; */
    public static Object computeZipEntry(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.io.File) arg1).getName();
        arg1 = ((api.ch.qos.logback.core.rolling.helper.Compressor) self).computeZipEntry(arg1);
        return arg1;
    }

    /** computeZipEntry(Ljava/lang/String;)Ljava/util/zip/ZipEntry; */
    public static Object computeZipEntry$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.Compressor) self).compressionMode;
        arg1 = api.ch.qos.logback.core.rolling.helper.Compressor.computeFileNameStrWithoutCompSuffix(arg1, o0);
        o0 = api.java.util.zip.ZipEntry.$allocate();
        ((api.java.util.zip.ZipEntry) o0).$init(arg1);
        return o0;
    }

    /** createMissingTargetDirsIfNecessary(Ljava/io/File;)V */
    public static void createMissingTargetDirsIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.FileUtil.createMissingParentDirectories(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to create parent directories for [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }
}
