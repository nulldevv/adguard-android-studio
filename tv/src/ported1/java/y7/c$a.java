package y7;

/** DescriptorUtils.kt */
public final class c$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final y7.c$a e;

    static {
        y7.c$a item = new y7.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final String getName() {
        return "declaresDefaultValue";
    }

    public final I6.e getOwner() {
        Class type = R6.k0.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "declaresDefaultValue()Z";
    }

    public Object invoke(Object object) {
        R6.k0 item = (R6.k0) object;
        Boolean item2 = this.t(item);
        return item2;
    }

    public final Boolean t(R6.k0 p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        boolean flag = p0.q0();
        return Boolean.valueOf(flag);
    }
}
