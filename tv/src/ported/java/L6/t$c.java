package L6;

/** KPackageImpl.kt */
public final class t$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function2 {
    public static final L6.t$c e;

    static {
        L6.t$c item = new L6.t$c();
        e = item;
    }

    public t$c() {
        super(2);
    }

    public final String getName() {
        return "loadProperty";
    }

    public final I6.e getOwner() {
        Class type = E7.x.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
    }

    public Object invoke(Object object, Object object2) {
        E7.x item = (E7.x) object;
        l7.n item2 = (l7.n) object2;
        R6.V item3 = this.t(item, item2);
        return item3;
    }

    public final R6.V t(E7.x p0, l7.n p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        return p0.l(p1);
    }
}
