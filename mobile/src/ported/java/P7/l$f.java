package P7;

/** ReflectJavaClass.kt */
public final class l$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P7.l$f e;

    static {
        P7.l$f item = new P7.l$f();
        e = item;
    }

    public l$f() {
        super(1);
    }

    public final i8.f a(Class type) {
        String text = type.getSimpleName();
        boolean flag = i8.f.l(text);
        if (!flag) {
            if (0 == 0) {
                return null;
            }
            return i8.f.j((String) null);
        }
        if (text == null) {
            return null;
        }
        return i8.f.j(text);
    }

    public Object invoke(Object object) {
        Class type = (Class) object;
        i8.f item = this.a(type);
        return item;
    }
}
