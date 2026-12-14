package lowered.androidx.security.crypto;

/** androidx.security.crypto.EncryptedFile */
public final class EncryptedFile {
    public static final String KEYSET_ALIAS = "__androidx_security_crypto_encrypted_file_keyset__";
    public static final String KEYSET_PREF_NAME = "__androidx_security_crypto_encrypted_file_pref__";
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/io/File; */
    public Object mFile;
    public String mMasterKeyAlias;
    /** Lb6/z; */
    public Object mStreamingAead;

    /** <init>(Ljava/io/File;Ljava/lang/String;Lb6/z;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.security.crypto.EncryptedFile) self).mFile = arg1;
        ((api.androidx.security.crypto.EncryptedFile) self).mContext = arg4;
        ((api.androidx.security.crypto.EncryptedFile) self).mMasterKeyAlias = arg2;
        ((api.androidx.security.crypto.EncryptedFile) self).mStreamingAead = arg3;
        return;
    }

    /** openFileInput()Ljava/io/FileInputStream; */
    public static Object openFileInput(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.FileInputStream.$allocate();
                    o1 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    ((api.java.io.FileInputStream) o0).$init(o1);
                    o0 = api.io.sentry.instrumentation.file.h$b.a(o0, o1);
                    o1 = ((api.androidx.security.crypto.EncryptedFile) self).mStreamingAead;
                    o2 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    o2 = ((api.java.io.File) o2).getName();
                    o3 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o2 = ((api.java.lang.String) o2).getBytes(o3);
                    o1 = ((api.b6.z) o1).b(o0, o2);
                    o2 = api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream.$allocate();
                    o0 = ((api.java.io.FileInputStream) o0).getFD();
                    ((api.androidx.security.crypto.EncryptedFile$EncryptedFileInputStream) o2).$init(o0, o1);
                    return o2;
                case 2:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "file doesn\'t exist: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    o2 = ((api.java.io.File) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.FileNotFoundException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** openFileOutput()Ljava/io/FileOutputStream; */
    public static Object openFileOutput(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    i0 = ((api.java.io.File) o0).exists();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.FileOutputStream.$allocate();
                    o1 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    ((api.java.io.FileOutputStream) o0).$init(o1);
                    o0 = api.io.sentry.instrumentation.file.l$b.a(o0, o1);
                    o1 = ((api.androidx.security.crypto.EncryptedFile) self).mStreamingAead;
                    o2 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    o2 = ((api.java.io.File) o2).getName();
                    o3 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o2 = ((api.java.lang.String) o2).getBytes(o3);
                    o1 = ((api.b6.z) o1).a(o0, o2);
                    o2 = api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream.$allocate();
                    o0 = ((api.java.io.FileOutputStream) o0).getFD();
                    ((api.androidx.security.crypto.EncryptedFile$EncryptedFileOutputStream) o2).$init(o0, o1);
                    return o2;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "output file already exists, please use a new file: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.security.crypto.EncryptedFile) self).mFile;
                    o2 = ((api.java.io.File) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
