package F;

/** PermissionsProvider.kt */
public final class b$j$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F.b$j$e e;

    static {
        F.b$j$e item = new F.b$j$e();
        e = item;
    }

    public b$j$e() {
        super(1);
    }

    public final Boolean a(z1.m item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$applyDefaultExclusions");
        return item.a();
    }

    public Object invoke(Object object) {
        z1.m item = (z1.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
