package lowered.androidx.security.crypto;

/** EncryptedFile.java (androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) */
public final class EncryptedFile$EncryptedFileInputStream {
    /** Ljava/io/InputStream; */
    public Object mEncryptedInputStream;
    /** Ljava/lang/Object; */
    public Object mLock;

    /** <init>(Ljava/io/FileDescriptor;Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.io.FileInputStream) self).$init$3(arg1);
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mLock = arg1;
        ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream = arg2;
        return;
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        i0 = ((api.java.io.InputStream) o0).available();
        return i0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        ((api.java.io.InputStream) o0).close();
        return;
    }

    /** getChannel()Ljava/nio/channels/FileChannel; */
    public static Object getChannel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "For encrypted files, please open the relevant FileInput/FileOutputStream.";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** mark(I)V */
    public static void mark(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
                        ((api.java.io.InputStream) o1).mark(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA1;
            }
        }
    }

    /** markSupported()Z */
    public static int markSupported(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        i0 = ((api.java.io.InputStream) o0).markSupported();
        return i0;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        i0 = ((api.java.io.InputStream) o0).read();
        return i0;
    }

    /** read([B)I */
    public static int read$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        iA1 = ((api.java.io.InputStream) o0).read(arg1);
        return iA1;
    }

    /** read([BII)I */
    public static int read$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        iA1 = ((api.java.io.InputStream) o0).read(arg1, arg2, arg3);
        return iA1;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
                        ((api.java.io.InputStream) o1).reset();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) self).mEncryptedInputStream;
        arg1 = ((api.java.io.InputStream) o0).skip(arg1);
        return arg1;
    }
}
