package y8;

/** DeserializedClassDescriptor.kt */
public final class d$f extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public d$f(Object object) {
        super(1, object);
    }

    public final A8.O b(d8.q p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        w8.E item = (w8.E) object;
        return w8.E.n(item, p0, false, 2, (Object) null);
    }

    public final String getName() {
        return "simpleType";
    }

    public final A7.e getOwner() {
        Class type = kotlin.jvm.internal.p$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    public Object invoke(Object object) {
        d8.q item = (d8.q) object;
        A8.O item2 = this.b(item);
        return item2;
    }
}
