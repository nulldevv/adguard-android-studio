package B8;

/** KotlinTypePreparator.kt */
public final class f$b extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public f$b(Object object) {
        super(1, object);
    }

    public final A8.w0 b(E8.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        B8.f item = (B8.f) object;
        return item.b(p0);
    }

    public final String getName() {
        return "prepareType";
    }

    public final A7.e getOwner() {
        Class type = B8.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
    }

    public Object invoke(Object object) {
        E8.i item = (E8.i) object;
        A8.w0 item2 = this.b(item);
        return item2;
    }
}
