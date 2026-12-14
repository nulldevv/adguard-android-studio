package X6;

/** ReflectJavaClass.kt */
public final class l$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X6.l e;

    public l$g(X6.l item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(java.lang.reflect.Method method) {
        boolean flag = method.isSynthetic();
        if (!flag) {
            X6.l item = this.e;
            boolean flag2 = item.C();
            if (!flag2) {
                return Boolean.valueOf(true);
            }
            X6.l item2 = this.e;
            kotlin.jvm.internal.p.c((Object) method);
            boolean flag3 = X6.l.Q(item2, method);
            if (flag3) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(false);
    }

    public Object invoke(Object object) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) object;
        Boolean item = this.a(method);
        return item;
    }
}
