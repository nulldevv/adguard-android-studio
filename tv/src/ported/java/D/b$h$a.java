package D;

/** PermissionsProvider.kt */
public final class b$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final D.b$h$a e;

    static {
        D.b$h$a item = new D.b$h$a();
        e = item;
    }

    public b$h$a() {
        super(1);
    }

    public final Boolean a(o1.m item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$applyDefaultExclusions");
        return item.b();
    }

    public Object invoke(Object object) {
        o1.m item = (o1.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
