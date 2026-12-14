package g5;

/** FileManagerWrapper.kt */
public enum b$a {
    READ(2, "android.permission.READ_EXTERNAL_STORAGE"),
    WRITE(1, "android.permission.WRITE_EXTERNAL_STORAGE");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final g5.b$a$a Companion = new g5.b$a$a(null);
    private final String manifestValue;
    private final int requestCode;

    b$a(int requestCode, String manifestValue) {
        this.requestCode = requestCode;
        this.manifestValue = manifestValue;
    }

    public static m7.a getEntries() {
        return g5.b$a.$ENTRIES;
    }

    public final String getManifestValue$common_release() {
        return this.manifestValue;
    }

    public final int getRequestCode$common_release() {
        return this.requestCode;
    }
}
