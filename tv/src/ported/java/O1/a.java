package O1;

/** DefaultSuggestionFetcher.kt */
public final class a implements O1.c {
    public final T2.a a;
    public final a3.c b;

    public a(T2.a httpClient, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) httpClient, "httpClient");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = httpClient;
        this.b = jsonSerializer;
    }
}
