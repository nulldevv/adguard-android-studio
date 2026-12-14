package F;

/** FirewallManagerImpl.kt */
public final class y$t$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final P3.e e;

    public y$t$b(P3.e item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(F.y$e item, P3.e id) {
        kotlin.jvm.internal.p.f((Object) item, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.f((Object) id, "id");
        int value = id.a();
        P3.e item2 = this.e;
        int value2 = item2.a();
        if (value == value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        F.y$e item = (F.y$e) object;
        P3.e item2 = (P3.e) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
