package B2;

/** RelatedToUsageAccessExtensions.kt */
public final class b$d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final t7.a i;

    public b$d$b(android.app.Activity activity, t7.a item) {
        super(1);
        this.e = activity;
        this.i = item;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.app.Activity activity = this.e;
        t7.a item2 = this.i;
        B2.b$d$b$a item3 = new B2.b$d$b$a(activity, item2);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
