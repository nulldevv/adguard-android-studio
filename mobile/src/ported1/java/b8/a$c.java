package b8;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final b8.a$c e;

    static {
        b8.a$c item = new b8.a$c();
        e = item;
    }

    public a$c() {
        super(2);
    }

    public final Object a(b8.d item, b8.w it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$loadConstantFromProperty");
        kotlin.jvm.internal.p.g((Object) it, "it");
        java.util.Map map = item.c();
        return map.get((Object) it);
    }

    public Object invoke(Object object, Object object2) {
        b8.d item = (b8.d) object;
        b8.w item2 = (b8.w) object2;
        return this.a(item, item2);
    }
}
