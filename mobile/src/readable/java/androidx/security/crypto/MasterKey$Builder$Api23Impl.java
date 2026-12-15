package androidx.security.crypto;

import android.os.Build.VERSION;
import android.security.keystore.KeyGenParameterSpec;
import androidx.security.crypto.MasterKey$Builder;
import androidx.security.crypto.MasterKey$KeyScheme;
import androidx.security.crypto.MasterKey$Builder$Api23Impl$Api28Impl;
import androidx.security.crypto.MasterKey$Builder$Api23Impl$Api30Impl;

/** MasterKey.java */
class MasterKey$Builder$Api23Impl {
    private MasterKey$Builder$Api23Impl() {
    }

    public static MasterKey build(MasterKey$Builder builder) {
        MasterKey$KeyScheme keyScheme = builder.mKeyScheme;
        if (keyScheme == null && builder.mKeyGenParameterSpec == null) {
            throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
        } else {
            if (keyScheme == MasterKey$KeyScheme.AES256_GCM) {
                android.security.keystore.KeyGenParameterSpec.Builder builder2 = new android.security.keystore.KeyGenParameterSpec.Builder(builder.mKeyAlias, 3)
                    .setBlockModes(new String[]{"GCM"})
                    .setEncryptionPaddings(new String[]{"NoPadding"})
                    .setKeySize(256);
                if (builder.mAuthenticationRequired) {
                    builder2.setUserAuthenticationRequired(true);
                    if (VERSION.SDK_INT >= 30) {
                        MasterKey$Builder$Api23Impl$Api30Impl.setUserAuthenticationParameters(builder2, builder.mUserAuthenticationValidityDurationSeconds, 3);
                    } else {
                        builder2.setUserAuthenticationValidityDurationSeconds(builder.mUserAuthenticationValidityDurationSeconds);
                    }
                }

                if (builder.mRequestStrongBoxBacked && builder.mContext.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                    MasterKey$Builder$Api23Impl$Api28Impl.setIsStrongBoxBacked(builder2);
                }

                builder.mKeyGenParameterSpec = builder2.build();
            }

            KeyGenParameterSpec keyGenParameterSpec = builder.mKeyGenParameterSpec;
            if (keyGenParameterSpec != null) {
                return new MasterKey(MasterKeys.getOrCreate(keyGenParameterSpec), builder.mKeyGenParameterSpec);
            } else {
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }
        }
    }

    public static String getKeystoreAlias(KeyGenParameterSpec keyGenParameterSpec) {
        return keyGenParameterSpec.getKeystoreAlias();
    }
}
