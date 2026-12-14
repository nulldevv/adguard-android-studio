package E7;

/** NameResolverUtil.kt */
public final class y {
    private y() {}

    public static final q7.b a(n7.c item, int value) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        String text = item.a(value);
        boolean flag = item.b(value);
        q7.b item2 = q7.b.f(text, flag);
        kotlin.jvm.internal.p.e((Object) item2, "fromString(...)");
        return item2;
    }

    public static final q7.f b(n7.c item, int value) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        String text = item.getString(value);
        q7.f item2 = q7.f.i(text);
        kotlin.jvm.internal.p.e((Object) item2, "guessByFirstCharacter(...)");
        return item2;
    }
}
