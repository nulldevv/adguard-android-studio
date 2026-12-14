package y8;

/** DeserializedClassDescriptor.kt */
public final class d$i extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public d$i(Object object) {
        super(1, object);
    }

    public final y8.d$a b(B8.g p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        y8.d item = (y8.d) object;
        return new y8.d$a(item, p0);
    }

    public final String getName() {
        return "<init>";
    }

    public final A7.e getOwner() {
        Class type = y8.d$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
    }

    public Object invoke(Object object) {
        B8.g item = (B8.g) object;
        y8.d$a item2 = this.b(item);
        return item2;
    }
}
