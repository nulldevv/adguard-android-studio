package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public g$c(Object object) {
        super(1, object);
    }

    public final String getName() {
        return "searchMethodsInSupertypesWithoutBuiltinMagic";
    }

    public final I6.e getOwner() {
        Class type = e7.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.Collection collection = this.t(item);
        return collection;
    }

    public final java.util.Collection t(q7.f p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        e7.g item = (e7.g) object;
        return e7.g.U(item, p0);
    }
}
