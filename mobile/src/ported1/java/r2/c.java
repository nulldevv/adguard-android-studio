package r2;

/** SearchQueryNormalization.kt */
public final class c {
    private c() {}

    public static final void a(N4.U item, kotlin.jvm.functions.Function2 matcher) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) matcher, "matcher");
        r2.c$a item2 = new r2.c$a(matcher);
        item.b((kotlin.jvm.functions.Function2) item2);
    }

    public static final String b(String query) {
        kotlin.jvm.internal.p.g((Object) query, "query");
        char[] array = new char[1];
        array[0] = (char) 32;
        return N8.o.d1(query, array);
    }
}
