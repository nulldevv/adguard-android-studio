package L1;

/** StorageFileLayout_N93_3707ec4543.kt */
public final class I {
    public static final L1.I a;

    static {
        L1.I item = new L1.I();
        a = item;
    }

    public I() {}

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

    public final String c(String archivePath) {
        kotlin.jvm.internal.p.g((Object) archivePath, "archivePath");
        char[] array = new char[1];
        array[0] = (char) 47;
        String text = N8.o.g1(archivePath, array);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public final String d(String storedPath) {
        kotlin.jvm.internal.p.g((Object) storedPath, "storedPath");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/files");
        stringBuilder.append(storedPath);
        return stringBuilder.toString();
    }

    public final String e(String storedPath) {
        kotlin.jvm.internal.p.g((Object) storedPath, "storedPath");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/files");
        stringBuilder.append(storedPath);
        return stringBuilder.toString();
    }
}
