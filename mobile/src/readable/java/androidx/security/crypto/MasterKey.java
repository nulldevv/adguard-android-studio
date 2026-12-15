package androidx.security.crypto;

import android.security.keystore.KeyGenParameterSpec;
import androidx.security.crypto.MasterKey$Api23Impl;
import androidx.security.crypto.MasterKey$Api28Impl;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

public final class MasterKey {
    public static final int DEFAULT_AES_GCM_MASTER_KEY_SIZE = 256;
    private static final int DEFAULT_AUTHENTICATION_VALIDITY_DURATION_SECONDS = 300;
    public static final String DEFAULT_MASTER_KEY_ALIAS = "_androidx_security_master_key_";
    static final String KEYSTORE_PATH_URI = "android-keystore://";
    private final String mKeyAlias;
    private final KeyGenParameterSpec mKeyGenParameterSpec;

    public MasterKey(String mKeyAlias, Object value) {
        this.mKeyAlias = mKeyAlias;
        this.mKeyGenParameterSpec = (KeyGenParameterSpec)value;
    }

    public static int getDefaultAuthenticationValidityDurationSeconds() {
        return 300;
    }

    public String getKeyAlias() {
        return this.mKeyAlias;
    }

    public int getUserAuthenticationValidityDurationSeconds() {
        KeyGenParameterSpec mKeyGenParameterSpec = this.mKeyGenParameterSpec;
        int userAuthenticationValidityDurationSeconds;
        if (mKeyGenParameterSpec == null) {
            userAuthenticationValidityDurationSeconds = 0;
        } else {
            userAuthenticationValidityDurationSeconds = MasterKey$Api23Impl.getUserAuthenticationValidityDurationSeconds(mKeyGenParameterSpec);
        }

        return userAuthenticationValidityDurationSeconds;
    }

    public boolean isKeyStoreBacked() {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            return instance.containsAlias(this.mKeyAlias);
        } catch (CertificateException | NoSuchAlgorithmException | IOException | KeyStoreException keyStoreException) {
            return false;
        }
    }

    public boolean isStrongBoxBacked() {
        KeyGenParameterSpec mKeyGenParameterSpec = this.mKeyGenParameterSpec;
        return mKeyGenParameterSpec == null ? false : MasterKey$Api28Impl.isStrongBoxBacked(mKeyGenParameterSpec);
    }

    public boolean isUserAuthenticationRequired() {
        KeyGenParameterSpec mKeyGenParameterSpec = this.mKeyGenParameterSpec;
        boolean flag = mKeyGenParameterSpec != null && MasterKey$Api23Impl.isUserAuthenticationRequired(mKeyGenParameterSpec);

        return flag;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("MasterKey{keyAlias=");
        builder.append(this.mKeyAlias);
        builder.append(", isKeyStoreBacked=");
        builder.append(this.isKeyStoreBacked());
        builder.append("}");
        return builder.toString();
    }
}
