package R6;

/** findClassInModule.kt */
public final class x$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public static final R6.x$a e;

    static {
        R6.x$a item = new R6.x$a();
        e = item;
    }

    public x$a() {
        super(1);
    }

    public final String getName() {
        return "getOuterClassId";
    }

    public final I6.e getOwner() {
        Class type = q7.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }

    public Object invoke(Object object) {
        q7.b item = (q7.b) object;
        q7.b item2 = this.t(item);
        return item2;
    }

    public final q7.b t(q7.b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        return p0.g();
    }
}
