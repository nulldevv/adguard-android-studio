package v2;

/** RelatedToCreateShorcutXiaomiExtensions.kt */
public final class q$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final t7.a i;
    public final kotlin.jvm.internal.D j;
    public final t7.a k;

    public q$b$b(android.app.Activity activity, t7.a item, kotlin.jvm.internal.D item2, t7.a item3) {
        super(1);
        this.e = activity;
        this.i = item;
        this.j = item2;
        this.k = item3;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        android.app.Activity activity = this.e;
        t7.a item2 = this.i;
        kotlin.jvm.internal.D item3 = this.j;
        v2.q$b$b$a item4 = new v2.q$b$b$a(activity, item2, item3);
        item.q((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.k;
        v2.q$b$b$b item6 = new v2.q$b$b$b(item5);
        item.o((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
