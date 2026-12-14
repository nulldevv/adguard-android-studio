package r6;

/** CoroutineContextImpl.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final r6.c$a e;

    static {
        r6.c$a item = new r6.c$a();
        e = item;
    }

    public c$a() {
        super(2);
    }

    public final String a(String acc, r6.g$b element) {
        kotlin.jvm.internal.p.f((Object) acc, "acc");
        kotlin.jvm.internal.p.f((Object) element, "element");
        int value = ((CharSequence) acc).length();
        if (value != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(acc);
            stringBuilder.append(", ");
            stringBuilder.append((Object) element);
            return stringBuilder.toString();
        }
        String text = element.toString();
        return text;
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        r6.g$b item = (r6.g$b) object2;
        String text2 = this.a(text, item);
        return text2;
    }
}
