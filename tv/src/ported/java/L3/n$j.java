package L3;

/** RecyclerAdapter.kt */
public final class n$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L3.n$j e;

    static {
        L3.n$j item = new L3.n$j();
        e = item;
    }

    public n$j() {
        super(1);
    }

    public final CharSequence a(Integer it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = it.intValue();
        String text = String.valueOf(value);
        return text;
    }

    public Object invoke(Object object) {
        Integer integer = (Integer) object;
        CharSequence charSequence = this.a(integer);
        return charSequence;
    }
}
