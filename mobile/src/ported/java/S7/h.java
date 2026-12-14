package S7;

/** BuiltinSpecialProperties.kt */
public final class h {
    private h() {}

    public static final i8.c a(i8.c item, String text) {
        return S7.h.c(item, text);
    }

    public static final i8.c b(i8.d item, String text) {
        return S7.h.d(item, text);
    }

    public static final i8.c c(i8.c item, String text) {
        i8.f item2 = i8.f.j(text);
        i8.c item3 = item.c(item2);
        kotlin.jvm.internal.p.f((Object) item3, "child(...)");
        return item3;
    }

    public static final i8.c d(i8.d item, String text) {
        i8.f item2 = i8.f.j(text);
        i8.d item3 = item.c(item2);
        i8.c item4 = item3.l();
        kotlin.jvm.internal.p.f((Object) item4, "toSafe(...)");
        return item4;
    }
}
