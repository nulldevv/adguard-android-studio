package x5;

/** Urlizer.kt */
public final class y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final x5.y$a e;

    static {
        x5.y$a item = new x5.y$a();
        e = item;
    }

    public y$a() {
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
