package o2;

/** LowLevelSettingActions.kt */
public final class O$t$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.c e;
    public final o2.O$b i;
    public final t7.a j;
    public final android.app.Activity k;

    public O$t$d(C5.c item, o2.O$b item2, t7.a item3, android.app.Activity activity) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = activity;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        item.u(true);
        C5.c item2 = this.e;
        o2.O$b item3 = this.i;
        t7.a item4 = this.j;
        android.app.Activity activity = this.k;
        o2.O$t$d$a item5 = new o2.O$t$d$a(item2, item3, item4, activity);
        item.q((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
