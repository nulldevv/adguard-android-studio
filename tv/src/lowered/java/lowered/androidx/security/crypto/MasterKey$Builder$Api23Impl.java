package lowered.androidx.security.crypto;

/** androidx.security.crypto.MasterKey$Builder$Api23Impl */
public final class MasterKey$Builder$Api23Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** build(Landroidx/security/crypto/MasterKey$Builder;)Landroidx/security/crypto/MasterKey; */
    public static Object build(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mKeyScheme;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mKeyGenParameterSpec;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "build() called before setKeyGenParameterSpec or setKeyScheme.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    o1 = api.androidx.security.crypto.MasterKey$KeyScheme.AES256_GCM;
                    if (o0 != o1) { block = 13; continue; }
                case 5:
                    o0 = api.android.security.keystore.KeyGenParameterSpec$Builder.$allocate();
                    o1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mKeyAlias;
                    i2 = 3;
                    ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).$init(o1, i2);
                    o1 = "GCM";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o0 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).setBlockModes(o1);
                    o1 = "NoPadding";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o0 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).setEncryptionPaddings(o1);
                    i1 = 256;
                    o0 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).setKeySize(i1);
                    i1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mAuthenticationRequired;
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    i1 = 1;
                    ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).setUserAuthenticationRequired(i1);
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 30;
                    if (i1 < i3) { block = 8; continue; }
                case 7:
                    i1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mUserAuthenticationValidityDurationSeconds;
                    api.androidx.security.crypto.MasterKey$Builder$Api23Impl$Api30Impl.setUserAuthenticationParameters(o0, i1, i2);
                    block = 9; continue;
                case 8:
                    i1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mUserAuthenticationValidityDurationSeconds;
                    ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).setUserAuthenticationValidityDurationSeconds(i1);
                case 9:
                    i1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mRequestStrongBoxBacked;
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mContext;
                    o1 = ((api.android.content.Context) o1).getPackageManager();
                    o2 = "android.hardware.strongbox_keystore";
                    i1 = ((api.android.content.pm.PackageManager) o1).hasSystemFeature(o2);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    api.androidx.security.crypto.MasterKey$Builder$Api23Impl$Api28Impl.setIsStrongBoxBacked(o0);
                case 12:
                    o0 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).build();
                    ((api.androidx.security.crypto.MasterKey$Builder) arg1).mKeyGenParameterSpec = o0;
                case 13:
                    o0 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mKeyGenParameterSpec;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o0 = api.androidx.security.crypto.MasterKeys.getOrCreate(o0);
                    o1 = api.androidx.security.crypto.MasterKey.$allocate();
                    arg1 = ((api.androidx.security.crypto.MasterKey$Builder) arg1).mKeyGenParameterSpec;
                    ((api.androidx.security.crypto.MasterKey) o1).$init(o0, arg1);
                    return o1;
                case 15:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "KeyGenParameterSpec was null after build() check";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getKeystoreAlias(Landroid/security/keystore/KeyGenParameterSpec;)Ljava/lang/String; */
    public static Object getKeystoreAlias(Object arg1) throws Throwable {
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getKeystoreAlias();
        return arg1;
    }
}
