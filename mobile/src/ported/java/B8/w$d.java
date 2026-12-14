package B8;

/** IntersectionType.kt */
public final class w$d extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function2 {
    public w$d(Object object) {
        super(2, object);
    }

    public final Boolean b(A8.G p0, A8.G p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        Object object = this.receiver;
        B8.m item = (B8.m) object;
        boolean flag = item.c(p0, p1);
        return Boolean.valueOf(flag);
    }

    public final String getName() {
        return "equalTypes";
    }

    public final A7.e getOwner() {
        Class type = B8.m.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }

    public Object invoke(Object object, Object object2) {
        A8.G item = (A8.G) object;
        A8.G item2 = (A8.G) object2;
        Boolean item3 = this.b(item, item2);
        return item3;
    }
}
