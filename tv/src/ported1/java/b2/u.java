package b2;

/** TvDialogUpgradeLicenseViewModel.kt */
public final class u extends androidx.lifecycle.ViewModel {
    public final s1.h a;
    public final U0.a b;
    public final E0.a c;
    public final c4.h d;
    public final y4.b e;
    public final p2.K f;

    public u(s1.h links, U0.a settingsManager, E0.a plusManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) links, "links");
        kotlin.jvm.internal.p.f((Object) settingsManager, "settingsManager");
        kotlin.jvm.internal.p.f((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = links;
        this.b = settingsManager;
        this.c = plusManager;
        c4.h item = new c4.h();
        this.d = item;
        y4.b item2 = new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
        p2.K item3 = threading.b("upgrade-license-dialog");
        this.f = item3;
    }

    public static final y4.b a(b2.u item) {
        return item.e;
    }

    public static final E0.a b(b2.u item) {
        return item.c;
    }

    public static String d(b2.u item, String text, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return item.c(text);
        }
        return item.c((String) null);
    }

    public final String c(String text) {
        if (text == null) {
            s1.h item = this.a;
            U0.a item2 = this.b;
            String text2 = item2.A0();
            U0.a item3 = this.b;
            boolean flag = item3.v0();
            return item.t("", text2, flag);
        }
        s1.h item4 = this.a;
        U0.a item5 = this.b;
        boolean flag2 = item5.v0();
        String text3 = item4.t(text, "", flag2);
        if (text3 == null) {
            s1.h item6 = this.a;
            U0.a item7 = this.b;
            String text4 = item7.A0();
            U0.a item8 = this.b;
            boolean flag3 = item8.v0();
            return item6.t("", text4, flag3);
        }
        return text3;
    }

    public final c4.h e() {
        return this.d;
    }

    public final void f() {
        p2.K item = this.f;
        b2.u$a item2 = new b2.u$a(this);
        ((p2.O) item).a((B6.a) item2);
    }
}
