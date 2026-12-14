package androidx.security.crypto;

/** MasterKey.java */
public final class MasterKey$Builder {
    boolean mAuthenticationRequired;
    final android.content.Context mContext;
    final String mKeyAlias;
    android.security.keystore.KeyGenParameterSpec mKeyGenParameterSpec;
    androidx.security.crypto.MasterKey$KeyScheme mKeyScheme;
    boolean mRequestStrongBoxBacked;
    int mUserAuthenticationValidityDurationSeconds;

    public MasterKey$Builder(android.content.Context context) {
        this(context, "_androidx_security_master_key_");
    }

    public MasterKey$Builder(android.content.Context context, String text) {
        android.content.Context context2 = context.getApplicationContext();
        this.mContext = context2;
        this.mKeyAlias = text;
    }

    public androidx.security.crypto.MasterKey build() {
        return androidx.security.crypto.MasterKey$Builder$Api23Impl.build(this);
    }

    public androidx.security.crypto.MasterKey$Builder setKeyGenParameterSpec(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        androidx.security.crypto.MasterKey$KeyScheme keyScheme = this.mKeyScheme;
        if (keyScheme != null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("KeyGenParamSpec set after setting a KeyScheme");
            throw illegalArgumentException;
        }
        String text = this.mKeyAlias;
        String text2 = androidx.security.crypto.MasterKey$Builder$Api23Impl.getKeystoreAlias(keyGenParameterSpec);
        boolean flag = text.equals((Object) text2);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("KeyGenParamSpec\'s key alias does not match provided alias (");
            String text3 = this.mKeyAlias;
            stringBuilder.append(text3);
            stringBuilder.append(" vs ");
            String text4 = androidx.security.crypto.MasterKey$Builder$Api23Impl.getKeystoreAlias(keyGenParameterSpec);
            stringBuilder.append(text4);
            String text5 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text5);
            throw illegalArgumentException2;
        }
        this.mKeyGenParameterSpec = keyGenParameterSpec;
        return this;
    }

    public androidx.security.crypto.MasterKey$Builder setKeyScheme(androidx.security.crypto.MasterKey$KeyScheme keyScheme) {
        int[] array = androidx.security.crypto.MasterKey$1.$SwitchMap$androidx$security$crypto$MasterKey$KeyScheme;
        int value = ((Enum) keyScheme).ordinal();
        int value2 = array[value];
        if (value2 != 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported scheme: ");
            stringBuilder.append((Object) keyScheme);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        android.security.keystore.KeyGenParameterSpec keyGenParameterSpec = this.mKeyGenParameterSpec;
        if (keyGenParameterSpec != null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
            throw illegalArgumentException2;
        }
        this.mKeyScheme = keyScheme;
        return this;
    }

    public androidx.security.crypto.MasterKey$Builder setRequestStrongBoxBacked(boolean flag) {
        this.mRequestStrongBoxBacked = flag;
        return this;
    }

    public androidx.security.crypto.MasterKey$Builder setUserAuthenticationRequired(boolean flag) {
        int value = androidx.security.crypto.MasterKey.getDefaultAuthenticationValidityDurationSeconds();
        return this.setUserAuthenticationRequired(flag, value);
    }

    public androidx.security.crypto.MasterKey$Builder setUserAuthenticationRequired(boolean flag, int value) {
        this.mAuthenticationRequired = flag;
        this.mUserAuthenticationValidityDurationSeconds = value;
        return this;
    }
}
