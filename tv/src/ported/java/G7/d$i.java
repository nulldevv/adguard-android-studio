package G7;

/** DeserializedClassDescriptor.kt */
public final class d$i extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public d$i(Object object) {
        super(1, object);
    }

    public final String getName() {
        return "<init>";
    }

    public final I6.e getOwner() {
        Class type = G7.d$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
    }

    public Object invoke(Object object) {
        J7.g item = (J7.g) object;
        G7.d$a item2 = this.t(item);
        return item2;
    }

    public final G7.d$a t(J7.g p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        G7.d item = (G7.d) object;
        return new G7.d$a(item, p0);
    }
}
