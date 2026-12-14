package i;

/** ApplicationUpdateManager.kt */
public final class d$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i.d e;

    public d$i(i.d item) {
        super(1);
        this.e = item;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$get");
        i.d item2 = this.e;
        D1.h item3 = i.d.C7(item2);
        String text = item3.Y();
        item.e(text);
        i.d item4 = this.e;
        a1.a item5 = i.d.fa(item4);
        String text2 = item5.I4();
        item.m("app_id", text2);
        i.d item6 = this.e;
        D1.a item7 = i.d.N6(item6);
        String text3 = item7.g();
        item.m("app_version", text3);
        i.d item8 = this.e;
        F5.f item9 = i.d.T9(item8);
        F5.e item10 = item9.a();
        String text4 = item10.a();
        item.m("locale", text4);
        item.m("force", "true");
        i.d item11 = this.e;
        a1.a item12 = i.d.fa(item11);
        com.adguard.android.storage.UpdateChannel updateChannel = item12.k2();
        String text5 = updateChannel.getChannelName();
        item.m("channel", text5);
        int value = android.os.Build.VERSION.SDK_INT;
        String text6 = String.valueOf(value);
        item.m("sdk", text6);
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
