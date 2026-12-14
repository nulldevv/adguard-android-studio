package W6;

/** ReflectKotlinClassFinder.kt */
public final class h {
    private h() {}

    public static final String a(q7.b item) {
        return W6.h.b(item);
    }

    public static final String b(q7.b item) {
        q7.c item2 = item.i();
        String text = item2.b();
        kotlin.jvm.internal.p.e((Object) text, "asString(...)");
        String text2 = V7.o.D(text, (char) 46, (char) 36, false, 4, (Object) null);
        q7.c item3 = item.h();
        boolean flag = item3.d();
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            q7.c item4 = item.h();
            stringBuilder.append((Object) item4);
            stringBuilder.append((char) 46);
            stringBuilder.append(text2);
            return stringBuilder.toString();
        }
        return text2;
    }
}
