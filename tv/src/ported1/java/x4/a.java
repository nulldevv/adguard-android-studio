package x4;

/** FileType.kt */
public enum a {
    Zip("zip"),
    Txt("txt"),
    Json("json"),
    Binary("bin"),
    Manifest("mf"),
    Db("db"),
    Plist("plist");

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final x4.a$a Companion = new x4.a$a(null);
    private final String extension;

    a(String extension) {
        this.extension = extension;
    }

    public static u6.a getEntries() {
        return x4.a.$ENTRIES;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getExtensionWithDot() {
        String text = this.extension;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
