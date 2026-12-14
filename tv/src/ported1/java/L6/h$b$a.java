package L6;

/** RuntimeTypeMapper.kt */
public final class h$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.h$b$a e;

    static {
        L6.h$b$a item = new L6.h$b$a();
        e = item;
    }

    public h$b$a() {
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
