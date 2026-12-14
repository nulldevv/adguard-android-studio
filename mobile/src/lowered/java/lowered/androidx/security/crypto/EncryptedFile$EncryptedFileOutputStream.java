package lowered.androidx.security.crypto;

/** androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream */
public final class EncryptedFile$EncryptedFileOutputStream {
    /** Ljava/io/OutputStream; */
    public Object mEncryptedOutputStream;

    /** <init>(Ljava/io/FileDescriptor;Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.io.FileOutputStream) self).$init$2(arg1);
        ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) self).mEncryptedOutputStream = arg2;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) self).mEncryptedOutputStream;
        ((api.java.io.OutputStream) o0).close();
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) self).mEncryptedOutputStream;
        ((api.java.io.OutputStream) o0).flush();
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

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) self).mEncryptedOutputStream;
        ((api.java.io.OutputStream) o0).write(arg1);
        return;
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) self).mEncryptedOutputStream;
        ((api.java.io.OutputStream) o0).write(arg1);
        return;
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) self).mEncryptedOutputStream;
        ((api.java.io.OutputStream) o0).write(arg1, arg2, arg3);
        return;
    }
}
