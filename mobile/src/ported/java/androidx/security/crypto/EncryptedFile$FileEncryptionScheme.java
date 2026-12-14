package androidx.security.crypto;

/** EncryptedFile.java */
public enum EncryptedFile$FileEncryptionScheme {
    AES256_GCM_HKDF_4KB("AES256_GCM_HKDF_4KB");

    private final String mKeyTemplateName;

    EncryptedFile$FileEncryptionScheme(String mKeyTemplateName) {
        this.mKeyTemplateName = mKeyTemplateName;
    }

    public b6.l getKeyTemplate() {
        String text = this.mKeyTemplateName;
        return b6.m.a(text);
    }
}
