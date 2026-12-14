package o2;

/** ProxySettingActions.kt */
public final class f0$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z0 e;
    public final android.view.View i;

    public f0$c$a(o2.z0 item, android.view.View view) {
        super(1);
        this.e = item;
        this.i = view;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        o2.z0 item2 = this.e;
        android.view.View view = this.i;
        o2.f0$c$a$a item3 = new o2.f0$c$a$a(item2, view);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
