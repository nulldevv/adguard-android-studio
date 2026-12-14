package G;

/** FilteringLogEventDuplicate.kt */
public final class j {
    private j() {}

    public static final String a(G.h item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        Class type = item.getClass();
        String text = type.getSimpleName();
        G.k$a item2 = G.k.f;
        String text2 = item2.b(item);
        String text3 = item2.c(item);
        if (text3 != null) {
            String[] array = new String[] {text, text2, text3};
            java.util.List list = f7.q.p((Object[]) array);
            return f7.q.u0((Iterable) list, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        }
        String[] array2 = new String[] {text, text2, ""};
        java.util.List list2 = f7.q.p((Object[]) array2);
        return f7.q.u0((Iterable) list2, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
    }
}
