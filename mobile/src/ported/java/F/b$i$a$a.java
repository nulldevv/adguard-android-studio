package F;

/** PermissionsProvider.kt */
public final class b$i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F.b$i$a$a e;

    static {
        F.b$i$a$a item = new F.b$i$a$a();
        e = item;
    }

    public b$i$a$a() {
        super(1);
    }

    public final Boolean a(z1.m item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$applyDefaultExclusions");
        return item.b();
    }

    public Object invoke(Object object) {
        z1.m item = (z1.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
