package Q3;

/** HttpUrls.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final Q3.p$a e;

    static {
        Q3.p$a item = new Q3.p$a();
        e = item;
    }

    public p$a() {
        super(1);
    }

    public final CharSequence a(N8.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.List list = it.b();
        Object object = list.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(object);
        stringBuilder.append("=stripped");
        String text = stringBuilder.toString();
        return text;
    }

    public Object invoke(Object object) {
        N8.i item = (N8.i) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
