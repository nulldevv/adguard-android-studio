package j7;

/** CoroutineContextImpl.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final j7.c$a e;

    static {
        j7.c$a item = new j7.c$a();
        e = item;
    }

    public c$a() {
        super(2);
    }

    public final String a(String acc, j7.g$b element) {
        kotlin.jvm.internal.p.g((Object) acc, "acc");
        kotlin.jvm.internal.p.g((Object) element, "element");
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
        j7.g$b item = (j7.g$b) object2;
        String text2 = this.a(text, item);
        return text2;
    }
}
