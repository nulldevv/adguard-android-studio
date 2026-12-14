package C7;

/** reflectLambda.kt */
public final class d$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function2 {
    public static final C7.d$a e;

    static {
        C7.d$a item = new C7.d$a();
        e = item;
    }

    public d$a() {
        super(2);
    }

    public final J7.a0 b(w8.x p0, d8.i p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        return p0.j(p1);
    }

    public final String getName() {
        return "loadFunction";
    }

    public final A7.e getOwner() {
        Class type = w8.x.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }

    public Object invoke(Object object, Object object2) {
        w8.x item = (w8.x) object;
        d8.i item2 = (d8.i) object2;
        J7.a0 item3 = this.b(item, item2);
        return item3;
    }
}
