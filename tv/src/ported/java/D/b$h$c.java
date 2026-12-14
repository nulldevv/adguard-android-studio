package D;

/** PermissionsProvider.kt */
public final class b$h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D.b$h$c e;

    static {
        D.b$h$c item = new D.b$h$c();
        e = item;
    }

    public b$h$c() {
        super(1);
    }

    public final Boolean a(o1.m item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$applyDefaultExclusions");
        return item.c();
    }

    public Object invoke(Object object) {
        o1.m item = (o1.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
