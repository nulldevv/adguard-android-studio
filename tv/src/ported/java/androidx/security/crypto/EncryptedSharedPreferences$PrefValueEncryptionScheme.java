package androidx.security.crypto;

/** EncryptedSharedPreferences.java */
public enum EncryptedSharedPreferences$PrefValueEncryptionScheme {
    AES256_GCM("AES256_GCM");

    private final String mAeadKeyTemplateName;

    EncryptedSharedPreferences$PrefValueEncryptionScheme(String mAeadKeyTemplateName) {
        this.mAeadKeyTemplateName = mAeadKeyTemplateName;
    }

    public X4.l getKeyTemplate() {
        String text = this.mAeadKeyTemplateName;
        return X4.m.a(text);
    }
}
