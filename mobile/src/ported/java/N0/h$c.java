package N0;

/** PlusManagerBackendSupporterImpl.kt */
public final class h$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.h e;
    public final int i;
    public final String j;

    public h$c(N0.h item, int value, String text) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = text;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$post");
        N0.h item2 = this.e;
        D1.h item3 = N0.h.e(item2);
        String text = item3.Y();
        item.e(text);
        int value = this.i;
        item.i(value);
        int value2 = this.i;
        item.c(value2);
        N0.h item4 = this.e;
        a1.a item5 = N0.h.g(item4);
        String text2 = item5.I4();
        item.g("app_id", text2);
        String text3 = this.j;
        item.g("license_key", text3);
        N0.h item6 = this.e;
        F5.f item7 = N0.h.f(item6);
        F5.e item8 = item7.a();
        String text4 = item8.c();
        item.g("locale", text4);
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
