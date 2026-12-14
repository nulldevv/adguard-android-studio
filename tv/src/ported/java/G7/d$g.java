package G7;

/** DeserializedClassDescriptor.kt */
public final class d$g extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public d$g(Object object) {
        super(1, object);
    }

    public final String getName() {
        return "getValueClassPropertyType";
    }

    public final I6.e getOwner() {
        Class type = G7.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        I7.O item2 = this.t(item);
        return item2;
    }

    public final I7.O t(q7.f p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        G7.d item = (G7.d) object;
        return G7.d.P0(item, p0);
    }
}
