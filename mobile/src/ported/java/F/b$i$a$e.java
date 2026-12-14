package F;

/** PermissionsProvider.kt */
public final class b$i$a$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F.b$i$a$e e;

    static {
        F.b$i$a$e item = new F.b$i$a$e();
        e = item;
    }

    public b$i$a$e() {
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
