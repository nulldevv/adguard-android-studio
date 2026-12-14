package R0;

/** PromotionManagerImpl.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final R0.d e;
    public final String i;

    public d$c(R0.d item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$get");
        R0.d item2 = this.e;
        D1.h item3 = R0.d.d(item2);
        String text = item3.Y();
        item.e(text);
        R0.d item4 = this.e;
        a1.a item5 = R0.d.e(item4);
        String text2 = item5.I4();
        item.m("app_id", text2);
        R0.d item6 = this.e;
        D1.a item7 = R0.d.b(item6);
        String text3 = item7.b();
        item.m("app_version", text3);
        String text4 = this.i;
        item.m("locale", text4);
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
