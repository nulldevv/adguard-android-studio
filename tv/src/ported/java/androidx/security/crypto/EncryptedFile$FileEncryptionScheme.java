package androidx.security.crypto;

/** EncryptedFile.java */
public enum EncryptedFile$FileEncryptionScheme {
    AES256_GCM_HKDF_4KB("AES256_GCM_HKDF_4KB");

    private final String mKeyTemplateName;

    EncryptedFile$FileEncryptionScheme(String mKeyTemplateName) {
        this.mKeyTemplateName = mKeyTemplateName;
    }

    public X4.l getKeyTemplate() {
        String text = this.mKeyTemplateName;
        return X4.m.a(text);
    }
}
