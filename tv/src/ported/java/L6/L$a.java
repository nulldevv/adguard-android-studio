package L6;

/** RuntimeTypeMapper.kt */
public final class L$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.L$a e;

    static {
        L6.L$a item = new L6.L$a();
        e = item;
    }

    public L$a() {
        super(1);
    }

    public final CharSequence a(Class type) {
        kotlin.jvm.internal.p.c((Object) type);
        String text = X6.d.b(type);
        return text;
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        CharSequence charSequence = this.a(type);
        return charSequence;
    }
}
