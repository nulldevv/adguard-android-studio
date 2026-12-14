package M;

/** ImpExArchivePaths.kt */
public final class a {
    public static final M.a a;

    static {
        M.a item = new M.a();
        a = item;
    }

    public a() {}

    public final String a(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dns_filters/filter_");
        stringBuilder.append(value);
        stringBuilder.append(".txt");
        return stringBuilder.toString();
    }

    public final String b(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("filters/filter_");
        stringBuilder.append(value);
        stringBuilder.append(".txt");
        return stringBuilder.toString();
    }

    public final String c(String name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("userscripts/");
        stringBuilder.append(name);
        stringBuilder.append(".meta");
        return stringBuilder.toString();
    }

    public final String d(String name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("userscripts/");
        stringBuilder.append(name);
        stringBuilder.append(".source");
        return stringBuilder.toString();
    }
}
