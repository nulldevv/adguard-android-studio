package w2;

/** RelatedToLicenseExtensions.kt */
public final class i$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final android.app.Activity i;
    public final z.e j;

    public i$b(t7.a item, android.app.Activity activity, z.e item2) {
        super(1);
        this.e = item;
        this.i = activity;
        this.j = item2;
    }

    public final void a(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        t7.a item2 = this.e;
        android.app.Activity activity = this.i;
        z.e item3 = this.j;
        w2.i$b$a item4 = new w2.i$b$a(item2, value2, activity, item3);
        item.a(value, "Check license act", (kotlin.jvm.functions.Function1) item4);
        w2.i$b$b item5 = w2.i$b$b.e;
        item.a(value2, "Failed activation license act", (kotlin.jvm.functions.Function1) item5);
        y4.l item6 = y4.l.Close;
        item.k(item6);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
