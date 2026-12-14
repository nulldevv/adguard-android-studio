package androidx.security.crypto;

/** EncryptedSharedPreferences.java */
public enum EncryptedSharedPreferences$PrefValueEncryptionScheme {
    AES256_GCM("AES256_GCM");

    private final String mAeadKeyTemplateName;

    EncryptedSharedPreferences$PrefValueEncryptionScheme(String mAeadKeyTemplateName) {
        this.mAeadKeyTemplateName = mAeadKeyTemplateName;
    }

    public b6.l getKeyTemplate() {
        String text = this.mAeadKeyTemplateName;
        return b6.m.a(text);
    }
}
