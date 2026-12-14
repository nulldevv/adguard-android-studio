package P7;

/** ReflectJavaClass.kt */
public final class l$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final P7.l e;

    public l$g(P7.l item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(java.lang.reflect.Method method) {
        boolean flag = method.isSynthetic();
        if (!flag) {
            P7.l item = this.e;
            boolean flag2 = item.C();
            if (!flag2) {
                return Boolean.valueOf(true);
            }
            P7.l item2 = this.e;
            kotlin.jvm.internal.p.d((Object) method);
            boolean flag3 = P7.l.Q(item2, method);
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
