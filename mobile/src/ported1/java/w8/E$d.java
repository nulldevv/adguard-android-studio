package w8;

/** TypeDeserializer.kt */
public final class E$d extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final w8.E$d e;

    static {
        w8.E$d item = new w8.E$d();
        e = item;
    }

    public E$d() {
        super(1);
    }

    public final i8.b b(i8.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        return p0.g();
    }

    public final String getName() {
        return "getOuterClassId";
    }

    public final A7.e getOwner() {
        Class type = i8.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }

    public Object invoke(Object object) {
        i8.b item = (i8.b) object;
        i8.b item2 = this.b(item);
        return item2;
    }
}
