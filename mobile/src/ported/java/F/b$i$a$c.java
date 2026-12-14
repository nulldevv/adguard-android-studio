package F;

/** PermissionsProvider.kt */
public final class b$i$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F.b$i$a$c e;

    static {
        F.b$i$a$c item = new F.b$i$a$c();
        e = item;
    }

    public b$i$a$c() {
        super(1);
    }

    public final Boolean a(z1.m item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$applyDefaultExclusions");
        return item.c();
    }

    public Object invoke(Object object) {
        z1.m item = (z1.m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
