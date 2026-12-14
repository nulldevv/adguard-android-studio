package J7;

/** IntersectionType.kt */
public final class w$c extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function2 {
    public w$c(Object object) {
        super(2, object);
    }

    public final String getName() {
        return "isStrictSupertype";
    }

    public final I6.e getOwner() {
        Class type = J7.w.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }

    public Object invoke(Object object, Object object2) {
        I7.G item = (I7.G) object;
        I7.G item2 = (I7.G) object2;
        Boolean item3 = this.t(item, item2);
        return item3;
    }

    public final Boolean t(I7.G p0, I7.G p1) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        kotlin.jvm.internal.p.f((Object) p1, "p1");
        Object object = this.receiver;
        J7.w item = (J7.w) object;
        boolean flag = J7.w.a(item, p0, p1);
        return Boolean.valueOf(flag);
    }
}
