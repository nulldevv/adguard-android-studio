package X6;

/** ReflectJavaClass.kt */
public final class l$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final X6.l$e e;

    static {
        X6.l$e item = new X6.l$e();
        e = item;
    }

    public l$e() {
        super(1);
    }

    public final Boolean a(Class type) {
        String text = type.getSimpleName();
        kotlin.jvm.internal.p.e((Object) text, "getSimpleName(...)");
        int value = ((CharSequence) text).length();
        if (value != 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        Boolean item = this.a(type);
        return item;
    }
}
