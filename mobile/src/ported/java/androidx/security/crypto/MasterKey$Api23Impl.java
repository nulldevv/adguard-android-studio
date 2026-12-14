package androidx.security.crypto;

/** MasterKey.java */
class MasterKey$Api23Impl {
    private MasterKey$Api23Impl() {}

    public static int getUserAuthenticationValidityDurationSeconds(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        return keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds();
    }

    public static boolean isUserAuthenticationRequired(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        return keyGenParameterSpec.isUserAuthenticationRequired();
    }
}
