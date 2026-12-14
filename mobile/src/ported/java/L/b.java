package L;

/** CurrentImpExMigrationFileLayout.kt */
public final class b {
    public static final L.b a;

    static {
        L.b item = new L.b();
        a = item;
    }

    public b() {}

    public final String a(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/files/dns_filters/filter_");
        stringBuilder.append(value);
        stringBuilder.append(".txt");
        return stringBuilder.toString();
    }

    public final String b(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/files/filters/filter_");
        stringBuilder.append(value);
        stringBuilder.append(".txt");
        return stringBuilder.toString();
    }

    public final String c(String storedPath) {
        kotlin.jvm.internal.p.g((Object) storedPath, "storedPath");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/files");
        stringBuilder.append(storedPath);
        return stringBuilder.toString();
    }

    public final String d(String storedPath) {
        kotlin.jvm.internal.p.g((Object) storedPath, "storedPath");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/files");
        stringBuilder.append(storedPath);
        return stringBuilder.toString();
    }
}
