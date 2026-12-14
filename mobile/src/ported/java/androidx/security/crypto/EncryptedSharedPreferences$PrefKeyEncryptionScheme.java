package androidx.security.crypto;

/** EncryptedSharedPreferences.java */
public enum EncryptedSharedPreferences$PrefKeyEncryptionScheme {
    AES256_SIV("AES256_SIV");

    private final String mDeterministicAeadKeyTemplateName;

    EncryptedSharedPreferences$PrefKeyEncryptionScheme(String mDeterministicAeadKeyTemplateName) {
        this.mDeterministicAeadKeyTemplateName = mDeterministicAeadKeyTemplateName;
    }

    public b6.l getKeyTemplate() {
        String text = this.mDeterministicAeadKeyTemplateName;
        return b6.m.a(text);
    }
}
