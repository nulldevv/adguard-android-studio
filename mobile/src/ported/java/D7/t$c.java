package D7;

/** KPackageImpl.kt */
public final class t$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function2 {
    public static final D7.t$c e;

    static {
        D7.t$c item = new D7.t$c();
        e = item;
    }

    public t$c() {
        super(2);
    }

    public final J7.V b(w8.x p0, d8.n p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        return p0.l(p1);
    }

    public final String getName() {
        return "loadProperty";
    }

    public final A7.e getOwner() {
        Class type = w8.x.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
    }

    public Object invoke(Object object, Object object2) {
        w8.x item = (w8.x) object;
        d8.n item2 = (d8.n) object2;
        J7.V item3 = this.b(item, item2);
        return item3;
    }
}
