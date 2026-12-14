package L0;

/** PromotionManagerImpl.kt */
public final class c$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L0.c e;
    public final String i;

    public c$c(L0.c item, String text) {
        super(1);
        this.e = item;
        this.i = text;
    }

    public final void a(T2.h item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$get");
        L0.c item2 = this.e;
        s1.h item3 = L0.c.c(item2);
        String text = item3.C();
        item.e(text);
        L0.c item4 = this.e;
        U0.a item5 = L0.c.d(item4);
        String text2 = item5.A0();
        item.m("app_id", text2);
        L0.c item6 = this.e;
        s1.a item7 = L0.c.a(item6);
        String text3 = item7.b();
        item.m("app_version", text3);
        String text4 = this.i;
        item.m("locale", text4);
    }

    public Object invoke(Object object) {
        T2.h item = (T2.h) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
