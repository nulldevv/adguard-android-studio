package K6;

/** reflectLambda.kt */
public final class d$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function2 {
    public static final K6.d$a e;

    static {
        K6.d$a item = new K6.d$a();
        e = item;
    }

    public d$a() {
        super(2);
    }

    public final String getName() {
        return "loadFunction";
    }

    public final I6.e getOwner() {
        Class type = E7.x.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }

    public Object invoke(Object object, Object object2) {
        E7.x item = (E7.x) object;
        l7.i item2 = (l7.i) object2;
        R6.a0 item3 = this.t(item, item2);
        return item3;
    }

    public final R6.a0 t(E7.x p0, l7.i p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        return p0.j(p1);
    }
}
