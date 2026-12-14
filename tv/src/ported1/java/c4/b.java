package c4;

/** FileManagerWrapper.kt */
public enum b {
    READ(2, "android.permission.READ_EXTERNAL_STORAGE"),
    WRITE(1, "android.permission.WRITE_EXTERNAL_STORAGE");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final c4.b$a Companion = new c4.b$a(null);
    private final String manifestValue;
    private final int requestCode;

    b(int requestCode, String manifestValue) {
        this.requestCode = requestCode;
        this.manifestValue = manifestValue;
    }

    public static u6.a getEntries() {
        return c4.b.$ENTRIES;
    }

    public final String getManifestValue$common_release() {
        return this.manifestValue;
    }

    public final int getRequestCode$common_release() {
        return this.requestCode;
    }
}
