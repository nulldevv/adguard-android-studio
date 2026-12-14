package P7;

/** reflectClassUtil.kt */
public final class d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final P7.d$a e;

    static {
        P7.d$a item = new P7.d$a();
        e = item;
    }

    public d$a() {
        super(1);
    }

    public final java.lang.reflect.ParameterizedType a(java.lang.reflect.ParameterizedType it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.lang.reflect.Type type = it.getOwnerType();
        boolean flag = type instanceof java.lang.reflect.ParameterizedType;
        if (!flag) {
            return null;
        }
        java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type;
        return parameterizedType;
    }

    public Object invoke(Object object) {
        java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) object;
        java.lang.reflect.ParameterizedType parameterizedType2 = this.a(parameterizedType);
        return parameterizedType2;
    }
}
