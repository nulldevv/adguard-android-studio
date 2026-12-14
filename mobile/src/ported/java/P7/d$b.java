package P7;

/** reflectClassUtil.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P7.d$b e;

    static {
        P7.d$b item = new P7.d$b();
        e = item;
    }

    public d$b() {
        super(1);
    }

    public final M8.h a(java.lang.reflect.ParameterizedType it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.lang.reflect.Type[] array = it.getActualTypeArguments();
        kotlin.jvm.internal.p.f((Object) array, "getActualTypeArguments(...)");
        return f7.i.y((Object[]) array);
    }

    public Object invoke(Object object) {
        java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) object;
        M8.h item = this.a(parameterizedType);
        return item;
    }
}
