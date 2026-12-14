package w8;

/** NameResolverUtil.kt */
public final class y {
    private y() {}

    public static final i8.b a(f8.c item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        String text = item.a(value);
        boolean flag = item.b(value);
        i8.b item2 = i8.b.f(text, flag);
        kotlin.jvm.internal.p.f((Object) item2, "fromString(...)");
        return item2;
    }

    public static final i8.f b(f8.c item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        String text = item.getString(value);
        i8.f item2 = i8.f.i(text);
        kotlin.jvm.internal.p.f((Object) item2, "guessByFirstCharacter(...)");
        return item2;
    }
}
