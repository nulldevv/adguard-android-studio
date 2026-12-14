package H0;

/** PlusManagerBackendSupporterImpl.kt */
public final class f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H0.f e;
    public final int i;
    public final String j;

    public f$c(H0.f item, int value, String text) {
        super(1);
        this.e = item;
        this.i = value;
        this.j = text;
    }

    public final void a(T2.h item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$post");
        H0.f item2 = this.e;
        s1.h item3 = H0.f.e(item2);
        String text = item3.C();
        item.e(text);
        int value = this.i;
        item.i(value);
        int value2 = this.i;
        item.c(value2);
        H0.f item4 = this.e;
        U0.a item5 = H0.f.g(item4);
        String text2 = item5.A0();
        item.g("app_id", text2);
        String text3 = this.j;
        item.g("license_key", text3);
        H0.f item6 = this.e;
        B4.f item7 = H0.f.f(item6);
        B4.e item8 = item7.a();
        String text4 = item8.c();
        item.g("locale", text4);
    }

    public Object invoke(Object object) {
        T2.h item = (T2.h) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
