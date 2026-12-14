package J7;

/** KotlinTypePreparator.kt */
public final class f$b extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public f$b(Object object) {
        super(1, object);
    }

    public final String getName() {
        return "prepareType";
    }

    public final I6.e getOwner() {
        Class type = J7.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
    }

    public Object invoke(Object object) {
        M7.i item = (M7.i) object;
        I7.w0 item2 = this.t(item);
        return item2;
    }

    public final I7.w0 t(M7.i p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        J7.f item = (J7.f) object;
        return item.b(p0);
    }
}
