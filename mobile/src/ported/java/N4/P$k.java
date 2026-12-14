package N4;

/** RecyclerAdapter.kt */
public final class P$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N4.P$k e;

    static {
        N4.P$k item = new N4.P$k();
        e = item;
    }

    public P$k() {
        super(1);
    }

    public final CharSequence a(Integer it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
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
