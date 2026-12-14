package L6;

/** RuntimeTypeMapper.kt */
public final class h$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L6.h$a$a e;

    static {
        L6.h$a$a item = new L6.h$a$a();
        e = item;
    }

    public h$a$a() {
        super(1);
    }

    public final CharSequence a(java.lang.reflect.Method method) {
        Class type = method.getReturnType();
        kotlin.jvm.internal.p.e((Object) type, "getReturnType(...)");
        String text = X6.d.b(type);
        return text;
    }

    public Object invoke(Object object) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) object;
        CharSequence charSequence = this.a(method);
        return charSequence;
    }
}
