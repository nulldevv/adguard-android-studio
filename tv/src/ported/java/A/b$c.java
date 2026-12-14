package A;

/** ExtensionDownloader.kt */
public final class b$c {
    public final String a;
    public final A.b$b b;
    public final String c;
    public final String d;

    public b$c(String text, A.b$b explanation, String url) {
        kotlin.jvm.internal.p.f((Object) explanation, "explanation");
        kotlin.jvm.internal.p.f((Object) url, "url");
        this.a = text;
        this.b = explanation;
        this.c = url;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\'Download extension\' result explanation=");
        stringBuilder.append((Object) explanation);
        stringBuilder.append(" url=");
        stringBuilder.append(url);
        String text2 = stringBuilder.toString();
        this.d = text2;
    }

    public final A.b$b a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }
}
