package androidx.security.crypto;

/** MasterKey.java */
class MasterKey$Api28Impl {
    private MasterKey$Api28Impl() {}

    public static boolean isStrongBoxBacked(android.security.keystore.KeyGenParameterSpec keyGenParameterSpec) {
        return keyGenParameterSpec.isStrongBoxBacked();
    }
}
