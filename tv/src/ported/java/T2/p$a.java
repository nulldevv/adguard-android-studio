package T2;

/** HttpUrls.kt */
public final class p$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final T2.p$a e;

    static {
        T2.p$a item = new T2.p$a();
        e = item;
    }

    public p$a() {
        super(1);
    }

    public final CharSequence a(V7.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        java.util.List list = it.b();
        Object object = list.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(object);
        stringBuilder.append("=stripped");
        String text = stringBuilder.toString();
        return text;
    }

    public Object invoke(Object object) {
        V7.i item = (V7.i) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
