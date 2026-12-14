package B5;

/** MimeType.kt */
public enum b {
    Application_Json("application/json"),
    Application_OctetStream("application/octet-stream"),
    Application_Zip("application/zip"),
    Text_Plain("text/plain");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String mime;

    b(String mime) {
        this.mime = mime;
    }

    public static m7.a getEntries() {
        return B5.b.$ENTRIES;
    }

    public final String getMime() {
        return this.mime;
    }
}
