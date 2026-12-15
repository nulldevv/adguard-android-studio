package lowered.androidx.security.crypto;

/** EncryptedFile.java (androidx.security.crypto.EncryptedFile$Builder) */
public final class EncryptedFile$Builder {
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/io/File; */
    public Object mFile;
    /** Landroidx/security/crypto/EncryptedFile$FileEncryptionScheme; */
    public Object mFileEncryptionScheme;
    public String mKeysetAlias;
    public String mKeysetPrefName;
    public String mMasterKeyAlias;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.security.crypto.EncryptedFile$Builder.sLock = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/io/File;Landroidx/security/crypto/MasterKey;Landroidx/security/crypto/EncryptedFile$FileEncryptionScheme;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "__androidx_security_crypto_encrypted_file_pref__";
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetPrefName = o0;
        o0 = "__androidx_security_crypto_encrypted_file_keyset__";
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetAlias = o0;
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mFile = arg2;
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mFileEncryptionScheme = arg4;
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mContext = arg1;
        arg1 = ((api.androidx.security.crypto.MasterKey) arg3).getKeyAlias();
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mMasterKeyAlias = arg1;
        return;
    }

    /** <init>(Ljava/io/File;Landroid/content/Context;Ljava/lang/String;Landroidx/security/crypto/EncryptedFile$FileEncryptionScheme;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "__androidx_security_crypto_encrypted_file_pref__";
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetPrefName = o0;
        o0 = "__androidx_security_crypto_encrypted_file_keyset__";
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetAlias = o0;
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mFile = arg1;
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mFileEncryptionScheme = arg4;
        arg1 = ((api.android.content.Context) arg2).getApplicationContext();
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mContext = arg1;
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mMasterKeyAlias = arg3;
        return;
    }

    /** build()Landroidx/security/crypto/EncryptedFile; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.p6.StreamingAeadConfig.b();
                    o0 = api.i6.AndroidKeysetManager$b.$allocate();
                    ((api.i6.AndroidKeysetManager$b) o0).$init();
                    o1 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mFileEncryptionScheme;
                    o1 = ((api.androidx.security.crypto.EncryptedFile$FileEncryptionScheme) o1).getKeyTemplate();
                    o0 = ((api.i6.AndroidKeysetManager$b) o0).l(o1);
                    o1 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mContext;
                    o2 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetAlias;
                    o3 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetPrefName;
                    o0 = ((api.i6.AndroidKeysetManager$b) o0).n(o1, o2, o3);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "android-keystore://";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mMasterKeyAlias;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.i6.AndroidKeysetManager$b) o0).m(o1);
                    o1 = api.androidx.security.crypto.EncryptedFile$Builder.sLock;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        o0 = ((api.i6.AndroidKeysetManager$b) o0).f();
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = ((api.i6.AndroidKeysetManager) o0).d();
                    o1 = api.b6.StreamingAead.class;
                    o0 = ((api.b6.KeysetHandle) o0).k(o1);
                    o0 = bridge.Runtime.cast(o0, api.b6.StreamingAead.class);
                    o1 = api.androidx.security.crypto.EncryptedFile.$allocate();
                    o2 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mFile;
                    o3 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetAlias;
                    o4 = ((api.androidx.security.crypto.EncryptedFile$Builder) self).mContext;
                    ((api.androidx.security.crypto.EncryptedFile) o1).$init(o2, o3, o0, o4);
                    return o1;
                case 3:
                    o0 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) o0;
            }
        }
    }

    /** setKeysetAlias(Ljava/lang/String;)Landroidx/security/crypto/EncryptedFile$Builder; */
    public static Object setKeysetAlias(Object self, Object arg1) throws Throwable {
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetAlias = arg1;
        return self;
    }

    /** setKeysetPrefName(Ljava/lang/String;)Landroidx/security/crypto/EncryptedFile$Builder; */
    public static Object setKeysetPrefName(Object self, Object arg1) throws Throwable {
        ((api.androidx.security.crypto.EncryptedFile$Builder) self).mKeysetPrefName = arg1;
        return self;
    }
}
