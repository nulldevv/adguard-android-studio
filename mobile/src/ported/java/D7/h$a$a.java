package D7;

/** RuntimeTypeMapper.kt */
public final class h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D7.h$a$a e;

    static {
        D7.h$a$a item = new D7.h$a$a();
        e = item;
    }

    public h$a$a() {
        super(1);
    }

    public final CharSequence a(java.lang.reflect.Method method) {
        Class type = method.getReturnType();
        kotlin.jvm.internal.p.f((Object) type, "getReturnType(...)");
        String text = P7.d.b(type);
        return text;
    }

    public Object invoke(Object object) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) object;
        CharSequence charSequence = this.a(method);
        return charSequence;
    }
}
