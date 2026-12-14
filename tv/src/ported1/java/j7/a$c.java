package j7;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final j7.a$c e;

    static {
        j7.a$c item = new j7.a$c();
        e = item;
    }

    public a$c() {
        super(2);
    }

    public final Object a(j7.d item, j7.w it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$loadConstantFromProperty");
        kotlin.jvm.internal.p.f((Object) it, "it");
        java.util.Map map = item.c();
        return map.get((Object) it);
    }

    public Object invoke(Object object, Object object2) {
        j7.d item = (j7.d) object;
        j7.w item2 = (j7.w) object2;
        return this.a(item, item2);
    }
}
