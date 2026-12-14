package o2;
import o2.y0;
import o2.v0;
import o2.u0;
import o2.t0$c;
import o2.t0$a;
import o2.t0;
import o2.p0;
import o2.a$a;
import o2.K0;
import o2.G0$a;
import o2.G0;
import o2.F0$g;
import o2.F0;
import o2.A0$d;
import o2.A0;
import f7.q;
import e.l;
import D1.h;

/** AboutAppSettingsCatalog.kt */
public final class a implements G0 {
    public final h e;
    public final a1.a i;

    public a(h links, a1.a settingsManager) {
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) settingsManager, "settingsManager");
        this.e = links;
        this.i = settingsManager;
    }

    public java.util.List a() {
        K0 item = K0.AboutPrivacyPolicy;
        int value = l.Ry;
        h item2 = this.e;
        String text = item2.m("about");
        y0 item3 = this.c(item, value, text);
        K0 item4 = K0.AboutLicenseAgreement;
        int value2 = l.Py;
        h item5 = this.e;
        String text2 = item5.f0("about");
        y0 item6 = this.c(item4, value2, text2);
        K0 item7 = K0.AboutAcknowledgements;
        int value3 = l.Ny;
        h item8 = this.e;
        String text3 = item8.n();
        y0 item9 = this.c(item7, value3, text3);
        K0 item10 = K0.AboutVersionHistory;
        int value4 = l.Uy;
        h item11 = this.e;
        a1.a item12 = this.i;
        com.adguard.android.storage.UpdateChannel updateChannel = item12.k2();
        String text4 = updateChannel.getChannelName();
        String text5 = item11.W("about", text4);
        y0 item13 = this.c(item10, value4, text5);
        K0 item14 = K0.AboutOfficialWebsite;
        int value5 = l.Qy;
        h item15 = this.e;
        String text6 = item15.c0();
        y0 item16 = this.c(item14, value5, text6);
        y0[] array = new y0[] {item3, item6, item9, item13, item16};
        return q.p((Object[]) array);
    }

    public java.util.List b(o2.l item) {
        return G0$a.a((G0) this, item);
    }

    public final y0 c(K0 item, int value, String text) {
        A0$d item2 = new A0$d(item);
        u0 item3 = u0.a;
        v0 item4 = item3.a();
        F0$g item5 = new F0$g(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
        a$a item6 = new a$a(text);
        t0$c item7 = new t0$c((kotlin.jvm.functions.Function2) item6);
        t0$a item8 = new t0$a(item7);
        y0 item9 = new y0((A0) item2, item4, (F0) item5, (F0) null, (F0) null, (Integer) null, (Integer) null, (t0) item8, (p0) null, false, 888, (kotlin.jvm.internal.h) null);
        return item9;
    }
}
