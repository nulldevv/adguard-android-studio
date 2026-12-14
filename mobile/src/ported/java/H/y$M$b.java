package H;

/** FirewallManagerImpl.kt */
public final class y$M$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final S4.e e;

    public y$M$b(S4.e item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(H.y$e item, S4.e id) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) id, "id");
        int value = id.a();
        S4.e item2 = this.e;
        int value2 = item2.a();
        if (value == value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        H.y$e item = (H.y$e) object;
        S4.e item2 = (S4.e) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
