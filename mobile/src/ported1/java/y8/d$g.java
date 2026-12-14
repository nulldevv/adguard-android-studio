package y8;

/** DeserializedClassDescriptor.kt */
public final class d$g extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public d$g(Object object) {
        super(1, object);
    }

    public final A8.O b(i8.f p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        y8.d item = (y8.d) object;
        return y8.d.P0(item, p0);
    }

    public final String getName() {
        return "getValueClassPropertyType";
    }

    public final A7.e getOwner() {
        Class type = y8.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        A8.O item2 = this.b(item);
        return item2;
    }
}
