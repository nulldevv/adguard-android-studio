package G7;

/** DeserializedClassDescriptor.kt */
public final class d$f extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public d$f(Object object) {
        super(1, object);
    }

    public final String getName() {
        return "simpleType";
    }

    public final I6.e getOwner() {
        Class type = kotlin.jvm.internal.p$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    public Object invoke(Object object) {
        l7.q item = (l7.q) object;
        I7.O item2 = this.t(item);
        return item2;
    }

    public final I7.O t(l7.q p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        E7.E item = (E7.E) object;
        return E7.E.n(item, p0, false, 2, (Object) null);
    }
}
