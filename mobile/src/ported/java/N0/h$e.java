package N0;

/** PlusManagerBackendSupporterImpl.kt */
public final class h$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.h e;

    public h$e(N0.h item) {
        super(1);
        this.e = item;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$post");
        N0.h item2 = this.e;
        a1.a item3 = N0.h.g(item2);
        String text = item3.I4();
        item.g("app_id", text);
        N0.h item4 = this.e;
        D1.h item5 = N0.h.e(item4);
        String text2 = item5.Y();
        item.e(text2);
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
