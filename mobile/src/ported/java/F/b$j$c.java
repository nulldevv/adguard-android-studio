package F;

/** PermissionsProvider.kt */
public final class b$j$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final F.b$j$c e;

    static {
        F.b$j$c item = new F.b$j$c();
        e = item;
    }

    public b$j$c() {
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
