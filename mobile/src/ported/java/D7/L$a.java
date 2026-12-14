package D7;

/** RuntimeTypeMapper.kt */
public final class L$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.L$a e;

    static {
        D7.L$a item = new D7.L$a();
        e = item;
    }

    public L$a() {
        super(1);
    }

    public final CharSequence a(Class type) {
        kotlin.jvm.internal.p.d((Object) type);
        String text = P7.d.b(type);
        return text;
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        CharSequence charSequence = this.a(type);
        return charSequence;
    }
}
