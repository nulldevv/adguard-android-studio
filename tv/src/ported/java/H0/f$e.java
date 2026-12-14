package H0;

/** PlusManagerBackendSupporterImpl.kt */
public final class f$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final H0.f e;

    public f$e(H0.f item) {
        super(1);
        this.e = item;
    }

    public final void a(T2.h item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$post");
        H0.f item2 = this.e;
        U0.a item3 = H0.f.g(item2);
        String text = item3.A0();
        item.g("app_id", text);
        H0.f item4 = this.e;
        s1.h item5 = H0.f.e(item4);
        String text2 = item5.C();
        item.e(text2);
    }

    public Object invoke(Object object) {
        T2.h item = (T2.h) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
