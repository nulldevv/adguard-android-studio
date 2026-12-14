package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public g$c(Object object) {
        super(1, object);
    }

    public final java.util.Collection b(i8.f p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        W7.g item = (W7.g) object;
        return W7.g.U(item, p0);
    }

    public final String getName() {
        return "searchMethodsInSupertypesWithoutBuiltinMagic";
    }

    public final A7.e getOwner() {
        Class type = W7.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.Collection collection = this.b(item);
        return collection;
    }
}
