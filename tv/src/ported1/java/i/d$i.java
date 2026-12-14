package i;

/** ApplicationUpdateManager.kt */
public final class d$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i.d e;

    public d$i(i.d item) {
        super(1);
        this.e = item;
    }

    public final void a(T2.h item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$get");
        i.d item2 = this.e;
        s1.h item3 = i.d.c2(item2);
        String text = item3.C();
        item.e(text);
        i.d item4 = this.e;
        U0.a item5 = i.d.e2(item4);
        String text2 = item5.A0();
        item.m("app_id", text2);
        i.d item6 = this.e;
        s1.a item7 = i.d.a2(item6);
        String text3 = item7.g();
        item.m("app_version", text3);
        i.d item8 = this.e;
        B4.f item9 = i.d.d2(item8);
        B4.e item10 = item9.a();
        String text4 = item10.a();
        item.m("locale", text4);
        item.m("force", "true");
        i.d item11 = this.e;
        U0.a item12 = i.d.e2(item11);
        com.adguard.android.storage.UpdateChannel updateChannel = item12.V();
        String text5 = updateChannel.getChannelName();
        item.m("channel", text5);
        int value = android.os.Build.VERSION.SDK_INT;
        String text6 = String.valueOf(value);
        item.m("sdk", text6);
    }

    public Object invoke(Object object) {
        T2.h item = (T2.h) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
