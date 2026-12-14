package a7;

/** BuiltinSpecialProperties.kt */
public final class h {
    private h() {}

    public static final q7.c a(q7.c item, String text) {
        return a7.h.c(item, text);
    }

    public static final q7.c b(q7.d item, String text) {
        return a7.h.d(item, text);
    }

    public static final q7.c c(q7.c item, String text) {
        q7.f item2 = q7.f.j(text);
        q7.c item3 = item.c(item2);
        kotlin.jvm.internal.p.e((Object) item3, "child(...)");
        return item3;
    }

    public static final q7.c d(q7.d item, String text) {
        q7.f item2 = q7.f.j(text);
        q7.d item3 = item.c(item2);
        q7.c item4 = item3.l();
        kotlin.jvm.internal.p.e((Object) item4, "toSafe(...)");
        return item4;
    }
}
