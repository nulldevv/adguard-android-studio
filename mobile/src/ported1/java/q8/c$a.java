package q8;

/** DescriptorUtils.kt */
public final class c$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final q8.c$a e;

    static {
        q8.c$a item = new q8.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final Boolean b(J7.k0 p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        boolean flag = p0.m0();
        return Boolean.valueOf(flag);
    }

    public final String getName() {
        return "declaresDefaultValue";
    }

    public final A7.e getOwner() {
        Class type = J7.k0.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "declaresDefaultValue()Z";
    }

    public Object invoke(Object object) {
        J7.k0 item = (J7.k0) object;
        Boolean item2 = this.b(item);
        return item2;
    }
}
