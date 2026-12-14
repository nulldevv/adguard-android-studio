package B5;

/** FileType.kt */
public enum a {
    Zip("zip"),
    Txt("txt"),
    Json("json"),
    Binary("bin"),
    Manifest("mf"),
    Db("db"),
    Plist("plist");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final B5.a$a Companion = new B5.a$a(null);
    private final String extension;

    a(String extension) {
        this.extension = extension;
    }

    public static m7.a getEntries() {
        return B5.a.$ENTRIES;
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
