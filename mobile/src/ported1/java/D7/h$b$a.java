package D7;

/** RuntimeTypeMapper.kt */
public final class h$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.h$b$a e;

    static {
        D7.h$b$a item = new D7.h$b$a();
        e = item;
    }

    public h$b$a() {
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
