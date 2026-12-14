package X6;

/** ReflectJavaClass.kt */
public final class l$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final X6.l$f e;

    static {
        X6.l$f item = new X6.l$f();
        e = item;
    }

    public l$f() {
        super(1);
    }

    public final q7.f a(Class type) {
        String text = type.getSimpleName();
        boolean flag = q7.f.l(text);
        if (!flag) {
            if (0 == 0) {
                return null;
            }
            return q7.f.j((String) null);
        }
        if (text == null) {
            return null;
        }
        return q7.f.j(text);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        q7.f item = this.a(type);
        return item;
    }
}
