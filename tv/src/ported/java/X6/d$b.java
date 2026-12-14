package X6;

/** reflectClassUtil.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final X6.d$b e;

    static {
        X6.d$b item = new X6.d$b();
        e = item;
    }

    public d$b() {
        super(1);
    }

    public final U7.h a(java.lang.reflect.ParameterizedType it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        java.lang.reflect.Type[] array = it.getActualTypeArguments();
        kotlin.jvm.internal.p.e((Object) array, "getActualTypeArguments(...)");
        return n6.i.y((Object[]) array);
    }

    public Object invoke(Object object) {
        java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) object;
        U7.h item = this.a(parameterizedType);
        return item;
    }
}
