package O1;

/** DefaultSuggestionProvider.kt */
public final class b implements O1.d {
    public static final O1.b$a c;
    public final O1.c a;
    public final V7.k b;

    static {
        O1.b$a item = new O1.b$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public b(O1.c fetcher) {
        kotlin.jvm.internal.p.f((Object) fetcher, "fetcher");
        this.a = fetcher;
        V7.k item = new V7.k("[^\\u0009\\u000a\\u000d\\u0020-\\uD7FF\\uE000-\\uFFFD]|[\\uD83D\\uFFFD\\uFE0F\\u203C\\u3010\\u3011\\u300A\\u166D\\u200C\\u202A\\u202C\\u2049\\u20E3\\u300B\\u300C\\u3030\\u065F\\u0099\\u0F3A\\u0F3B\\uF610\\uFFFC]|\ue000|\ue001");
        this.b = item;
    }
}
